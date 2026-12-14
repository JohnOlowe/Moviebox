#!/usr/bin/env python3
"""Tests for fetch_season: log parsing, the range downloader, and the CLI's check/links modes."""

import http.server
import hashlib
import importlib.util
import io
import json
import os
import re
import shutil
import socketserver
import tempfile
import threading
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
_spec = importlib.util.spec_from_file_location("fetch_season", os.path.join(HERE, "fetch_season.py"))
mod = importlib.util.module_from_spec(_spec)
_spec.loader.exec_module(mod)

CDN = "https://bcdn.hakunaymatata.com/resource/%s.mp4?sign=%s&t=%d"


def url(hexid, t=1797252474):
    return CDN % (hexid, "a" * 32, t)


def block(title, subject, resource, link, path):
    """One download block exactly as the app writes it: header line, then url and path lines."""
    return (
        "[OkHttp executeDownload----name = %s，resourceId = %s，subjectId = %s，\n"
        "thread = DefaultDispatcher-worker-23 , url = %s\n"
        "threadId = 344286267, rangeId = 1572863 \n"
        "range.start = 524288, range.progress = 0, range.end =1048575,buffer_size = 8192\n"
        "path = /storage/emulated/0/Android/data/com.community.oneroom/files/Download/d/%s]\n"
        % (title, resource, subject, link, path)
    )


class ParseLogTest(unittest.TestCase):
    def setUp(self):
        self.text = "".join([
            # two episodes of the wanted series, one of another series, and a JSON task line
            block("The Secret Circle S01 E04", "4605052806511349552", "5598360306742446080",
                  url("964e024c2b2316cb6690cf19a7f15cf2"), "The_Secret_Circle_1080P_S01_E04.mp4"),
            block("The Secret Circle S01 E07", "4605052806511349552", "8509552087011837000",
                  url("d5073be2ba5fc478e43f85043d5c54d7", t=1797252600),
                  "The_Secret_Circle_1080P_S01_E07.mp4"),
            block("Classified S01 E05", "2268370771397542104", "1663052941286075960",
                  url("5d37e90e8ba584343dbde1df34800530"), "Classified_1080P_S01_E05.mp4"),
            'I/MB_download: [{"subject_id":"4605052806511349552","url_create_at":"1797252204240",'
            '"ep":"1","se":"1","size":"1667351379","url":"%s"}]\n'
            % url("5a75c221159bab5990ff667c5cd7c922", t=1797252204).replace("/", "\\/"),
            # a playback pair: the trailer (ep=0) must be ignored, the episode remembered
            "addDataSource:LongVdPlayerBean(subjectId=4605052806511349552, videoFormat=DEFAULT, "
            "progress=0, ep=0, se=0, subjectName=The Secret Circle, episodeTitle=null, pageFrom=x\n",
            "addDataSource:LongVdPlayerBean(subjectId=4605052806511349552, videoFormat=DEFAULT, "
            "progress=0, ep=9, se=1, subjectName=The Secret Circle, episodeTitle=null, pageFrom=x\n",
            "setPlayerDataSourceAdPrepare,  se:1 ep:9, resolution:1080，id：1,url:%s\n"
            % url("99999999999999999999999999999999", t=1797252700),
        ])
        self.dir = tempfile.mkdtemp()
        self.addCleanup(shutil.rmtree, self.dir, True)
        self.log = os.path.join(self.dir, "logcat.txt")
        open(self.log, "w").write(self.text)

    def test_each_episode_gets_its_own_link_and_quality(self):
        found, loose, titles = mod.parse_log(self.log)
        circle = {ep: rec for (sub, se, ep), rec in found.items()
                  if sub == "4605052806511349552" and se == 1}
        self.assertEqual(sorted(circle), [1, 4, 7, 9])
        self.assertEqual(circle[4]["quality"], "1080P")
        self.assertEqual(circle[4]["path"], "The_Secret_Circle_1080P_S01_E04.mp4")
        self.assertIn("964e024c2b2316cb6690cf19a7f15cf2", circle[4]["url"])
        self.assertEqual(circle[1]["size"], 1667351379)
        self.assertEqual(circle[9]["kind"], "playback")

    def test_a_link_from_another_series_is_not_handed_to_this_one(self):
        found, _, _ = mod.parse_log(self.log)
        circle = {ep: rec["url"] for (sub, se, ep), rec in found.items() if sub == "4605052806511349552"}
        for link in circle.values():
            self.assertNotIn("5d37e90e8ba584343dbde1df34800530", link)
        other = {ep: rec for (sub, se, ep), rec in found.items() if sub == "2268370771397542104"}
        self.assertEqual(sorted(other), [5])

    def test_the_freshest_signature_wins(self):
        text = block("The Secret Circle S01 E04", "4605052806511349552", "1",
                     url("964e024c2b2316cb6690cf19a7f15cf2", t=100), "The_Secret_Circle_1080P_S01_E04.mp4")
        text += block("The Secret Circle S01 E04", "4605052806511349552", "1",
                      url("964e024c2b2316cb6690cf19a7f15cf2", t=900), "The_Secret_Circle_1080P_S01_E04.mp4")
        open(self.log, "w").write(text)
        found, _, _ = mod.parse_log(self.log)
        self.assertTrue(found[("4605052806511349552", 1, 4)]["url"].endswith("&t=900"))

    def test_the_series_title_is_learned_from_the_download_lines(self):
        _, _, titles = mod.parse_log(self.log)
        self.assertEqual(titles.get("4605052806511349552"), "The Secret Circle")


class Server(http.server.BaseHTTPRequestHandler):
    data = b""
    forbidden = False
    served = 0          # bytes of real spans; a 1-byte length probe is not counted

    def log_message(self, *args):
        pass

    def do_GET(self):
        if Server.forbidden:
            self.send_error(403, "Forbidden")
            return
        match = re.match(r"bytes=(\d+)-(\d+)$", self.headers.get("Range", ""))
        if not match:
            self.send_error(400, "no range")
            return
        start, end = int(match.group(1)), min(int(match.group(2)), len(Server.data) - 1)
        body = Server.data[start:end + 1]
        if len(body) > 1 or start != 0:
            Server.served += len(body)
        self.send_response(206)
        self.send_header("Content-Range", "bytes %d-%d/%d" % (start, end, len(Server.data)))
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)


class DownloadTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.server = socketserver.ThreadingTCPServer(("127.0.0.1", 0), Server)
        threading.Thread(target=cls.server.serve_forever, daemon=True).start()
        cls.port = cls.server.server_address[1]

    @classmethod
    def tearDownClass(cls):
        cls.server.shutdown()
        cls.server.server_close()

    def setUp(self):
        Server.forbidden = False
        Server.served = 0
        self.dir = tempfile.mkdtemp()
        self.addCleanup(shutil.rmtree, self.dir, True)
        self.body = bytes((i * 37 + i // 251) % 256 for i in range(3 << 20))
        Server.data = self.body
        self.url = "http://127.0.0.1:%d/x.mp4?sign=a&t=1" % self.port
        self.path = os.path.join(self.dir, "E04.mp4")

    def test_the_whole_file_arrives_with_the_right_bytes(self):
        total = mod.download(self.url, self.path, segment=512 << 10, workers=4, show_progress=False)
        self.assertEqual(total, len(self.body))
        self.assertEqual(os.path.getsize(self.path), len(self.body))
        self.assertEqual(hashlib.md5(open(self.path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())
        self.assertEqual(Server.served, len(self.body))

    def test_a_second_run_fetches_nothing(self):
        mod.download(self.url, self.path, segment=512 << 10, workers=4, show_progress=False)
        Server.served = 0
        mod.download(self.url, self.path, segment=512 << 10, workers=4, show_progress=False)
        self.assertEqual(Server.served, 0)

    def test_a_half_finished_run_only_fetches_the_rest(self):
        # first pass, then pretend the file lost its last two spans
        mod.download(self.url, self.path, segment=512 << 10, workers=2, show_progress=False)
        sidecar = json.load(open(self.path + ".progress.json"))
        keep = sidecar["spans"][:-2]
        json.dump({"url": sidecar["url"], "total": sidecar["total"], "spans": keep},
                  open(self.path + ".progress.json", "w"))
        with open(self.path, "r+b") as handle:
            for off in sidecar["spans"][-2:]:
                handle.seek(off)
                handle.write(b"\0" * (512 << 10))
        Server.served = 0
        mod.download(self.url, self.path, segment=512 << 10, workers=2, show_progress=False)
        self.assertEqual(Server.served, (512 << 10) * 2)
        self.assertEqual(hashlib.md5(open(self.path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())

    def test_a_forbidden_link_says_it_expired(self):
        Server.forbidden = True
        with self.assertRaises(mod.Expired):
            mod.download(self.url, self.path, segment=512 << 10, workers=1, show_progress=False)


class CliTest(unittest.TestCase):
    def setUp(self):
        self.dir = tempfile.mkdtemp()
        self.addCleanup(shutil.rmtree, self.dir, True)
        self.log = os.path.join(self.dir, "logcat.txt")
        open(self.log, "w").write("".join([
            block("The Secret Circle S01 E04", "4605052806511349552", "1",
                  url("964e024c2b2316cb6690cf19a7f15cf2"), "The_Secret_Circle_1080P_S01_E04.mp4"),
            block("The Secret Circle S01 E06", "4605052806511349552", "2",
                  url("1973b6d8cbec7e7c4445c5ff7e45143a"), "The_Secret_Circle_1080P_S01_E06.mp4"),
        ]))

    def run_cli(self, *args):
        out = io.StringIO()
        old = mod.sys.stdout
        mod.sys.stdout = out
        try:
            code = mod.main(["--log", self.log, "--no-probe"] + list(args))
        finally:
            mod.sys.stdout = old
        return code, out.getvalue()

    def test_check_lists_what_is_missing(self):
        code, text = self.run_cli("--show", "The Secret Circle", "--from", "4", "--to", "6", "--check")
        self.assertEqual(code, 0)
        self.assertIn("E4", text)
        self.assertIn("no link in this log", text)
        self.assertIn("E5", text)
        self.assertIn("2 of 3 episodes have a link", text)

    def test_links_file_lists_the_episodes(self):
        target = os.path.join(self.dir, "links.txt")
        code, _ = self.run_cli("--show", "The Secret Circle", "--to", "6", "--links", target)
        self.assertEqual(code, 0)
        rows = [line for line in open(target).read().splitlines() if line.startswith("E")]
        self.assertEqual([row.split("\t")[0] for row in rows], ["E04", "E06"])

    def test_an_unknown_series_is_reported_not_guessed(self):
        with self.assertRaises(SystemExit):
            self.run_cli("--show", "Some Other Show", "--check")


class FakeConsole:
    def __init__(self):
        self.buf = []

    def write(self, text):
        self.buf.append(text)

    def flush(self):
        pass

    def isatty(self):
        return True

    def text(self):
        return "".join(self.buf)


class DashboardTest(unittest.TestCase):
    def setUp(self):
        self.console = FakeConsole()
        self.board = mod.Dashboard(stream=self.console, ansi=False)
        self.board.add(4, "E04", 1_000_000_000)
        self.board.add(5, "E05", 500_000_000)

    def feed(self, episode, steps):
        for step in range(steps):
            self.board.progress(episode, 10_000_000)

    def test_a_running_episode_shows_percent_size_speed_and_eta(self):
        self.feed(4, 30)
        self.board.render()
        line = [row for row in self.console.text().splitlines() if "E04" in row][0]
        self.assertIn("%", line)
        self.assertIn("MB/s", line)
        self.assertIn("ETA", line)
        self.assertIn("300 / 1000 MB", line)

    def test_a_queued_episode_says_waiting(self):
        self.board.render()
        line = [row for row in self.console.text().splitlines() if "E05" in row][0]
        self.assertIn("waiting", line)

    def test_the_total_line_adds_the_episodes_up(self):
        self.feed(4, 10)
        self.feed(5, 10)
        self.board.render()
        line = [row for row in self.console.text().splitlines() if "all:" in row][0]
        self.assertIn("200 of 1500 MB", line)

    def test_a_finished_episode_reports_its_time_and_average(self):
        self.board.begin(4)
        self.feed(4, 100)
        self.board.finish(4)
        line = [row for row in self.console.text().splitlines() if "E04" in row][-1]
        self.assertIn("100.0%", line)
        self.assertIn("done in", line)


class RepairTest(unittest.TestCase):
    """A file that is the right size can still be hollow - that is what the app's own downloader does."""

    @classmethod
    def setUpClass(cls):
        cls.server = socketserver.ThreadingTCPServer(("127.0.0.1", 0), Server)
        threading.Thread(target=cls.server.serve_forever, daemon=True).start()
        cls.port = cls.server.server_address[1]

    @classmethod
    def tearDownClass(cls):
        cls.server.shutdown()
        cls.server.server_close()

    def setUp(self):
        Server.forbidden = False
        Server.served = 0
        self.dir = tempfile.mkdtemp()
        self.addCleanup(shutil.rmtree, self.dir, True)
        self.body = bytes((i * 37 + i // 251) % 256 for i in range(8 << 20))
        Server.data = self.body
        self.url = "http://127.0.0.1:%d/resource/%s.mp4?sign=a&t=1" % (self.port, "b" * 32)
        self.links = os.path.join(self.dir, "links.txt")
        open(self.links, "w").write("# ep\tquality\tsize\turl\r\nE04\t1080P\t%d\t%s\r\n"
                                    % (len(self.body), self.url))
        self.path = os.path.join(self.dir, "Test_Show_1080P_S01_E04.mp4")
        with open(self.path, "wb") as handle:
            handle.write(self.body)
        self.hole = (2 << 20, 4 << 20)          # 4 MiB missing in the middle

    def hole_it(self):
        with open(self.path, "r+b") as handle:
            handle.seek(self.hole[0])
            handle.write(b"\0" * self.hole[1])

    def run_cli(self):
        out = io.StringIO()
        old = mod.sys.stdout
        mod.sys.stdout = out
        try:
            code = mod.main(["--from-links", self.links, "--show", "Test Show",
                             "--out", self.dir, "--no-probe", "--episodes", "1"])
        finally:
            mod.sys.stdout = old
        return code, out.getvalue()

    def test_a_hollow_file_is_filled_not_downloaded_again(self):
        self.hole_it()
        Server.served = 0
        code, text = self.run_cli()
        self.assertEqual(code, 0)
        self.assertIn("hole", text)
        self.assertEqual(Server.served, self.hole[1])
        self.assertEqual(hashlib.md5(open(self.path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())

    def test_after_repair_the_next_run_fetches_nothing(self):
        self.hole_it()
        self.run_cli()
        Server.served = 0
        code, text = self.run_cli()
        self.assertEqual(code, 0)
        self.assertEqual(Server.served, 0)
        self.assertIn("confirmed good", text)

    def test_a_good_file_is_checked_once_and_then_trusted(self):
        Server.served = 0
        code, text = self.run_cli()
        self.assertEqual(code, 0)
        self.assertEqual(Server.served, 0)
        self.assertIn("no holes", text)
        self.assertTrue(os.path.exists(self.path + ".progress.json"))

    def test_a_half_written_sidecar_is_not_complete(self):
        # an interrupted run leaves a few spans recorded; the rest of the file is still zeros
        self.hole_it()
        import json as _json
        _json.dump({"url": self.url, "total": len(self.body),
                    "spans": list(range(0, self.hole[0], 8 << 20))},
                   open(self.path + ".progress.json", "w"))
        Server.served = 0
        code, text = self.run_cli()
        self.assertEqual(code, 0)
        self.assertIn("hole", text)
        self.assertEqual(Server.served, self.hole[1])

    def test_a_file_that_changes_after_being_confirmed_is_scanned_again(self):
        self.run_cli()                            # scanned, no holes, stamped
        self.assertEqual(Server.served, 0)
        self.hole_it()
        import time as _time
        later = _time.time() + 60                 # a different mtime: the stamp no longer applies
        os.utime(self.path, (later, later))
        Server.served = 0
        code, text = self.run_cli()
        self.assertEqual(code, 0)
        self.assertEqual(Server.served, self.hole[1])
        self.assertEqual(hashlib.md5(open(self.path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())

    def test_a_confirmed_file_is_not_read_again(self):
        self.run_cli()
        stamp = mod._load(self.path)
        self.assertEqual(stamp["verified"]["how"], "scanned")
        Server.served = 0
        code, text = self.run_cli()
        self.assertIn("confirmed good (scanned)", text)
        self.assertEqual(Server.served, 0)

    def test_verify_rescans_even_when_the_file_looks_untouched(self):
        # damage that leaves size and mtime alone is what a stamp cannot see; --verify catches it
        self.run_cli()                            # scan, no holes, stamp
        before = os.stat(self.path)
        self.hole_it()
        os.utime(self.path, ns=(before.st_atime_ns, before.st_mtime_ns))
        Server.served = 0
        code, text = self.run_cli()
        self.assertEqual(code, 0)
        self.assertIn("confirmed good", text)
        self.assertEqual(Server.served, 0)        # trusted, by design
        out = io.StringIO()
        old = mod.sys.stdout
        mod.sys.stdout = out
        try:
            code = mod.main(["--from-links", self.links, "--show", "Test Show", "--out", self.dir,
                             "--no-probe", "--episodes", "1", "--verify"])
        finally:
            mod.sys.stdout = old
        self.assertEqual(code, 0)
        self.assertEqual(Server.served, self.hole[1])
        self.assertEqual(hashlib.md5(open(self.path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())

    def test_only_works_on_the_episodes_named(self):
        # two episodes on disk and two links; --only E04 must leave E05 completely alone
        other = os.path.join(self.dir, "Test_Show_1080P_S01_E05.mp4")
        with open(other, "wb") as handle:
            handle.write(b"\0" * len(self.body))          # hollow, and not selected
        open(self.links, "a").write("E05\t1080P\t%d\t%s\r\n"
                                    % (len(self.body), self.url.replace("t=1", "t=2")))
        self.hole_it()
        before = open(other, "rb").read(1024)
        out = io.StringIO()
        old_stdout = mod.sys.stdout
        mod.sys.stdout = out
        try:
            code = mod.main(["--from-links", self.links, "--show", "Test Show", "--out", self.dir,
                             "--no-probe", "--episodes", "1", "--only", "E04"])
        finally:
            mod.sys.stdout = old_stdout
        self.assertEqual(code, 0)
        self.assertIn("working on: E04", out.getvalue())
        self.assertFalse(os.path.exists(other + ".progress.json"))   # E05 was not touched
        self.assertEqual(open(other, "rb").read(1024), before)
        self.assertEqual(hashlib.md5(open(self.path, "rb").read()).hexdigest(),
                         hashlib.md5(self.body).hexdigest())         # E04 was repaired

    def test_trust_skips_reading_without_lying_about_it(self):
        Server.served = 0
        out = io.StringIO()
        old = mod.sys.stdout
        mod.sys.stdout = out
        try:
            code = mod.main(["--from-links", self.links, "--show", "Test Show", "--out", self.dir,
                             "--no-probe", "--episodes", "1", "--trust"])
        finally:
            mod.sys.stdout = old
        self.assertEqual(code, 0)
        self.assertEqual(Server.served, 0)
        self.assertIn("taken on trust", out.getvalue())
        stamp = mod._load(self.path)
        self.assertEqual(stamp["verified"]["how"], "trusted")

    def test_the_size_alone_is_not_taken_as_complete(self):
        self.hole_it()
        code, text = self.run_cli()
        self.assertNotIn("already complete: %s" % self.path, text.split("hole")[0])


if __name__ == "__main__":
    unittest.main(verbosity=2)
