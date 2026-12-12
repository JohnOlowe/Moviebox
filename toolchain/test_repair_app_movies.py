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

if __name__ == "__main__":
    unittest.main(verbosity=2)
