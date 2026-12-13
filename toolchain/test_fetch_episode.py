#!/usr/bin/env python3
"""Tests for fetch_episode against a local server that speaks HTTP Range."""

import hashlib
import http.server
import importlib.util
import io
import json
import os
import re
import socketserver
import tempfile
import threading
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
_spec = importlib.util.spec_from_file_location("check_mp4_holes", os.path.join(HERE, "check_mp4_holes.py"))
_spec.loader.exec_module(importlib.util.module_from_spec(_spec))
_spec2 = importlib.util.spec_from_file_location("fetch_episode", os.path.join(HERE, "fetch_episode.py"))
fetch = importlib.util.module_from_spec(_spec2)
_spec2.loader.exec_module(fetch)


class Server(http.server.BaseHTTPRequestHandler):
    data = b""
    forbidden = False
    served = 0
    seen_ranges = []

    def log_message(self, *args):
        pass

    def do_GET(self):
        if Server.forbidden:
            self.send_error(403, "Forbidden")
            return
        header = self.headers.get("Range", "")
        match = re.match(r"bytes=(\d+)-(\d+)$", header)
        if not match:
            self.send_error(400, "no range")
            return
        start, end = int(match.group(1)), min(int(match.group(2)), len(Server.data) - 1)
        body = Server.data[start:end + 1]
        Server.served += len(body)
        Server.seen_ranges.append((start, end))
        self.send_response(206)
        self.send_header("Content-Range", "bytes %d-%d/%d" % (start, end, len(Server.data)))
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)


class FetchEpisodeTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.server = socketserver.ThreadingTCPServer(("127.0.0.1", 0), Server)
        cls.thread = threading.Thread(target=cls.server.serve_forever, daemon=True)
        cls.thread.start()
        cls.port = cls.server.server_address[1]

    @classmethod
    def tearDownClass(cls):
        cls.server.shutdown()

    def setUp(self):
        Server.forbidden = False
        Server.served = 0
        Server.seen_ranges = []
        self.dir = tempfile.mkdtemp()
        # 3 MiB of varied bytes, not compressible, not all zero
        self.body = bytes((i * 37 + i // 251) % 256 for i in range(3 << 20))
        Server.data = self.body
        self.url = "http://127.0.0.1:%d/resource/%s.mp4?sign=x&t=1" % (self.port, "a" * 32)
        self.path = os.path.join(self.dir, "resource_%s.mp4" % ("a" * 8))

    def run_main(self, *args):
        out = io.StringIO()
        old = fetch.sys.stdout
        fetch.sys.stdout = out
        try:
            code = fetch.main(list(args))
        finally:
            fetch.sys.stdout = old
        return code, out.getvalue()

    # ------------------------------------------------------------ log parsing

    def test_the_log_pairs_a_file_name_with_its_url_and_keeps_the_freshest(self):
        log = os.path.join(self.dir, "logcat.txt")
        with open(log, "w", encoding="utf-8") as fh:
            fh.write("I/MB_download: [OkHttp executeDownload----name = The Order S02 E10, "
                     "resourceId = 8432048170036774344,\n"
                     "thread = DefaultDispatcher-worker-1 , url = https://bcdn.hakunaymatata.com/"
                     "resource/" + "b" * 32 + ".mp4?sign=aa&t=1000\n"
                     "path = /storage/emulated/0/Android/data/com.community.oneroom/files/"
                     "Download/d/The_Order_720P_S02_E10.mp4]\n")
            fh.write("I/MB_download: [OkHttp executeDownload----name = The Order S02 E10, "
                     "resourceId = 8432048170036774344,\n"
                     "thread = DefaultDispatcher-worker-2 , url = https://bcdn.hakunaymatata.com/"
                     "resource/" + "b" * 32 + ".mp4?sign=bb&t=2000\n"
                     "path = /storage/emulated/0/Android/data/com.community.oneroom/files/"
                     "Download/d/The_Order_720P_S02_E10.mp4]\n")
        entries = fetch.parse_log(log)
        self.assertEqual(len(entries), 1)
        filename, title, url, expiry = entries[0]
        self.assertEqual(filename, "The_Order_720P_S02_E10.mp4")
        self.assertIn("S02 E10", title)
        self.assertEqual(expiry, 2000)          # the later signature wins
        self.assertIn("sign=bb", url)

    def test_a_bare_url_with_no_download_block_is_still_listed(self):
        log = os.path.join(self.dir, "logcat.txt")
        with open(log, "w", encoding="utf-8") as fh:
            fh.write("start preDownload url = https://bcdn.hakunaymatata.com/resource/" +
                     "c" * 32 + ".mp4?sign=cc&t=500\n")
        entries = fetch.parse_log(log)
        self.assertEqual(len(entries), 1)
        self.assertTrue(entries[0][0].startswith("resource_"))

    def test_picking_by_name_is_case_insensitive_and_ignores_underscores(self):
        entries = [("The_Order_720P_S02_E08.mp4", "The Order S02 E08", "u1", 10),
                   ("The_Order_720P_S02_E10.mp4", "The Order S02 E10", "u2", 20)]
        self.assertEqual(fetch.pick(entries, "s02e10")[0], "The_Order_720P_S02_E10.mp4")
        self.assertEqual(fetch.pick(entries, "S02 E10")[0], "The_Order_720P_S02_E10.mp4")
        with self.assertRaises(SystemExit):
            fetch.pick(entries, "S09E99")

    # ------------------------------------------------------------ downloading

    def test_a_fresh_download_is_byte_identical(self):
        code, out = self.run_main("--url", self.url, "--out", self.dir, "--segment", str(1 << 20))
        self.assertEqual(code, 0)
        path = self.path
        self.assertEqual(hashlib.md5(open(path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())
        self.assertIn("no empty runs", out)
        self.assertEqual(Server.served - 1, len(self.body))   # the 1 byte is the length probe
        spans = [r for r in Server.seen_ranges if r != (0, 0)]
        self.assertEqual(len(spans), 3)                        # 3 MiB in 1 MiB work units

    def test_it_fills_only_the_holes_in_a_damaged_file(self):
        path = self.path
        damaged = bytearray(self.body)
        damaged[(1 << 20):(1 << 20) + (512 << 10)] = b"\0" * (512 << 10)   # one range never arrived
        damaged[(2 << 20):(2 << 20) + (256 << 10)] = b"\0" * (256 << 10)   # and a smaller hole
        with open(path, "wb") as fh:
            fh.write(damaged)
        code, out = self.run_main("--url", self.url, "--out", self.dir, "--fill",
                                  "--segment", str(1 << 20))
        self.assertEqual(code, 0)
        self.assertEqual(hashlib.md5(open(path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())
        self.assertIn("786,432 bytes to fetch", out)     # 512 KiB + 256 KiB had to come down
        self.assertLess(Server.served, len(self.body) // 2)   # not a full re-download
        for start, end in Server.seen_ranges:
            if (start, end) == (0, 0):
                continue  # the length probe
            self.assertTrue((1 << 20) <= start < (2 << 20) + (1 << 20))

    def test_a_complete_file_costs_no_traffic_at_all(self):
        with open(self.path, "wb") as fh:
            fh.write(self.body)
        code, out = self.run_main("--url", self.url, "--out", self.dir)
        self.assertEqual(code, 0)
        self.assertIn("already complete", out)
        self.assertEqual(Server.served, 1)  # only the 1-byte length probe

    def test_an_expired_link_says_so_instead_of_half_downloading(self):
        Server.forbidden = True
        with self.assertRaises(fetch.Expired) as caught:
            fetch.main(["--url", self.url, "--out", self.dir])
        self.assertIn("expired", str(caught.exception))
        self.assertIn("fresh logcat", str(caught.exception))

    def test_a_file_longer_than_the_cdn_serves_is_refused(self):
        with open(self.path, "wb") as fh:
            fh.write(self.body + b"\0" * 4096)
        with self.assertRaises(SystemExit) as caught:
            fetch.main(["--url", self.url, "--out", self.dir])
        self.assertIn("longer than", str(caught.exception))

    def test_the_sidecar_records_what_was_fetched(self):
        self.run_main("--url", self.url, "--out", self.dir, "--segment", str(1 << 20))
        record = json.load(open(self.path + ".parts.json"))
        self.assertEqual(record["total"], len(self.body))
        self.assertEqual(sorted(int(k) for k in record["done"]), [0, 1 << 20, 2 << 20])

    def test_a_failed_span_is_retried_then_reported(self):
        fetch.RETRIES = 2
        try:
            # the server sends 206 for any range, so ask for one that starts past the end
            original = fetch.fetch_span
            state = {"lock": threading.Lock(), "done": 0, "md5": {}}
            with self.assertRaises(SystemExit) as caught:
                fetch.fetch_span(self.url + "", len(self.body) - 10, 1 << 20,
                                 os.path.join(self.dir, "x.bin"), lambda *a: None,
                                 len(self.body) + 1, state)
            self.assertIn("failed", str(caught.exception))
            self.assertEqual(fetch.fetch_span, original)
        finally:
            fetch.RETRIES = 4


if __name__ == "__main__":
    unittest.main(verbosity=2)
