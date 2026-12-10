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
    requests = 0

    def log_message(self, *args):
        pass

    def do_GET(self):
        type(self).requests += 1
        data = type(self).served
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
        self.assertEqual(2, RangeHandler.requests, "one range per end, no more")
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

    def test_a_missing_file_is_skipped_not_created(self):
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
        self.assertIn("missing", buffer.getvalue())
        self.assertFalse(os.path.exists(self.path))


if __name__ == "__main__":
    unittest.main(verbosity=2)
