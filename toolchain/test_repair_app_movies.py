#!/usr/bin/env python3
"""The repair tool, exercised end to end against a local HTTP server.

What is being tested is the shape of the promise: read the app's own log, fetch every byte that
will be needed *first*, then write with the network gone. So the test starts a range-capable
server, damages a file the way the app does (both ends replaced with one 3 MiB clip), fetches,
**shuts the server down**, and only then writes - and checks the result against the md5 of the
untouched original.
"""
import hashlib
import http.server
import importlib.util
import io
import json
import os
import shutil
import socketserver
import tempfile
import threading
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
EDGES = 4096            # small, so the test is fast; the tool's default is 3 MiB
BODY = 40 * 1024        # "the film"


def load_tool():
    spec = importlib.util.spec_from_file_location(
        "repair_app_movies", os.path.join(HERE, "repair_app_movies.py"))
    module = importlib.util.module_from_spec(spec)
    spec.loader.exec_module(module)
    return module


def boxes(total):
    """A file that looks like an MP4: ftyp, a moov, and an mdat that says how long it is."""
    ftyp = (24).to_bytes(4, "big") + b"ftyp" + b"isom0000isomiso2"
    moov = (1000).to_bytes(4, "big") + b"moov" + bytes((i * 7) % 256 for i in range(992))
    rest = total - len(ftyp) - len(moov)
    mdat = rest.to_bytes(4, "big") + b"mdat" + bytes((i * 31 + 9) % 256 for i in range(rest - 8))
    return ftyp + moov + mdat


class RangeHandler(http.server.BaseHTTPRequestHandler):
    """Serves `served` bytes with Range support, counting what it hands out."""

    served = b""
    bodies = {}
    requests = 0

    def log_message(self, *args):
        pass

    def do_GET(self):
        type(self).requests += 1
        data = type(self).bodies.get(self.path, type(self).served)
        header = self.headers.get("Range")
        if header and header.startswith("bytes="):
            start_s, _, end_s = header[6:].partition("-")
            start = int(start_s)
            end = int(end_s) if end_s else len(data) - 1
            end = min(end, len(data) - 1)
            chunk = data[start:end + 1]
            self.send_response(206)
            self.send_header("Content-Range", "bytes %d-%d/%d" % (start, end, len(data)))
            self.send_header("Content-Length", str(len(chunk)))
            self.end_headers()
            self.wfile.write(chunk)
            return
        self.send_response(200)
        self.send_header("Content-Length", str(len(data)))
        self.end_headers()
        self.wfile.write(data)


class RepairAppMoviesTest(unittest.TestCase):

    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory(prefix="moviebox-repair-")
        self.dir = self.tmp.name
        self.tool = load_tool()
        self.tool.set_edges(EDGES)
        self.original = bytes((i * 37 + 11) % 256 for i in range(BODY))
        self.clip = b"NOTICE-VIDEO-CLIP" * (EDGES // 17 + 1)
        self.clip = self.clip[:EDGES]

        damaged = bytearray(self.original)
        damaged[:EDGES] = self.clip
        damaged[-EDGES:] = self.clip
        self.name = "The_Secret_Circle_1080P_S01_E22.mp4"
        self.path = os.path.join(self.dir, self.name)
        with open(self.path, "wb") as fh:
            fh.write(bytes(damaged))

    def tearDown(self):
        self.tmp.cleanup()

    def start_server(self):
        RangeHandler.bodies = {}
        RangeHandler.served = self.original
        RangeHandler.requests = 0
        self.server = socketserver.ThreadingTCPServer(("127.0.0.1", 0), RangeHandler)
        self.server.daemon_threads = True
        self.port = self.server.server_address[1]
        self.thread = threading.Thread(target=self.server.serve_forever, daemon=True)
        self.thread.start()
        return self.port

    def stop_server(self):
        self.server.shutdown()
        self.server.server_close()

    def write_log(self, port):
        url = "http://127.0.0.1:%d/%s" % (port, self.name)
        escaped_url = url.replace("/", "\\/")
        lines = [
            "12-10 12:14:35.100 I/MB_download: [DownloadTaskImpl 新任务, set download path, "
            "path = /storage/emulated/0/Android/data/com.community.oneroom/files/Download/d/%s]\n"
            % self.name,
            "12-10 12:14:36.200 D/MB_download: [-------try_update_download_size, net size = %d, "
            "real size = %d]\n" % (BODY, BODY),
            "12-10 12:14:40.300 I/MB_download: [{\"subject_id\":\"4605052806511349552\","
            "\"ep\":\"22\",\"url\":\"%s\",\"path\":\"\\/storage\\/emulated\\/0\\/x\\/%s\"}]\n"
            % (escaped_url, self.name),
        ]
        log = os.path.join(self.dir, "logcat.txt")
        with open(log, "w") as fh:
            fh.writelines(lines)
        return log

    def state_path(self):
        return os.path.join(self.dir, ".repair_state.json")

    def test_the_log_gives_the_name_the_url_and_the_length(self):
        log = self.write_log(self.start_server())
        self.stop_server()
        targets = self.tool.parse_logs([log])
        self.assertEqual(1, len(targets))
        self.assertEqual(self.name, targets[0].name)
        self.assertEqual(BODY, targets[0].size)
        self.assertEqual("22", targets[0].ep)
        self.assertTrue(targets[0].url.endswith(self.name))

    def test_fetch_first_then_write_with_the_network_gone(self):
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))

        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.assertEqual(3, RangeHandler.requests,
                         "one byte to ask the length, then one range per end - no more")
        # The file is still damaged: phase 1 must not have touched it.
        with open(self.path, "rb") as fh:
            self.assertEqual(self.clip, fh.read(EDGES))

        self.stop_server()                       # <- offline from here on

        self.tool.write_phase(targets, store, quiet=True)
        with open(self.path, "rb") as fh:
            repaired = fh.read()
        self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(repaired).hexdigest())
        self.assertEqual(len(self.original), len(repaired))

        # A second pass has nothing to fetch and nothing to write.
        before = RangeHandler.requests
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.assertEqual(before, RangeHandler.requests, "cached windows must not be fetched again")
        self.tool.write_phase(targets, store, quiet=True)
        with open(self.path, "rb") as fh:
            self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(fh.read()).hexdigest())

    def test_state_file_records_what_was_got(self):
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        with open(self.state_path()) as fh:
            state = json.load(fh)
        entry = state["files"][self.name]
        self.assertEqual(BODY, entry["size"])
        self.assertEqual(2, len(entry["chunks"]))
        for chunk in entry["chunks"].values():
            self.assertEqual(EDGES, chunk["length"])
            self.assertEqual(32, len(chunk["md5"]))

    def test_a_short_file_is_reported_not_guessed(self):
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY - 5000)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.fetch_phase(targets, [self.dir], store, workers=1, quiet=True)
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertIn("size differs", buffer.getvalue())

    def test_the_bytes_can_be_fetched_with_no_files_on_disk_at_all(self):
        """Phase 1 needs the log, not the films: fetch everything, then find them later."""
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        empty = os.path.join(self.dir, "nowhere")
        os.makedirs(empty)
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [empty], store, workers=2, quiet=True)
        self.assertEqual(3, RangeHandler.requests,
                         "one length probe plus both ends, with no file present")
        entry = json.load(open(self.state_path()))["files"][self.name]
        self.assertEqual(BODY, entry["size"])
        self.assertIsNone(entry["path"])
        self.stop_server()                       # <- offline from here on

        # The file turns up somewhere else, after the fact.
        moved = os.path.join(self.dir, "moved")
        os.makedirs(moved)
        elsewhere = os.path.join(moved, self.name)
        shutil.move(self.path, elsewhere)

        self.tool.write_phase(targets, store, directories=[moved], quiet=True)
        with open(elsewhere, "rb") as fh:
            repaired = fh.read()
        self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(repaired).hexdigest())

    def test_a_short_file_is_grown_and_fully_repaired_when_the_tail_is_inside_the_window(self):
        """The last window is measured from the end of the object, so a short file grows first."""
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY - (EDGES // 2))
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        self.tool.write_phase(targets, store, directories=[self.dir], extend=True, quiet=True)
        with open(self.path, "rb") as fh:
            repaired = fh.read()
        self.assertEqual(BODY, len(repaired))
        self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(repaired).hexdigest())

    def test_a_gap_bigger_than_the_window_is_named_as_unrecoverable(self):
        """Truncated by more than one window: the ends can be fixed, the hole in the middle
        cannot, and the tool says which bytes those are instead of pretending otherwise."""
        hole = EDGES + 2000
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY - hole)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.write_phase(targets, store, directories=[self.dir], extend=True, quiet=True)
        finally:
            os.sys.stdout = stdout
        self.assertIn("cannot be recovered", buffer.getvalue())
        self.assertEqual(BODY, os.path.getsize(self.path))

    def test_no_extend_leaves_a_short_file_alone_and_says_so(self):
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY - 5000)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        before = os.path.getsize(self.path)
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.write_phase(targets, store, directories=[self.dir], extend=False, quiet=True)
        finally:
            os.sys.stdout = stdout
        self.assertEqual(before, os.path.getsize(self.path), "must not grow without being asked")
        self.assertIn("short", buffer.getvalue())

    def test_offline_write_needs_only_the_state_file(self):
        """No log, no network: the state names the files and the windows; that is enough."""
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        state = self.state_path()
        store = self.tool.Store(state, os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        os.remove(log)                            # the log is gone too

        reloaded = self.tool.Store(state, os.path.join(self.dir, ".cache")).load()
        rebuilt = [self.tool.Target(name, entry.get("url", ""), entry.get("subject_id", ""),
                                    entry.get("ep", ""), entry.get("size", 0))
                   for name, entry in reloaded.data["files"].items()]
        self.assertEqual(1, len(rebuilt))
        self.tool.write_phase(rebuilt, reloaded, directories=[self.dir], quiet=True)
        with open(self.path, "rb") as fh:
            repaired = fh.read()
        self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(repaired).hexdigest())

    def test_a_missing_file_is_planned_from_the_log_and_never_created(self):
        os.remove(self.path)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.fetch_phase(targets, [self.dir], store, workers=1, quiet=True)
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertIn("absent", buffer.getvalue())
        self.assertIn("planning from the origin", buffer.getvalue())
        self.assertFalse(os.path.exists(self.path), "fetching must never create the film")



    # ---------------------------------------------------------------- the crossed-length story

    def test_a_seasons_two_episodes_get_their_lengths_crossed_by_the_log(self):
        """The bug behind "grown" and "too long" on the same pair of files.

        When a season is queued, the app logs both tasks before either finishes. The log's length
        line carries no name, so the pairing that follows ("the most recent task without a size")
        hands each episode the other's length - and then one file looks short and the other long
        while both are complete. The server's own Content-Range ends the argument.
        """
        short_name = "The_Order_720P_S01_E08.mp4"
        long_name = "The_Order_720P_S01_E10.mp4"
        short_body = bytes((i * 13 + 7) % 256 for i in range(BODY // 2))
        long_body = bytes((i * 29 + 3) % 256 for i in range(BODY))

        for name, body in ((short_name, short_body), (long_name, long_body)):
            damaged = bytearray(body)
            damaged[:EDGES] = self.clip
            damaged[-EDGES:] = self.clip
            with open(os.path.join(self.dir, name), "wb") as fh:
                fh.write(bytes(damaged))

        port = self.start_server()
        RangeHandler.bodies = {"/" + short_name: short_body, "/" + long_name: long_body}
        log = self.write_pair_log(port, [(short_name, len(short_body)),
                                         (long_name, len(long_body))])

        targets = {t.name: t for t in self.tool.parse_logs([log])}
        self.assertEqual(2, len(targets))
        self.assertEqual(len(long_body), targets[short_name].size,
                         "the log is expected to cross the two lengths - that is the bug")
        self.assertEqual(len(short_body), targets[long_name].size)

        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.lengths_report(list(targets.values()), [self.dir])
        finally:
            os.sys.stdout = stdout
        said = buffer.getvalue()
        self.assertIn("attached to the wrong episodes", said)
        self.assertIn("is given", said)

        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.fetch_phase(list(targets.values()), [self.dir], store, workers=2, quiet=True)
        finally:
            os.sys.stdout = stdout
        self.stop_server()

        state = json.load(open(self.state_path()))["files"]
        self.assertEqual(len(short_body), state[short_name]["origin_size"])
        self.assertEqual(len(long_body), state[long_name]["origin_size"])
        self.assertIn("using the origin", buffer.getvalue())

        self.tool.write_phase(list(targets.values()), store, directories=[self.dir], quiet=True)
        for name, body in ((short_name, short_body), (long_name, long_body)):
            with open(os.path.join(self.dir, name), "rb") as fh:
                self.assertEqual(hashlib.md5(body).hexdigest(), hashlib.md5(fh.read()).hexdigest(),
                                 name)
            self.assertEqual(len(body), os.path.getsize(os.path.join(self.dir, name)))

    def test_a_file_grown_with_zeros_is_offered_for_restore(self):
        """A previous run grew the file; the extra bytes are zeros, so the growth is exactly undo."""
        pad = 5000
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY)
        with open(self.path, "ab") as fh:
            fh.write(b"\0" * pad)
        self.assertEqual(BODY + pad, os.path.getsize(self.path))

        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()

        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.write_phase(targets, store, directories=[self.dir], quiet=True)
        finally:
            os.sys.stdout = stdout
        said = buffer.getvalue()
        self.assertIn("too long", said)
        self.assertIn("all zeros", said)
        self.assertIn("--restore", said)
        self.assertEqual(BODY + pad, os.path.getsize(self.path), "the write phase must not guess")

        self.tool.restore_phase(targets, store, directories=[self.dir])
        self.assertEqual(BODY, os.path.getsize(self.path))
        self.tool.write_phase(targets, store, directories=[self.dir], quiet=True)
        with open(self.path, "rb") as fh:
            self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(fh.read()).hexdigest())

    def test_restore_refuses_to_cut_bytes_that_are_not_zeros(self):
        with open(self.path, "ab") as fh:
            fh.write(b"real-bytes" * 100)
        grown = os.path.getsize(self.path)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.restore_phase(targets, store, directories=[self.dir])
        finally:
            os.sys.stdout = stdout
        self.assertIn("not zeros", buffer.getvalue())
        self.assertEqual(grown, os.path.getsize(self.path), "real bytes are never cut")

    def test_a_short_file_is_not_grown_unless_it_is_asked_for(self):
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY - 5000)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.write_phase(targets, store, directories=[self.dir], quiet=True)
        finally:
            os.sys.stdout = stdout
        self.assertIn("short", buffer.getvalue())
        self.assertEqual(BODY - 5000, os.path.getsize(self.path))

    def test_the_lengths_report_puts_disk_log_and_origin_side_by_side(self):
        short_name = "The_Order_720P_S01_E08.mp4"
        short_body = bytes((i * 13 + 7) % 256 for i in range(BODY // 2))
        with open(os.path.join(self.dir, short_name), "wb") as fh:
            fh.write(short_body)
        port = self.start_server()
        RangeHandler.bodies = {"/" + short_name: short_body}
        log = self.write_pair_log(port, [(short_name, len(short_body)),
                                         (self.name, BODY)])
        targets = self.tool.parse_logs([log])
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.lengths_report(targets, [self.dir])
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        said = buffer.getvalue()
        self.assertIn("on disk", said)
        self.assertIn("origin says", said)
        self.assertIn("ok - the right episode at the right length", said)

    def write_pair_log(self, port, entries):
        """Two tasks started before either finished - how the app logs a queued season."""
        lines = []
        for name, _ in entries:
            lines.append(
                "12-10 12:14:35.100 I/MB_download: [DownloadTaskImpl 新任务, set download path, "
                "path = /storage/emulated/0/x/d/%s]\n" % name)
        for name, size in entries:                    # lengths arrive afterwards, in task order
            lines.append(
                "12-10 12:14:36.200 D/MB_download: [-------try_update_download_size, net size = %d, "
                "real size = %d]\n" % (size, size))
        for name, _ in entries:
            url = "http://127.0.0.1:%d/%s" % (port, name)
            lines.append(
                "12-10 12:14:40.300 I/MB_download: [{\"subject_id\":\"4605052806511349552\","
                "\"ep\":\"1\",\"url\":\"%s\",\"path\":\"\\/storage\\/x\\/%s\"}]\n"
                % (url.replace("/", "\\/"), name))
        log = os.path.join(self.dir, "pair-logcat.txt")
        with open(log, "w") as fh:
            fh.writelines(lines)
        return log


    def test_the_progress_line_is_printed_when_not_quiet(self):
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.fetch_phase(targets, [self.dir], store, workers=1, quiet=False)
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertIn("fetched", buffer.getvalue())

    def test_the_middle_check_confirms_the_file_is_that_episode(self):
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.tool.write_phase(targets, store, directories=[self.dir], quiet=True)
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            rc = self.tool.check_middle(targets, store, directories=[self.dir], windows=2)
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertEqual(0, rc)
        self.assertIn("none differ", buffer.getvalue())

    def test_the_middle_check_catches_another_episodes_bytes(self):
        """A file of the right length whose middle is a different video: nothing else sees it."""
        other = bytes((i * 91 + 5) % 256 for i in range(BODY))
        with open(self.path, "wb") as fh:
            fh.write(other)
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            rc = self.tool.check_middle(targets, store, directories=[self.dir], windows=2)
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertEqual(1, rc)
        self.assertIn("differs", buffer.getvalue())


    def test_restore_can_run_offline_from_the_files_own_boxes(self):
        """No network and no length in the state: the boxes at the front of the file say where it
        ends, so a zero-fill can be undone with the machine unplugged."""
        body = boxes(BODY)
        damaged = bytearray(body)
        damaged[:EDGES] = self.clip
        damaged[-EDGES:] = self.clip
        pad = 7000
        with open(self.path, "wb") as fh:
            fh.write(bytes(damaged) + b"\0" * pad)

        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        os.makedirs(store.cache_dir, exist_ok=True)
        chunk_name = "head.bin"                    # the real first window, as a fetch would leave it
        chunk_path = os.path.join(store.cache_dir, chunk_name)
        with open(chunk_path, "wb") as fh:
            fh.write(body[:EDGES])
        entry = store.entry(self.name)
        entry.update({"path": self.path, "size": BODY + 12345,   # the log's number, crossed
                      "url": "http://127.0.0.1:1/x", "name": self.name})
        entry["chunks"] = {"0": {"length": EDGES, "file": chunk_name,
                                 "md5": hashlib.md5(body[:EDGES]).hexdigest()}}
        store.save()
        targets = [self.tool.Target(self.name, entry["url"], "", "1", entry["size"])]

        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            rc = self.tool.restore_phase(targets, store, directories=[self.dir])
        finally:
            os.sys.stdout = stdout
        said = buffer.getvalue()
        self.assertEqual(0, rc)
        self.assertIn("from the boxes", said)
        self.assertIn("cached first window", said)
        self.assertEqual(BODY, os.path.getsize(self.path))
        with open(self.path, "rb") as fh:
            self.assertEqual(bytes(damaged), fh.read())

    def test_restore_offline_refuses_a_file_whose_structure_does_not_parse(self):
        with open(self.path, "ab") as fh:
            fh.write(b"\0" * 4096)
        grown = os.path.getsize(self.path)
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        entry = store.entry(self.name)
        entry.update({"path": self.path, "size": BODY, "url": "http://127.0.0.1:1/x"})
        store.save()
        targets = [self.tool.Target(self.name, entry["url"], "", "1", BODY)]
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.restore_phase(targets, store, directories=[self.dir])
        finally:
            os.sys.stdout = stdout
        self.assertIn("no cached window can say either", buffer.getvalue())
        self.assertEqual(grown, os.path.getsize(self.path))

    def test_the_write_phase_uses_the_window_the_state_was_fetched_with(self):
        """--write-only has no --edges to go on, so the state's own window must be the one used.

        Writing with a different window asks for chunk lengths that were never fetched, and every
        window reports "no bytes" on a perfectly complete cache.
        """
        log = self.write_log(self.start_server())
        rc = self.tool.main(["--log", log, "--edges", str(EDGES), "--fetch-only", self.dir])
        self.assertEqual(0, rc)
        self.stop_server()                        # offline from here on
        self.tool.set_edges(3 << 20)              # a fresh process would have the 3 MiB default
        rc = self.tool.main(["--write-only", self.dir])
        self.assertEqual(0, rc)
        with open(self.path, "rb") as fh:
            self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(fh.read()).hexdigest())


    # ------------------------------------------------------- two files, wrong names

    PAIR_EDGES = 65536            # 64 KiB windows, so the identity sample has clean bytes in it

    def build_pair(self):
        """Two episodes of the same length, damaged the way the app really damages them
        (8 KiB at each end), plus a store that has their real heads and tails."""
        self.tool.set_edges(self.PAIR_EDGES)
        size = 2 << 20
        a = bytes((i * 17 + 5) % 256 for i in range(size))
        b = bytes((i * 53 + 11) % 256 for i in range(size))
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        os.makedirs(store.cache_dir, exist_ok=True)
        entries = {}
        for name, body in (("The_Order_E08.mp4", a), ("The_Order_E10.mp4", b)):
            filler = (b"NOTICE-CLIP-BYTES" * 700)[:8192]
            damaged = bytearray(body)
            damaged[:8192] = filler
            damaged[-8192:] = filler
            entry = store.entry(name)
            entry.update({"path": None, "size": size, "origin_size": size,
                          "log_size": size, "url": "http://127.0.0.1:1/" + name, "name": name})
            entry["chunks"] = {}
            for offset, length in ((0, self.PAIR_EDGES), (size - self.PAIR_EDGES, self.PAIR_EDGES)):
                chunk = bytes(body[offset:offset + length])
                chunk_name = "%s.%d.bin" % (name, offset)
                with open(os.path.join(store.cache_dir, chunk_name), "wb") as fh:
                    fh.write(chunk)
                entry["chunks"][str(offset)] = {"length": length, "file": chunk_name,
                                                "md5": hashlib.md5(chunk).hexdigest()}
            entries[name] = (body, bytes(damaged))
        store.save()
        return store, entries

    def pair_targets(self, entries):
        return [self.tool.Target(name, "http://127.0.0.1:1/" + name, "", "1", len(body))
                for name, (body, _) in entries.items()]

    def test_files_under_each_others_names_are_put_right(self):
        store, entries = self.build_pair()
        _, a_damaged = entries["The_Order_E08.mp4"]
        _, b_damaged = entries["The_Order_E10.mp4"]
        # the swap: E10's video sits under E08's name and the other way round
        with open(os.path.join(self.dir, "The_Order_E08.mp4"), "wb") as fh:
            fh.write(b_damaged)
        with open(os.path.join(self.dir, "The_Order_E10.mp4"), "wb") as fh:
            fh.write(a_damaged)
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            rc = self.tool.rename_phase(self.pair_targets(entries), store, directories=[self.dir])
        finally:
            os.sys.stdout = stdout
        said = buffer.getvalue()
        self.assertEqual(0, rc)
        self.assertIn("misnamed", said)
        self.assertIn("renamed", said)
        with open(os.path.join(self.dir, "The_Order_E08.mp4"), "rb") as fh:
            self.assertEqual(a_damaged, fh.read(), "E08 must end up holding E08's video")
        with open(os.path.join(self.dir, "The_Order_E10.mp4"), "rb") as fh:
            self.assertEqual(b_damaged, fh.read())

    def test_a_file_that_is_already_right_is_left_alone(self):
        store, entries = self.build_pair()
        for name, (_, damaged) in entries.items():
            with open(os.path.join(self.dir, name), "wb") as fh:
                fh.write(damaged)
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            rc = self.tool.rename_phase(self.pair_targets(entries), store, directories=[self.dir])
        finally:
            os.sys.stdout = stdout
        self.assertEqual(0, rc)
        self.assertIn("already under its own name", buffer.getvalue())
        self.assertNotIn("renamed", buffer.getvalue())

    def test_the_write_phase_refuses_to_write_into_another_episodes_video(self):
        """The guard that stops one file ending up with two episodes inside it."""
        store, entries = self.build_pair()
        _, b_damaged = entries["The_Order_E10.mp4"]
        path = os.path.join(self.dir, "The_Order_E08.mp4")
        with open(path, "wb") as fh:
            fh.write(b_damaged)               # E10's video under E08's name
        before = open(path, "rb").read()
        targets = [t for t in self.pair_targets(entries) if t.name == "The_Order_E08.mp4"]
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.write_phase(targets, store, directories=[self.dir], quiet=True)
        finally:
            os.sys.stdout = stdout
        self.assertIn("wrong file", buffer.getvalue())
        self.assertEqual(before, open(path, "rb").read(),
                         "not one byte may be written into the wrong file")

    def write_two_entry_log(self, port):
        """A log that names two finishes, so --only has something to leave alone."""
        other = "The_Secret_Circle_1080P_S01_E23.mp4"
        lines = []
        for name in (self.name, other):
            url = "http://127.0.0.1:%d/%s" % (port, name)
            lines.append(
                "12-10 12:14:35.100 I/MB_download: [DownloadTaskImpl 新任务, set download path, "
                "path = /storage/emulated/0/x/d/%s]\n" % name)
            lines.append(
                "12-10 12:14:36.200 D/MB_download: [-------try_update_download_size, net size = %d, "
                "real size = %d]\n" % (BODY, BODY))
            lines.append(
                "12-10 12:14:40.300 I/MB_download: [{\"subject_id\":\"4605052806511349552\","
                "\"ep\":\"22\",\"url\":\"%s\",\"path\":\"\\/storage\\/emulated\\/0"
                "\\/x\\/%s\"}]\n" % (url.replace("/", "\\/"), name))
        log = os.path.join(self.dir, "logcat.txt")
        with open(log, "w") as fh:
            fh.writelines(lines)
        return log, other

    def test_only_fetches_the_files_named_and_asks_about_no_other(self):
        port = self.start_server()
        log, other = self.write_two_entry_log(port)
        self.assertEqual(2, len(self.tool.parse_logs([log])))
        code = self.tool.main(["--log", log, "--only", "e22", "--fetch-only", self.dir,
                               "--workers", "1"])
        self.assertEqual(0, code)
        self.stop_server()
        with open(self.state_path()) as fh:
            state = json.load(fh)
        self.assertEqual([self.name], list(state["files"]),
                         "the file that was not named must not appear in the state")
        self.assertEqual(3, RangeHandler.requests,
                         "one length probe and two windows for the one file, and nothing for the other")
        self.assertFalse(os.path.exists(os.path.join(self.dir, ".repair_cache", other)))

    def test_only_says_so_when_the_name_is_not_in_the_log(self):
        log = self.write_log(self.start_server())
        self.stop_server()
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            code = self.tool.main(["--log", log, "--only", "no such film", "--fetch-only", self.dir])
        finally:
            os.sys.stdout = stdout
        self.assertEqual(2, code)
        self.assertIn("nothing in the log matches: no such film", buffer.getvalue())
        self.assertIn(self.name, buffer.getvalue(), "it should list the names that do exist")
        self.assertFalse(os.path.exists(self.state_path()), "nothing may be fetched or written")

    def test_a_log_saved_as_utf16_or_with_a_bom_still_parses(self):
        """Notepad can save the log as UTF-16; read as UTF-8 that is half NULs and no matches."""
        log = self.write_log(self.start_server())
        self.stop_server()
        text = open(log, encoding="utf-8").read()
        for raw in (b"\xff\xfe" + text.encode("utf-16-le"),
                    b"\xef\xbb\xbf" + text.encode("utf-8"),
                    text.encode("utf-16-le")):
            with open(log, "wb") as fh:
                fh.write(raw)
            targets = self.tool.parse_logs([log])
            self.assertEqual(1, len(targets), "encoding %r lost the target" % raw[:2])
            self.assertEqual(self.name, targets[0].name)
            self.assertEqual(22, int(targets[0].ep))

    def test_a_stale_length_in_the_state_is_corrected_by_the_tail_already_fetched(self):
        """His case: the state carried a length from another URL, so the tail was never found."""
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()

        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache")).load()
        store.data["files"][self.name]["origin_size"] = BODY + 999999      # the stale number
        store.save()

        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache")).load()
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.write_phase(targets, store, quiet=True)
        finally:
            os.sys.stdout = stdout
        with open(self.path, "rb") as fh:
            self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(fh.read()).hexdigest(),
                             "the fetched tail should have overruled the stale length")
        self.assertIn("the fetched tail ends at", buffer.getvalue())

    def test_restore_first_trims_a_grown_file_and_writes_the_ends_in_one_run(self):
        with open(self.path, "ab") as fh:
            fh.write(b"\0" * 8192)                    # grown by an earlier run
        log = self.write_log(self.start_server())
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, self.tool.DEFAULT_CACHE))
        self.tool.fetch_phase(targets, [self.dir], store, workers=2, quiet=True)
        self.stop_server()

        code = self.tool.main(["--write-only", "--restore-first", self.dir])
        self.assertEqual(0, code)
        self.assertEqual(BODY, os.path.getsize(self.path))
        with open(self.path, "rb") as fh:
            self.assertEqual(hashlib.md5(self.original).hexdigest(), hashlib.md5(fh.read()).hexdigest())

    def test_when_the_origin_is_silent_the_message_blames_the_log_not_the_origin(self):
        """His E03: a probe that fails must not make the log's number look like the server's."""
        with open(self.path, "r+b") as fh:
            fh.truncate(BODY - 4096)                  # disk smaller than the log says
        log = self.write_log(self.start_server())
        self.stop_server()                            # the origin cannot be asked
        targets = self.tool.parse_logs([log])
        store = self.tool.Store(self.state_path(), os.path.join(self.dir, ".cache"))
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            self.tool.fetch_phase(targets, [self.dir], store, workers=1, quiet=True)
        finally:
            os.sys.stdout = stdout
        text = buffer.getvalue()
        self.assertIn("in the log", text)
        self.assertNotIn("in the origin", text)
        self.assertIn("the origin did not answer", text)

    def test_complete_downloads_what_is_missing_and_repairs_what_is_there(self):
        """The mode he asked for: one run fills the gaps in the folder and fixes the ends."""
        port = self.start_server()
        log, other = self.write_two_entry_log(port)
        other_path = os.path.join(self.dir, other)
        self.assertFalse(os.path.exists(other_path))

        code = self.tool.main(["--log", log, "--complete", self.dir, "--fill-workers", "2"])
        self.assertEqual(0, code)
        self.stop_server()

        with open(self.path, "rb") as fh:                 # the one that was there
            self.assertEqual(hashlib.md5(self.original).hexdigest(),
                             hashlib.md5(fh.read()).hexdigest())
        with open(other_path, "rb") as fh:                # the one that was not
            self.assertEqual(BODY, len(fh.read()))
            fh.seek(0)
            self.assertEqual(hashlib.md5(self.original).hexdigest(),
                             hashlib.md5(fh.read()).hexdigest())
        with open(self.state_path()) as fh:
            state = json.load(fh)
        entry = state["files"][other]
        self.assertEqual(BODY, entry["downloaded_full"]["size"])
        self.assertNotIn("fill", entry, "the range map is dropped once the file is whole")
        self.assertFalse(os.path.exists(other_path + ".part"), "the .part file is renamed, not left")

    def test_a_second_complete_run_downloads_nothing_and_writes_nothing(self):
        port = self.start_server()
        log, other = self.write_two_entry_log(port)
        self.tool.main(["--log", log, "--complete", self.dir, "--fill-workers", "2"])
        before = RangeHandler.requests
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            code = self.tool.main(["--log", log, "--complete", self.dir, "--fill-workers", "2"])
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertEqual(0, code)
        text = buffer.getvalue()
        self.assertIn("downloaded by this tool earlier", text)
        self.assertLessEqual(RangeHandler.requests - before, 2,
                             "at most one length probe per file, no ranges at all")
        self.assertEqual(BODY, os.path.getsize(os.path.join(self.dir, other)))

    def test_the_progress_line_rewrites_itself_on_one_line(self):
        """He asked for a bar that rewrites, not a line per range."""
        class FakeTTY(io.StringIO):
            def isatty(self):
                return True
        stream = FakeTTY()
        bar = self.tool.Progress("E04 1080P", 1000, stream=stream, every=0.0)
        bar.update(250)
        bar.update(500)
        bar.finish()
        written = stream.getvalue()
        self.assertEqual(3, written.count("\r"), "one rewrite per update, plus the finish")
        self.assertTrue(written.endswith("\n"))
        self.assertIn("50.0%", written)
        self.assertIn("ETA", written)
        self.assertIn("/s", written)

    def test_the_progress_line_falls_back_to_plain_lines_without_a_terminal(self):
        stream = io.StringIO()
        bar = self.tool.Progress("E04 1080P", 1000, stream=stream, every=0.0)
        bar.update(1000)
        bar.finish()
        written = stream.getvalue()
        self.assertNotIn("\r", written)
        self.assertIn("100.0%", written)
        self.assertEqual(1, len([line for line in written.splitlines() if "[" in line]))
        self.assertIn("1.0 kB", written)

    def test_a_download_logged_twice_is_not_fetched_twice(self):
        """The app logs a retry as NAME_1 with the same URL: one fetch, not two."""
        os.remove(self.path)                     # nothing on disk: the first one must be fetched
        port = self.start_server()
        url = "http://127.0.0.1:%d/%s" % (port, self.name)
        lines = []
        for name in (self.name, self.name + "_1"):
            lines.append(
                "12-10 12:14:35.100 I/MB_download: [DownloadTaskImpl 新任务, set download path, "
                "path = /storage/emulated/0/x/d/%s]\n" % name)
            lines.append(
                "12-10 12:14:36.200 D/MB_download: [-------try_update_download_size, net size = %d,"
                " real size = %d]\n" % (BODY, BODY))
            lines.append(
                "12-10 12:14:40.300 I/MB_download: [{\"subject_id\":\"4605052806511349552\","
                "\"ep\":\"22\",\"url\":\"%s\",\"path\":\"\\/x\\/%s\"}]\n"
                % (url.replace("/", "\\/"), name))
        log = os.path.join(self.dir, "logcat.txt")
        with open(log, "w") as fh:
            fh.writelines(lines)
        targets = self.tool.parse_logs([log])
        self.assertEqual(2, len(targets))
        self.assertEqual(1, len({t.url for t in targets}), "both must share one URL")
        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            kept, fetched = self.tool.fill_phase(
                targets, [self.dir],
                self.tool.Store(self.state_path(), os.path.join(self.dir, self.tool.DEFAULT_CACHE)),
                workers=2, quiet=True, progress=False)
        finally:
            os.sys.stdout = stdout
        self.stop_server()
        self.assertIn("the app logged this download twice", buffer.getvalue())
        self.assertEqual([self.name], fetched, "the duplicate URL must not be fetched again")
        self.assertFalse(os.path.exists(self.path + "_1"), "and no second copy is written")
        self.assertEqual(BODY, os.path.getsize(self.path))


    def test_a_task_the_app_paused_is_reported_not_silently_dropped(self):
        """His question: 67 downloads in the app, 17 in the tool. Say which and why."""
        port = self.start_server()
        log, _other = self.write_two_entry_log(port)
        paused = "The_Secret_Circle_1080P_S01_E24.mp4"
        with open(log, "a") as fh:
            fh.write("12-10 12:20:00.000 I/MB_download: [DownloadTaskImpl 新任务, set download path, "
                     "path = /storage/emulated/0/x/d/%s]\n" % paused)
            fh.write("12-10 12:20:01.000 E/MB_download: [downloadPauseException name: The Secret "
                     "Circle S01 E24， status = 3]\n")
        details = {}
        targets = self.tool.parse_logs([log], details)
        self.stop_server()
        self.assertEqual(2, len(targets), "only the two with a URL are usable")
        self.assertEqual(1, len(details["unusable"]))
        name, why = details["unusable"][0]
        self.assertEqual(paused, name)
        self.assertIn("paused", why)

        buffer = io.StringIO()
        stdout, os.sys.stdout = os.sys.stdout, buffer
        try:
            code = self.tool.main(["--log", log, "--list-log"])
        finally:
            os.sys.stdout = stdout
        self.assertEqual(0, code)
        text = buffer.getvalue()
        self.assertIn("started, but the app never wrote a URL", text)
        self.assertIn(paused, text)
        self.assertIn("usable", text)

    def build_linkless_log(self, port, url_lines):
        """A log like his Spider-Man one: the task is queued and its traffic is logged, no JSON."""
        url = "http://127.0.0.1:%d/%s" % (port, self.name)
        lines = ["12-10 12:14:35.100 I/MB_download: [DownloadTaskImpl 新任务, set download path, "
                 "path = /storage/emulated/0/x/d/%s]\n" % self.name,
                 "12-10 12:14:36.200 D/MB_download: [-------try_update_download_size, net size = %d,"
                 " real size = %d]\n" % (BODY, BODY)]
        for extra in url_lines(url):
            lines.append("12-10 12:14:37.000 V/MB_download: [======onRangeSuccess, name:X,"
                         "thread = DefaultDispatcher-worker-3,rangeId = 0,progress = 0,"
                         " resourceId=1,status:2}] url = %s\n" % extra)
        log = os.path.join(self.dir, "logcat.txt")
        with open(log, "w") as fh:
            fh.writelines(lines)
        return log

    def test_a_link_the_app_never_wrote_is_recovered_from_its_own_range_requests(self):
        port = self.start_server()
        log = self.build_linkless_log(port, lambda url: [url, url, url])
        details = {}
        targets = self.tool.parse_logs([log], details)
        self.assertEqual(0, len(targets), "no completion JSON, so nothing usable yet")
        self.assertEqual(1, len(details["unusable"]))
        recovered, left = self.tool.resolve_candidates(details["unusable"], details, quiet=True)
        self.stop_server()
        self.assertEqual(1, len(recovered), "one URL in the window and the origin agrees: recovered")
        self.assertEqual(0, len(left))
        self.assertEqual(self.name, recovered[0].name)
        self.assertTrue(recovered[0].url.count("/%s" % self.name) or "127.0.0.1" in recovered[0].url)

    def test_two_urls_in_one_window_are_not_guessed(self):
        port = self.start_server()
        log = self.build_linkless_log(
            port, lambda url: [url, url.replace("/" + self.name, "/Other_Episode_1080P.mp4")])
        details = {}
        self.tool.parse_logs([log], details)
        recovered, left = self.tool.resolve_candidates(details["unusable"], details, quiet=True)
        self.stop_server()
        self.assertEqual(0, len(recovered), "two candidates is ambiguity, not evidence")
        self.assertEqual(1, len(left))
        self.assertIn("2 different URLs", left[0][1])

    def test_the_part_file_is_not_preallocated(self):
        """Windows zero-fills a grown file: preallocating 3.9 GB was minutes of silence."""
        part = os.path.join(self.dir, "x.mp4.part")
        with self.tool.open_part(part) as handle:
            handle.seek(BODY - 10)
            handle.write(b"0123456789")
        self.assertEqual(BODY, os.path.getsize(part), "it grows with the writes, nothing more")
        fresh = os.path.join(self.dir, "y.mp4.part")
        with self.tool.open_part(fresh) as handle:
            pass
        self.assertEqual(0, os.path.getsize(fresh), "a new .part starts empty, not sized")

if __name__ == "__main__":
    unittest.main(verbosity=2)
