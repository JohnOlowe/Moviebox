#!/usr/bin/env python3
"""Download a whole season straight from the CDN, from one logcat.

The app issues a signed URL per episode when that episode's download task starts, and writes it to
the log.  This script reads those URLs out of a log (both the newer JSON task lines and the older
"OkHttp executeDownload----" blocks), shows which episodes of a season you actually have, and then
downloads the missing ones in parallel - several episodes at once, each with several range requests.

  what do I have?
      python fetch_season.py --log logcat.txt --show "The Secret Circle" --check

  download E04 to the end of season 1 into C:\\Users\\Beloved\\Videos\\Movies\\Current
      python fetch_season.py --log logcat.txt --show "The Secret Circle" --from 4 --out "C:\\...\\Current"

Nothing here needs the app, root, or a decryption step: the URL is the whole capability.  A URL is
good for a few hours after the app asked for it - if the check says 403, take a fresh logcat.
"""

import argparse
import collections
import hashlib
import json
import os
import re
import sys
import threading
import time
import urllib.error
import urllib.request
from concurrent.futures import ThreadPoolExecutor, as_completed

try:                                        # shipped next to this file
    from check_mp4_holes import zero_spans, data_end, MIN_HOLE
except ImportError:                         # pragma: no cover - checker missing
    zero_spans = data_end = None
    MIN_HOLE = 64 << 10

UA = "okhttp/4.9.3"
SEGMENT = 8 << 20          # work unit per range request
WORKERS = 6                # range requests inside one episode
EPISODES = 2               # episodes downloaded at the same time
RETRIES = 4

URL_RE = re.compile(r"https://[a-z0-9.]*hakunaymatata\.com/resource/(?:h265/)?[0-9a-f]{32}\.mp4"
                    r"\?sign=[0-9a-f]+&t=\d+")
TITLE_RE = re.compile(r"S(\d{1,2})\s*[ _]?E(\d{1,3})", re.I)


class Expired(Exception):
    pass


# --------------------------------------------------------------------------- log parsing

def _ep_from_title(title):
    match = TITLE_RE.search(title or "")
    return (int(match.group(1)), int(match.group(2))) if match else None


def parse_log(path):
    """{(season, episode): record} - freshest signature wins; plus a list of unlabelled URLs."""
    try:
        text = open(path, "r", encoding="utf-8", errors="replace").read()
    except OSError as exc:
        raise SystemExit("cannot read %s: %s" % (path, exc))
    text = text.replace("\r\n", "\n")

    found = {}
    loose = []
    titles = {}       # subject id -> series title, when the log names one

    def remember(season, episode, url, size=None, title="", subject="", kind="download", path=""):
        key = (subject or "-", season, episode)
        stamp = int(re.search(r"&t=(\d+)", url).group(1))
        old = found.get(key)
        if old is None or stamp > old["t"]:
            quality = ""
            match = re.search(r"_(\d{3,4}P)_S\d{1,2}_E\d{1,3}", path or "", re.I)
            if match:
                quality = match.group(1).upper()
            found[key] = {"season": season, "episode": episode, "url": url, "size": size,
                          "title": title, "subject": subject, "t": stamp, "kind": kind,
                          "path": path, "quality": quality}

    # 1. Newer builds: one JSON array per download task, with subject_id / ep / se / url / size.
    for line in text.split("\n"):
        if '"url_create_at"' not in line or '"url"' not in line:
            continue
        start = line.find("[{")
        if start < 0:
            continue
        try:
            tasks = json.loads(line[start:])
        except Exception:
            continue
        for task in tasks:
            try:
                url = task["url"].replace("\\/", "/")
                episode = int(task.get("ep") or 0)
                season = int(task.get("se") or 1)
            except (KeyError, TypeError, ValueError):
                continue
            if episode <= 0:
                continue
            size = task.get("size")
            try:
                size = int(size) if size not in (None, "") else None
            except ValueError:
                size = None
            remember(season, episode, url, size, subject=str(task.get("subject_id") or ""),
                     kind="download")

    # 2. Older builds: "OkHttp executeDownload----name = X S01 E04 ..." then a URL nearby.
    # The header line and its url/path continuation lines belong to one episode; the block ends where
    # the next header starts.
    headers = [m.start() for m in re.finditer(r"OkHttp executeDownload----name = ", text)]
    for index, match in enumerate(re.finditer(r"OkHttp executeDownload----name = ([^\n]*)", text)):
        header = match.group(1)
        stop = headers[index + 1] if index + 1 < len(headers) else match.start() + 4000
        window = text[match.start(): min(stop, match.start() + 4000)]
        url_match = URL_RE.search(window)
        where = _ep_from_title(header)
        if not url_match or not where:
            continue
        label = re.search(r"name = (.*?)[，,]\s*resourceId", header)
        label = label.group(1).strip() if label else header.strip()
        subject = re.search(r"subjectId = (\d+)", window)
        series = re.split(r"\s*S\d{1,2}\s*[ _]?E\d", label)[0].strip()
        path_match = re.search(r"path = (\S+\.mp4)", window)
        remember(where[0], where[1], url_match.group(0), None, title=label,
                 subject=subject.group(1) if subject else "", kind="download",
                 path=os.path.basename(path_match.group(1)) if path_match else "")
        if series and subject:
            titles.setdefault(subject.group(1), series)

    # 3. Playback: an addDataSource line names the subject and episode, the next line the URL.
    current = None
    for line in text.split("\n"):
        named = re.search(r"addDataSource:LongVdPlayerBean\(subjectId=(\d+)[^\n]*?"
                          r"subjectName=([^,]*)", line)
        if named:
            titles[named.group(1)] = named.group(2).strip()
        source = re.search(r"addDataSource:LongVdPlayerBean\(subjectId=(\d+)[^\n]*?"
                           r"\bep=(\d+), se=(\d+), subjectName=([^,]*)", line)
        if source:
            current = (source.group(1), int(source.group(2)), int(source.group(3)), source.group(4).strip())
            continue
        play = re.search(r"setPlayerDataSourceAdPrepare,\s+se:(\d+) ep:(\d+), resolution:(\d+).*?url:(\S+)", line)
        if play and current and current[1] == int(play.group(2)) and int(play.group(2)) > 0:
            url = play.group(4)
            if URL_RE.match(url):
                remember(current[2], current[1], url, None, title=current[3],
                         subject=current[0], kind="playback")
            current = None

    # 4. Anything else that looks like a resource URL, for --list-style reporting.
    labelled = {record["url"].split("?")[0] for record in found.values()}
    for url in set(URL_RE.findall(text)):
        if url.split("?")[0] not in labelled:
            loose.append(url)

    return found, loose, titles


# --------------------------------------------------------------------------- http

def probe(url):
    request = urllib.request.Request(url, headers={"Range": "bytes=0-0", "User-Agent": UA})
    try:
        with urllib.request.urlopen(request, timeout=30) as response:
            header = response.headers.get("Content-Range") or ""
    except urllib.error.HTTPError as exc:
        if exc.code in (401, 403, 410):
            raise Expired("HTTP %d - the signature has expired" % exc.code)
        raise RuntimeError("HTTP %d %s" % (exc.code, exc.reason))
    except urllib.error.URLError as exc:
        raise RuntimeError("cannot reach the CDN: %s" % exc.reason)
    match = re.search(r"/(\d+)$", header)
    if not match:
        raise RuntimeError("no Content-Range total (%r)" % header)
    return int(match.group(1))


def fetch_span(url, offset, length, path, state, total, done, lock, report=None,
               counter=None, save_every=32 << 20):
    headers = {"Range": "bytes=%d-%d" % (offset, offset + length - 1), "User-Agent": UA}
    for attempt in range(RETRIES):
        try:
            request = urllib.request.Request(url, headers=headers)
            with urllib.request.urlopen(request, timeout=60) as response:
                body = response.read()
            if len(body) != length:
                raise IOError("short span: %d of %d" % (len(body), length))
            with open(path, "r+b") as handle:
                handle.seek(offset)
                handle.write(body)
            with lock:
                done[0] += length
                state["spans"] = sorted(set(state.get("spans", [])) | {offset})
                if counter is not None:
                    counter[0] += length
                    if counter[0] >= save_every:
                        counter[0] = 0
                        _save(path, state)
                if report is not None:
                    report(length)
            return length
        except (urllib.error.HTTPError, urllib.error.URLError, IOError, TimeoutError) as exc:
            if isinstance(exc, urllib.error.HTTPError) and exc.code in (401, 403, 410):
                raise Expired("HTTP %d" % exc.code)
            if attempt == RETRIES - 1:
                raise
            time.sleep(1.5 * (attempt + 1))


def _sidecar(path):
    return path + ".progress.json"


def _save(path, state):
    try:
        with open(_sidecar(path), "w") as handle:
            json.dump(state, handle)
    except OSError:
        pass


def _load(path):
    try:
        with open(_sidecar(path)) as handle:
            return json.load(handle)
    except (OSError, ValueError):
        return {}


def _enable_ansi():
    """Turn on VT sequences in a Windows console so the block can be redrawn in place."""
    if not sys.stdout.isatty():
        return False
    if os.name != "nt":
        return True
    try:
        import ctypes
        kernel32 = ctypes.windll.kernel32
        handle = kernel32.GetStdHandle(-11)
        mode = ctypes.c_uint32()
        if kernel32.GetConsoleMode(handle, ctypes.byref(mode)):
            kernel32.SetConsoleMode(handle, mode.value | 0x0004)
            return True
    except Exception:  # noqa: BLE001 - an old console just gets the line-by-line fallback
        pass
    return False


class Dashboard:
    """A live block, one line per episode: bar, percent, MiB, speed and ETA, plus a total line."""

    def __init__(self, stream=None, ansi=None, bar=22, window=4.0):
        self.stream = stream or sys.stdout
        self.ansi = _enable_ansi() if ansi is None else ansi
        self.bar = bar
        self.window = window
        self.rows = {}
        self.order = []
        self.lock = threading.RLock()
        self.lines = 0
        self.tty = bool(getattr(self.stream, "isatty", lambda: False)())
        self.drawn = False
        self._stop = threading.Event()
        self._thread = None

    # -- bookkeeping
    def add(self, key, label, total):
        with self.lock:
            self.rows[key] = {"label": label, "total": total, "done": 0, "state": "queued",
                              "samples": collections.deque([(time.time(), 0)], maxlen=200),
                              "began": None, "ended": None, "decile": -1}
            self.order.append(key)

    def progress(self, key, delta):
        with self.lock:
            row = self.rows.get(key)
            if row is None:
                return
            row["done"] += delta
            row["samples"].append((time.time(), row["done"]))
            if row["began"] is None:
                row["began"] = time.time()
            row["state"] = "running"
        if not self.tty:
            self._line_mode(key)

    def begin(self, key):
        with self.lock:
            row = self.rows.get(key)
            if row and row["began"] is None:
                row["began"] = time.time()
            if row:
                row["state"] = "running"

    def finish(self, key, note=""):
        with self.lock:
            row = self.rows.get(key)
            if row:
                row["state"] = "done"
                row["ended"] = time.time()
                row["note"] = note
                if row["total"]:
                    row["done"] = max(row["done"], row["total"]) if note else row["done"]
        self.render()

    def fail(self, key, note):
        with self.lock:
            row = self.rows.get(key)
            if row:
                row["state"] = "failed"
                row["note"] = note
        self.render()

    # -- output
    def log(self, message):
        """A message above the block (finished files, md5s, errors)."""
        with self.lock:
            self._erase()
            self.stream.write(message + "\n")
            self.stream.flush()
            self.lines = 0
        self.render()

    def _erase(self):
        if self.ansi and self.lines:
            self.stream.write("\x1b[%dA\x1b[J" % self.lines)
            self.lines = 0

    def _speed(self, row):
        if row["state"] in ("done", "failed"):
            return 0.0
        samples = row["samples"]
        if len(samples) < 2:
            return 0.0
        end_t, end_b = samples[-1]
        start_t, start_b = samples[0]
        for stamp, count in reversed(samples):
            if end_t - stamp > self.window:
                break
            start_t, start_b = stamp, count
        elapsed = end_t - start_t
        if elapsed <= 0.05:
            return 0.0
        return (end_b - start_b) / elapsed

    @staticmethod
    def _hms(seconds):
        if seconds is None or seconds == float("inf") or seconds < 0:
            return "--:--"
        seconds = int(seconds)
        if seconds >= 3600:
            return "%d:%02d:%02d" % (seconds // 3600, seconds % 3600 // 60, seconds % 60)
        return "%02d:%02d" % (seconds // 60, seconds % 60)

    def _row_text(self, key):
        row = self.rows[key]
        total = row["total"] or 0
        done = min(row["done"], total) if total else row["done"]
        fraction = (done / total) if total else 0.0
        filled = int(round(self.bar * fraction))
        meter = "=" * filled + ">" + "-" * (self.bar - filled) if filled < self.bar else "=" * self.bar
        if row["state"] in ("queued",):
            return "  %-4s [%s]  waiting" % (row["label"], "-" * self.bar)
        if row["state"] == "failed":
            return "  %-4s [%s]  FAILED  %s" % (row["label"], "!" * self.bar, row.get("note", ""))[:120]
        speed = self._speed(row)
        left = (total - done) / speed if speed > 0.01 and total else float("inf")
        if row["state"] == "done":
            took = (row["ended"] - row["began"]) if row["ended"] and row["began"] else 0
            average = (total / took) if took > 0.05 else 0
            return ("  %-4s [%s] 100.0%%  %s / %s MB  done in %s  (%.1f MB/s)"
                    % (row["label"], "=" * self.bar, (done or total) // 10**6, total // 10**6,
                       self._hms(took), average / 1e6))
        return ("  %-4s [%s] %5.1f%%  %s / %s MB  %5.1f MB/s  ETA %s"
                % (row["label"], meter, 100.0 * fraction, done // 10**6, total // 10**6,
                   speed / 1e6, self._hms(left)))

    def _total_text(self):
        total = sum(r["total"] or 0 for r in self.rows.values())
        done = sum(min(r["done"], r["total"] or r["done"]) for r in self.rows.values())
        speed = sum(self._speed(r) for r in self.rows.values())
        if self.rows and all(r["state"] == "done" for r in self.rows.values()):
            return "  %-4s %s of %s MB  complete" % ("all:", done // 10**6, total // 10**6)
        left = (total - done) / speed if speed > 0.01 and total else float("inf")
        return ("  %-4s %s of %s MB  %5.1f MB/s  ETA %s"
                % ("all:", "%d" % (done // 10**6), "%d" % (total // 10**6),
                   speed / 1e6, self._hms(left)))

    def render(self):
        if not self.tty:
            return
        with self.lock:
            if not self.order:
                return
            body = [self._row_text(key) for key in self.order]
            body.append(self._total_text())
            if self.ansi:
                self._erase()
                self.stream.write("\n".join(body) + "\n")
                self.lines = len(body)
            else:                       # cannot redraw: one fresh block, less often
                self.stream.write("\n".join(body) + "\n")
            self.stream.flush()

    def _line_mode(self, key):
        """No console: print a line at every 10% instead."""
        with self.lock:
            row = self.rows.get(key)
            if not row or not row["total"]:
                return
            decile = int(10 * row["done"] / row["total"])
            if decile <= row["decile"]:
                return
            row["decile"] = decile
            message = self._row_text(key).strip()
        self.stream.write(message + "\n")
        self.stream.flush()

    # -- ticking
    def start(self):
        if self.tty and self._thread is None:
            self._thread = threading.Thread(target=self._loop, daemon=True)
            self._thread.start()
        return self

    def _loop(self):
        while not self._stop.wait(0.5):
            self.render()

    def stop(self):
        self._stop.set()
        if self._thread is not None:
            self._thread.join(timeout=2)
        self.render()
        if self.ansi and self.lines:
            self.stream.flush()


def download(url, path, segment=SEGMENT, workers=WORKERS, show_progress=True, report=None):
    """Fetch the whole object into path, resuming whatever a previous run left."""
    total = probe(url)
    state = _load(path)
    if state.get("url", "").split("?")[0] != url.split("?")[0]:
        state = {"url": url, "spans": []}
    state.update({"url": url, "total": total})
    if not os.path.exists(path) or os.path.getsize(path) != total:
        with open(path, "wb") as handle:
            handle.truncate(total)
        state["spans"] = []
    have = set(state.get("spans", []))
    todo = [off for off in range(0, total, segment) if off not in have]
    done = [min(len(have) * segment, total)]
    counter = [0]
    lock = threading.Lock()
    if show_progress and report is None:
        print("      %d of %d spans to fetch, %s MiB total"
              % (len(todo), (total + segment - 1) // segment, total >> 20))
    with ThreadPoolExecutor(max_workers=workers) as pool:
        futures = [pool.submit(fetch_span, url, off, min(segment, total - off), path,
                               state, total, done, lock, report, counter) for off in todo]
        for future in as_completed(futures):
            future.result()
    state["complete"] = True
    state["verified"] = dict(fingerprint(path) or {}, how="downloaded")
    _save(path, state)
    return total


def holes_in(path, minimum=MIN_HOLE):
    """Byte runs of the file that are empty, ignoring the padding after the last sample."""
    if zero_spans is None:
        return []
    runs = zero_spans(path, min_len=minimum)
    end = data_end(path)
    if end is None:
        return runs
    trimmed = []
    for offset, length in runs:
        if offset >= end:
            continue
        trimmed.append((offset, min(end, offset + length) - offset))
    return [(offset, length) for offset, length in trimmed if length >= minimum]


def fill_holes(url, path, runs, segment=SEGMENT, workers=WORKERS, report=None):
    """Fetch only the empty runs of an existing file and write them in place."""
    lock = threading.Lock()
    state = {"url": url, "total": os.path.getsize(path), "spans": []}
    pieces = []
    for offset, length in runs:
        cursor = offset
        end = offset + length
        while cursor < end:
            take = min(segment, end - cursor)
            pieces.append((cursor, take))
            cursor += take
    if report:
        report(0)
    with ThreadPoolExecutor(max_workers=workers) as pool:
        futures = [pool.submit(_fill_piece, url, path, offset, length, report, lock)
                   for offset, length in pieces]
        for future in as_completed(futures):
            future.result()
    mark_complete(path, url, os.path.getsize(path))
    mark_verified(path, url, "repaired")
    return sum(length for _, length in runs)


def _fill_piece(url, path, offset, length, report, lock, retries=RETRIES):
    headers = {"Range": "bytes=%d-%d" % (offset, offset + length - 1), "User-Agent": UA}
    for attempt in range(retries):
        try:
            request = urllib.request.Request(url, headers=headers)
            with urllib.request.urlopen(request, timeout=120) as response:
                body = response.read()
            if len(body) != length:
                raise IOError("short piece: %d of %d" % (len(body), length))
            with open(path, "r+b") as handle:
                handle.seek(offset)
                handle.write(body)
            if report:
                with lock:
                    report(length)
            return length
        except (urllib.error.HTTPError, urllib.error.URLError, IOError, TimeoutError) as exc:
            if isinstance(exc, urllib.error.HTTPError) and exc.code in (401, 403, 410):
                raise Expired("HTTP %d" % exc.code)
            if attempt == retries - 1:
                raise
            time.sleep(1.5 * (attempt + 1))


def fingerprint(path):
    try:
        info = os.stat(path)
    except OSError:
        return None
    return {"size": info.st_size, "mtime": getattr(info, "st_mtime_ns", int(info.st_mtime * 1e9))}


def mark_verified(path, url, how):
    """Remember that this exact file was proved complete, so the next run need not read it again."""
    state = _load(path)
    state.update({"url": url, "total": os.path.getsize(path), "complete": True})
    state["verified"] = dict(fingerprint(path) or {}, how=how)
    _save(path, state)


def already_verified(path, url, known=None):
    known = _load(path) if known is None else known
    stamp = known.get("verified")
    if not stamp:
        return None
    if known.get("url", "").split("?")[0] != url.split("?")[0]:
        return None
    current = fingerprint(path)
    if not current or stamp.get("size") != current["size"] or stamp.get("mtime") != current["mtime"]:
        return None            # the file changed since it was proved good
    return stamp.get("how") or "earlier run"


def mark_complete(path, url, total, segment=SEGMENT):
    """Record in the sidecar that every span of this file is present, so the next run is instant."""
    state = {"url": url, "total": total, "complete": True,
             "spans": list(range(0, total, max(1, segment)))}
    _save(path, state)


def md5_of(path):
    digest = hashlib.md5()
    with open(path, "rb") as handle:
        for chunk in iter(lambda: handle.read(8 << 20), b""):
            digest.update(chunk)
    return digest.hexdigest()


# --------------------------------------------------------------------------- table

def show(records, first, last, probe_links=True):
    """Print the season as a table; return the ones that are usable."""
    usable = []
    print()
    print("  ep   quality  size                state")
    print("  ---- -------- ------------------- ----------------------------------------")
    for episode in range(first, last + 1):
        record = records.get(episode)
        if record is None:
            print("  E%-3d %-8s %-19s %s" % (episode, "-", "-", "no link in this log"))
            continue
        size = record.get("size")
        note = ""
        if probe_links:
            try:
                size = probe(record["url"])
                note = "alive"
            except Expired as exc:
                note = "EXPIRED (%s)" % exc
            except RuntimeError as exc:
                note = "unusable (%s)" % exc
        text = ("%d B (%.0f MB)" % (size, size / 1e6)) if size else "?"
        print("  E%-3d %-8s %-19s %s" % (episode, record.get("quality") or "-", text, note or "not probed"))
        if not probe_links or note == "alive":
            usable.append((episode, record["url"], size))
    print()
    return usable


def write_links(path, records, first, last):
    with open(path, "w", encoding="utf-8") as handle:
        handle.write("# episode\turl\n")
        for episode in range(first, last + 1):
            record = records.get(episode)
            if record:
                handle.write("E%02d\t%s\n" % (episode, record["url"]))
    print("links written to %s" % path)


def read_links(path, season=1, series=""):
    """{episode: record} from a links file: 'E04<TAB>1080P<TAB>size<TAB>url', '#' lines ignored."""
    records = {}
    try:
        text = open(path, "r", encoding="utf-8", errors="replace").read()
    except OSError as exc:
        raise SystemExit("cannot read %s: %s" % (path, exc))
    for line in text.replace("\r\n", "\n").split("\n"):
        line = line.strip()
        if not line or line.startswith("#") or "http" not in line:
            continue
        fields = [field.strip() for field in line.split("\t")]
        match = re.search(r"https?://\S+", line)
        if not match:
            continue
        url = match.group(0)
        episode = None
        for field in fields:
            found = re.match(r"(?:E|Episode\s*)?(\d{1,3})$", field, re.I)
            if found:
                episode = int(found.group(1))
                break
        if episode is None:
            found = re.search(r"_E(\d{1,3})[\._]", url)
            if not found:
                continue
            episode = int(found.group(1))
        quality = next((field.upper() for field in fields if re.fullmatch(r"\d{3,4}P", field, re.I)), "")
        size = next((int(field) for field in fields if field.isdigit() and len(field) > 4), None)
        name = ""
        if series and quality:
            name = "%s_%s_S%02d_E%02d.mp4" % (safe(series), quality, season, episode)
        records[episode] = {"season": season, "episode": episode, "url": url, "size": size,
                            "title": series, "subject": "", "kind": "links",
                            "t": int(re.search(r"&t=(\d+)", url).group(1)),
                            "path": name, "quality": quality}
    if not records:
        raise SystemExit("no links found in %s" % path)
    return records


def attach_paths(text, records, season, series=""):
    """Give every record the app's own file name, when the log mentions one for that episode."""
    names = set(re.findall(r"[A-Za-z0-9_]+?_(?:\d{3,4}P)_S\d{1,2}_E\d{1,3}\.mp4", text))
    for episode, record in records.items():
        if record.get("path"):
            continue
        wanted = [(n, re.search(r"_(\d{3,4}P)_S\d{1,2}_E(\d{1,3})\.mp4", n)) for n in names]
        hits = [(n, m.group(1)) for n, m in wanted
                if m and int(m.group(2)) == episode and re.search(r"_S%02d_" % season, n)]
        label = record.get("title") or series
        if label:
            narrowed = [h for h in hits if safe(label).split("_S")[0].lower() in safe(h[0]).lower()]
            hits = narrowed or hits
        if len({h[0] for h in hits}) == 1:
            record["path"], record["quality"] = hits[0][0], hits[0][1].upper()
    return records


def safe(name):
    return re.sub(r"[^A-Za-z0-9]+", "_", name).strip("_")


def main(argv=None):
    ap = argparse.ArgumentParser(description="Download a whole season from one logcat.")
    ap.add_argument("--log", help="the logcat file")
    ap.add_argument("--from-links", default="",
                    help="a links file instead of a logs: 'E04<TAB>1080P<TAB>size<TAB>url'")
    ap.add_argument("--show", default="", help='series title, e.g. "The Secret Circle"')
    ap.add_argument("--subject", default="", help="subject id, when the log holds several series")
    ap.add_argument("--season", type=int, default=1)
    ap.add_argument("--from", dest="first", type=int, default=1, help="first episode to fetch")
    ap.add_argument("--to", dest="last", type=int, default=0, help="last episode (default: highest in the log)")
    ap.add_argument("--check", action="store_true", help="only report what the log has")
    ap.add_argument("--no-probe", action="store_true", help="do not test the links against the CDN")
    ap.add_argument("--links", default="", help="write ep -> url to this file and stop")
    ap.add_argument("--out", default=".", help="folder to write the videos into")
    ap.add_argument("--pattern", default="{show}_S{season:02d}E{episode:02d}.mp4", help="file name pattern")
    ap.add_argument("--workers", type=int, default=WORKERS, help="range requests per episode")
    ap.add_argument("--episodes", type=int, default=EPISODES, help="episodes at the same time")
    ap.add_argument("--segment", type=int, default=SEGMENT, help="work unit in bytes")
    ap.add_argument("--overwrite", action="store_true", help="download again even if the file is complete")
    ap.add_argument("--plan", action="store_true", help="show the file names it would write, then stop")
    ap.add_argument("--only", default="",
                    help="comma separated episodes to work on, e.g. --only E18,E19,E20 - others untouched")
    ap.add_argument("--trust", action="store_true",
                    help="take files that already have the right size on trust, without reading them")
    ap.add_argument("--md5", action="store_true",
                    help="hash each file when it is done (reads the whole file again - slow on a hard disk)")
    ap.add_argument("--verify", action="store_true",
                    help="scan every file for holes even when a previous run recorded it complete")
    args = ap.parse_args(argv)

    selected = set()
    if args.only:
        for piece in args.only.replace(" ", "").split(","):
            piece = piece.strip()
            if not piece:
                continue
            found = re.search(r"(\d+)$", piece)
            if not found:
                raise SystemExit("--only wants episode numbers, e.g. --only E18,E19,E20")
            selected.add(int(found.group(1)))

    if args.from_links:
        records = read_links(args.from_links, args.season, args.show)
        chosen = args.subject or "-"
        season_length = max(records)
        first = args.first
        last = args.last or season_length
        label = args.show or os.path.basename(args.from_links)
        print("%s - season %d, episodes %d..%d" % (label, args.season, first, last))
        usable = show(records, first, last, probe_links=not args.no_probe)
        if selected:
            usable = [item for item in usable if item[0] in selected]
            if usable:
                print("  working on: %s" % ", ".join("E%02d" % ep for ep, _, _ in usable))
            else:
                print("  none of the selected episodes is in range - nothing to do")
                return 0
        if args.check:
            missing = [ep for ep in range(first, last + 1) if ep not in records]
            print("  %d of %d episodes have a link; missing: %s"
                  % (len(records), last - first + 1,
                     ", ".join("E%02d" % ep for ep in missing) or "none"))
            return 0
        if args.links:
            write_links(args.links, records, first, last)
            return 0
        if not usable:
            raise SystemExit("none of those links is alive any more - take a fresh logcat.")
        return fetch_plan(args, records, usable)


    if not args.log:
        raise SystemExit("give me --log <logcat> or --from-links <links.txt>")

    found, loose, subject_titles = parse_log(args.log)

    # Group by the subject the app named.  A log usually holds one series, but a binge session can
    # hold several, and two different shows both have "E04".
    by_subject = {}
    for (subject, season, episode), record in found.items():
        if season != args.season:
            continue
        by_subject.setdefault(subject or "-", {})[episode] = record

    def titles_of(subject, group):
        names = {r["title"] for r in group.values() if r["title"]}
        if subject in subject_titles:
            names.add(subject_titles[subject])
        return sorted(names)

    chosen = None
    if args.subject:
        chosen = args.subject
        if chosen not in by_subject:
            raise SystemExit("subject %s has no season-%d links in this log. Subjects present: %s"
                             % (chosen, args.season, ", ".join(sorted(by_subject))))
    elif args.show:
        wanted = safe(args.show).lower()
        matching = [s for s, group in by_subject.items()
                    if any(wanted in safe(t).lower() for t in titles_of(s, group))]
        if len(matching) == 1:
            chosen = matching[0]
        elif len(matching) > 1:
            chosen = max(matching, key=lambda s: len(by_subject[s]))
            print("%d subjects carry %r; using the fullest (%s, %d episodes)"
                  % (len(matching), args.show, chosen, len(by_subject[chosen])))
        elif len(by_subject) == 1:
            only = next(iter(by_subject))
            names = titles_of(only, by_subject[only])
            if names:
                raise SystemExit(
                    "the log's only subject, %s, calls itself %r - not %r.\n"
                    "Use --subject %s if you meant that, or take a log of the right series."
                    % (only, ", ".join(names), args.show, only))
            chosen = only
            print("note: the log does not name the series on its download lines; "
                  "using its only subject, %s" % chosen)
        else:
            raise SystemExit(
                "this log covers %d subjects and none of their download lines name %r.\n"
                "Pick one with --subject:\n%s"
                % (len(by_subject), args.show, "\n".join(
                    "  %s  %2d episode(s)  %s" % (s, len(g), ", ".join(titles_of(s, g))[:60])
                    for s, g in sorted(by_subject.items()))))
    elif len(by_subject) == 1:
        chosen = next(iter(by_subject))
    else:
        raise SystemExit("this log covers %d subjects; pass --subject or --show.\n%s"
                         % (len(by_subject), "\n".join(
                             "  %s  %2d episode(s)  %s" % (s, len(g), ", ".join(titles_of(s, g))[:60])
                             for s, g in sorted(by_subject.items()))))

    records = by_subject[chosen]
    try:
        attach_paths(open(args.log, "r", encoding="utf-8", errors="replace").read(), records,
                     args.season, (subject_titles.get(chosen) or args.show))
    except OSError:
        pass
    if not records:
        raise SystemExit("no episode links found for that subject in %s" % args.log)

    season_length = max(records)
    if args.show:
        pattern = re.escape(args.show) + r"\s*S(\d{1,2})\s*[ _]?E(\d{1,3})"
        for match in re.finditer(pattern, open(args.log, "r", encoding="utf-8", errors="replace")
                                 .read().replace("\r\n", "\n"), re.I):
            if int(match.group(1)) == args.season:
                season_length = max(season_length, int(match.group(2)))

    first = args.first
    last = args.last or season_length
    print("%s%s - season %d, episodes %d..%d"
          % (args.show or "(all series)", (" (subject %s)" % chosen) if chosen != "-" else "",
             args.season, first, last))

    usable = show(records, first, last, probe_links=not args.no_probe)
    if selected:
        usable = [item for item in usable if item[0] in selected]
        if usable:
            print("  working on: %s" % ", ".join("E%02d" % ep for ep, _, _ in usable))
        else:
            print("  none of the selected episodes is in range - nothing to do")
            return 0
    if args.check:
        missing = [ep for ep in range(first, last + 1) if ep not in records]
        print("  %d of %d episodes have a link in this log; missing: %s"
              % (len(records), last - first + 1,
                 ", ".join("E%02d" % ep for ep in missing) or "none"))
        return 0

    if args.links:
        write_links(args.links, records, first, last)
        return 0

    if not usable:
        raise SystemExit("none of those links is alive any more - take a fresh logcat from the app.")
    return fetch_plan(args, records, usable)


def fetch_plan(args, records, usable):
    out = os.path.abspath(args.out)
    os.makedirs(out, exist_ok=True)
    plan = []
    tally = {"confirmed": 0, "clean": 0, "repaired": 0, "downloaded": 0}
    for episode, url, size in usable:
        name = records[episode].get("path") or args.pattern.format(
            show=safe(args.show or "episode"), season=args.season, episode=episode)
        path = os.path.join(out, name)
        present = os.path.exists(path)
        if not present or args.overwrite or not size or os.path.getsize(path) != size:
            plan.append((episode, url, path, size, "full", None))
            continue
        known = _load(path)
        if not args.verify:
            how = already_verified(path, url, known)
            if how:
                print("  E%02d confirmed good (%s): %s" % (episode, how, path))
                tally["confirmed"] += 1
                continue
        if args.trust:
            mark_complete(path, url, size)
            mark_verified(path, url, "trusted")
            print("  E%02d taken on trust, not read: %s" % (episode, path))
            tally["confirmed"] += 1
            continue
        print("  E%02d scanning %.0f MB: %s" % (episode, size / 1e6, path), flush=True)
        began_scan = time.time()
        runs = holes_in(path)
        print("  E%02d scanned in %.0f s (%.0f MB/s)" % (episode, time.time() - began_scan,
                                                        size / 1e6 / max(time.time() - began_scan, 0.01)),
              flush=True)
        if runs:
            missing = sum(length for _, length in runs)
            started = len(known.get("spans") or [])
            print("  E%02d on disk but %d hole(s), %.1f MB missing%s: %s"
                  % (episode, len(runs), missing / 1e6,
                     (", %d span(s) recorded from an interrupted run" % started) if started else "",
                     path))
            plan.append((episode, url, path, missing, "fill", runs))
        else:
            print("  E%02d scanned, no holes - now confirmed good: %s" % (episode, path))
            mark_complete(path, url, size)
            mark_verified(path, url, "scanned")
            tally["clean"] += 1

    if not plan:
        print("\nnothing to fetch: %d file(s) already confirmed good, %d scanned and clean just now."
              % (tally["confirmed"], tally["clean"]))
        return 0

    if args.plan:
        for episode, url, path, size, mode, runs in plan:
            verb = "fill" if mode == "fill" else "get "
            print("  E%02d %s %-58s %6.0f MB" % (episode, verb, path, (size or 0) / 1e6))
        print("\nnothing downloaded (--plan).")
        return 0

    total = sum(size or 0 for _, _, _, size, _, _ in plan)
    print("\n%d episode(s), %.1f GB to fetch, %d at a time\n" % (len(plan), total / 1e9, args.episodes))

    board = Dashboard().start()
    for episode, url, path, size, mode, runs in plan:
        board.add(episode, "E%02d" % episode, size or 0)
    board.render()

    failures = []

    def one(item):
        episode, url, path, size, mode, runs = item
        board.begin(episode)
        try:
            began = time.time()
            if mode == "fill":
                fill_holes(url, path, runs, segment=args.segment, workers=args.workers,
                           report=lambda n, ep=episode: board.progress(ep, n))
                got = os.path.getsize(path)
                note = "holes filled in %.0f s" % (time.time() - began)
            else:
                got = download(url, path, segment=args.segment, workers=args.workers,
                               report=lambda n, ep=episode: board.progress(ep, n))
                note = "downloaded in %.0f s" % (time.time() - began)
            board.finish(episode)
            if args.md5:
                digest = md5_of(path)
                board.log("  E%02d  %s  %d B  %s  md5 %s"
                          % (episode, os.path.basename(path), got, note, digest))
            else:
                board.log("  E%02d  %s  %d B  %s"
                          % (episode, os.path.basename(path), got, note))
            return episode, None
        except Expired as exc:
            board.fail(episode, "link expired")
            return episode, "link expired (%s) - take a fresh logcat" % exc
        except Exception as exc:  # noqa: BLE001 - report, keep going
            board.fail(episode, type(exc).__name__)
            return episode, "%s: %s" % (type(exc).__name__, exc)

    with ThreadPoolExecutor(max_workers=max(1, args.episodes)) as pool:
        for episode, error in pool.map(one, plan):
            if error:
                failures.append((episode, error))
                board.log("  E%02d FAILED  %s" % (episode, error))

    board.stop()
    repaired = sum(1 for item in plan if item[4] == "fill")
    print()
    print("  %d file(s) confirmed good without reading them, %d scanned and clean, "
          "%d repaired, %d downloaded."
          % (tally["confirmed"], tally["clean"], repaired, len(plan) - repaired))
    if failures:
        print("finished with %d failure(s):" % len(failures))
        for episode, error in failures:
            print("   E%02d  %s" % (episode, error))
        print("re-run the same command: finished spans are kept in *.progress.json")
        return 1
    print("all %d episode(s) downloaded." % len(plan))
    return 0


if __name__ == "__main__":
    sys.exit(main())
