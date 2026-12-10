#!/usr/bin/env python3
"""
repair_app_movies.py -- fix every film the official app wrote, for ~6 MiB of data each.

The app damages only the first and last 3 MiB of a file (measured: THE_TRANSFORM.md), so
each film is repaired by fetching 6 MiB of the real object, not by downloading the film
again. Where the server publishes a whole-file MD5, the result is then hashed locally and
compared, so "fixed" means byte-identical, not "probably fine".

Two ways to run it.

From the app's own log (what to use now - no table to maintain, and it handles a series):

    python3 repair_app_movies.py --log logcat.txt . --plan          # what the log names
    python3 repair_app_movies.py --log logcat.txt /path/to/Download/d  # fetch, then write
    python3 repair_app_movies.py --log logcat.txt --fetch-only ...     # phase 1 only, then unplug
    python3 repair_app_movies.py --log logcat.txt --write-only ...     # phase 2, no network at all

Everything goes to `<dir>/.repair_cache` (the bytes) and `<dir>/.repair_state.json` (what was
fetched, its md5, what was written), so a rerun costs nothing and a half-finished run resumes.

The files do not have to be there for phase 1. The log carries each file's name and its length, so
the ends can be fetched anywhere and the writing done later, elsewhere, with no network at all:

    # 1. online, with none of the films present anywhere:
    python3 repair_app_movies.py --log logcat.txt --fetch-only \
        --state /tmp/r/state.json --cache /tmp/r/chunks /tmp/empty
    # 2. carry /tmp/r next to the films, then offline:
    python3 repair_app_movies.py --write-only --state /tmp/r/state.json \
        --cache /tmp/r/chunks /path/to/Download/d
    # --write-only needs no --log: the state file names every file, its length and its windows.

From the old fixed table (kept for the films it names):

    python3 repair_app_movies.py                       # look in the current directory
    python3 repair_app_movies.py /path/to/Download/d   # where the app wrote them
    python3 repair_app_movies.py --verify              # report only, write nothing
    python3 repair_app_movies.py --extend              # also grow files that are short

Films known from the app's own log (2026-12-09), with the signed URLs it used:
    One Night Only     1,056,082,745   md5 verify
    San Andreas        1,000,156,881   md5 verify
    Fast & Furious       812,575,885   md5 verify
    How to Rob a Bank  1,161,797,655   size + structure
    Guarding Stars     1,270,296,656   size + structure
(Normal People S01E12 is a series; pass --series to include it.)
"""
import argparse
import hashlib
import importlib.util
import os
import sys

B = "https://bcdn.hakunaymatata.com"

FILMS = [
    ("One_Night_Only_1080P.mp4", 1056082745, "5aca8814de745b1d296e8ac98821e2e6",
     B + "/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379ac0fe1951b99893da625ae1d7f&t=1796818464"),
    ("San_Andreas_1080P.mp4", 1000156881, "3b8d9052f04d620b3f10536b70d2fc28",
     B + "/resource/h265/5f786035128b8d99dd81fd616e649013.mp4?sign=d5f99303caf85ab93ece6f7f8f1eea6e&t=1796828758"),
    ("Fast__Furious_1080P.mp4", 812575885, "9174b3fcb92697082976cebbc5aee147",
     B + "/resource/h265/0072c5e9e6df5d0f1ed1e04f5df0ca3f.mp4?sign=04cda55307ca0d8b369dd80fa4ece513&t=1796828081"),
    ("How_to_Rob_a_Bank_1080P.mp4", 1161797655, None,
     B + "/resource/h265/594c4d13fa3cee0634e1ba184c0e0b2f.mp4?sign=5caee4bb339ae59138764f528f8429fd&t=1796811181"),
    ("Guarding_Stars__1080P.mp4", 1270296656, None,
     B + "/resource/h265/a929cb8cb64b31769e4ae41b18c03fbd.mp4?sign=65ef0e4294b4cc2eecb50defe5d28fed&t=1796816677"),
]
SERIES = [
    ("Normal_People_2160P_S01_E12.mp4", 921789015, None,
     B + "/resource/0ab45b463e850477b37d5eeb4b2ecc5b.mp4?sign=3bff4a604e56144b4acf5ea7c13e3af6&t=1796816750"),
]

EDGES = 3145728          # 3 MiB at each end - where the writer does its damage


def load_tool():
    here = os.getcwd()
    for cand in (here, os.path.join(here, "toolchain"),
                 os.path.expanduser("~/Moviebox/toolchain"),
                 os.path.expanduser("~/moviebox/toolchain")):
        path = os.path.join(cand, "rewrite_download.py")
        if os.path.isfile(path):
            spec = importlib.util.spec_from_file_location("rw", path)
            mod = importlib.util.module_from_spec(spec)
            spec.loader.exec_module(mod)
            return mod, path
    raise SystemExit("rewrite_download.py not found - run this next to the repo, or clone it")


def find_file(directory, name):
    direct = os.path.join(directory, name)
    if os.path.isfile(direct):
        return direct
    key = name.lower().replace("__", "_").replace("_", "")
    for entry in os.listdir(directory):
        if entry.lower().replace("__", "_").replace("_", "") == key:
            return os.path.join(directory, entry)
    return None


def local_md5(path):
    h = hashlib.md5()
    with open(path, "rb") as fh:
        for chunk in iter(lambda: fh.read(8 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def auto_repair(rw, path, url, size, md5, extend, log=print, start=EDGES):
    """Repair the ends, check the server's md5, and widen the window until it matches.

    Costs 2x the current window per widening, and stops as soon as the md5 says the file is
    the object - so a file whose damage is all in the first few MiB is provably fixed for a
    few MiB of traffic, while a file damaged further in costs more, automatically.
    """
    edges = start
    spent = 0
    while True:
        if edges * 2 >= size:
            log("  widening to the whole file (nothing smaller has worked)")
            edges = size
        windows = rw.edge_windows(os.path.getsize(path), size, edges)
        traffic = sum(b - a + 1 for a, b in windows)
        log(f"  window: first+last {edges / 2**20:.0f} MiB ({traffic / 2**20:.0f} MiB to fetch)")
        blocks, nbytes, runs, secs = rw.compare_windows(
            path, url, windows, write=True, journal_path=path + ".journal", quiet=True)
        spent += traffic
        log(f"  {nbytes:,} B corrected in {len(runs)} spans ({secs:.1f}s)")
        try:
            os.remove(path + ".journal")
        except FileNotFoundError:
            pass
        if not md5:
            return "fixed", f"ends repaired, {spent / 2**20:.0f} MiB fetched; no md5 to confirm with"
        got = local_md5(path)
        if got == md5:
            return "fixed", (f"md5 == server after {spent / 2**20:.0f} MiB fetched -> "
                             f"byte-identical, play it")
        log(f"  md5 still differs ({got[:12]}... vs {md5[:12]}...) - damage reaches further in")
        if edges >= size:
            return "mismatch", f"whole file compared and md5 still differs ({got} vs {md5})"
        edges *= 2


def sample_outside(rw, path, url, size, edges, windows_n):
    """Compare `windows_n` 1 MiB windows spread between the two repaired ends."""
    win = 1 << 20
    lo, hi = min(edges, size // 2), max(size - edges, size // 2)
    offs = sorted({lo + (hi - lo - win) * i // max(windows_n - 1, 1) for i in range(windows_n)})
    bad = total = 0
    for off in offs:
        end = min(off + win, size) - 1
        with open(path, "rb") as fh:
            fh.seek(off)
            mine = fh.read(end - off + 1)
        theirs = rw.http_range(url, off, end)
        diff = sum(1 for a, b in zip(mine, theirs) if a != b)
        total += 1
        if diff:
            bad += 1
            print(f"    @{off:>14,}  {diff:,} B differ")
    return bad, total


def repair_one(rw, path, url, size, md5, write, extend, quiet=True):
    real = os.path.getsize(path)
    if real < size:
        if not extend:
            return "short", f"{real:,} of {size:,} bytes - {size - real:,} missing (rerun with --extend)"
        with open(path, "ab") as fh:
            fh.truncate(size)
        real = size
    windows = rw.edge_windows(real, size, EDGES)
    blocks, nbytes, runs, secs = rw.compare_windows(
        path, url, windows, write=write,
        journal_path=path + ".journal", quiet=quiet)
    if write:
        try:
            os.remove(path + ".journal")
        except FileNotFoundError:
            pass
    if md5 and real == size:
        got = local_md5(path)
        if got == md5:
            verb = "repaired" if write else "differing"
            return "clean" if nbytes == 0 else ("fixed" if write else "needs repair"), (
                f"{nbytes:,} B {verb} in {len(runs)} spans ({secs:.1f}s); "
                f"md5 == server -> byte-identical")
        return "mismatch", (f"{nbytes:,} B repaired but md5 {got[:12]}... != {md5[:12]}... "
                            "- some damage sits outside the two ends; run a full repair")
    if not write:
        return ("clean" if nbytes == 0 else "needs repair"), (
            f"{nbytes:,} B differing in {len(runs)} spans of the two ends "
            f"(repair would fetch {2 * EDGES / 2**20:.0f} MiB)")
    sanity = rw.table_sanity(path, size)
    verdict = "clean" if nbytes == 0 else "fixed" if write else "needs repair"
    return verdict, f"{nbytes:,} B differing in {len(runs)} spans; tables: {sanity}"



# ---------------------------------------------------------------------------------------------
# Two phases: get every byte first, write afterwards.
#
# The table above is a fixed list of films someone typed in. This half reads the app's own logs
# instead, so whatever was downloaded - a film, or twenty episodes of one - is discovered with the
# link and the length the app itself used, then handled offline:
#
#   phase 1  fetch  the first and last EDGES bytes of every file, into a cache, with the md5 of
#                   each window recorded in a state file. Nothing is written yet. This is the only
#                   part that needs the network.
#   phase 2  write  compare what is on disk with the cached window and write only the bytes that
#                   differ. No network at all: pull the cable, then run it.
#
# Rerunning is cheap and safe. A window already in the cache with a matching md5 is not fetched
# again, a file whose ends already match the object is not rewritten, and the state file records
# what happened so the log of a previous run is not needed to resume.
# ---------------------------------------------------------------------------------------------

import json
import random
import time
import urllib.error
import urllib.request
from concurrent.futures import ThreadPoolExecutor

STATE_VERSION = 1
DEFAULT_STATE = ".repair_state.json"
DEFAULT_CACHE = ".repair_cache"
USER_AGENT = "okhttp/4.9.3"


def set_edges(value):
    """How many bytes at each end count as "the ends". Tests use a small number."""
    global EDGES
    EDGES = int(value)


class Target(object):
    """One file the app downloaded, as its own log describes it."""

    def __init__(self, name, url, subject_id="", ep="", size=0, log_path=""):
        self.name = name
        self.url = url
        self.subject_id = subject_id
        self.ep = ep
        self.size = size
        self.log_path = log_path

    def key(self):
        return self.name

    def __repr__(self):
        return "Target(%r, size=%d)" % (self.name, self.size)


def _first_json(text):
    """The first JSON object in `text`, tolerating whatever follows it on the log line."""
    depth = 0
    in_string = False
    escape = False
    for i, ch in enumerate(text):
        if in_string:
            if escape:
                escape = False
            elif ch == "\\":
                escape = True
            elif ch == '"':
                in_string = False
            continue
        if ch == '"':
            in_string = True
        elif ch == "{":
            depth += 1
        elif ch == "}":
            depth -= 1
            if depth == 0:
                try:
                    return json.loads(text[:i + 1])
                except ValueError:
                    return None
    return None


def parse_logs(paths):
    r"""Every completed download the app logged, with its own signed URL and byte length.

    Three lines carry it, and they are logged at different moments:

        I/MB_download: DownloadTaskImpl 新任务, set download path, path = .../d/NAME.mp4   (start)
        D/MB_download: [-------try_update_download_size, net size = 1161797655, ...]       (start)
        I/MB_download: [{"subject_id":"..","ep":"12","url":"https:\/\/bcdn..","path":".."}] (end)

    The name comes from the path line, the length from the size line that follows it, and the
    signed URL from the JSON line the app writes when the task finishes. Each is matched to the
    next task that does not have one yet, in log order - which is how the app logs them, one task
    at a time. A retried task logs its lines twice; the last URL wins because its signature is
    the freshest.
    """
    starts = []      # (line index, file name)
    sizes = []       # (line index, bytes)
    urls = {}        # file name -> dict(url, subject_id, ep)
    first_seen = []  # file names, in the order the app started them

    def note(name):
        if name and name not in first_seen:
            first_seen.append(name)

    for path in paths:
        try:
            with open(path, "r", errors="replace") as fh:
                lines = fh.readlines()
        except OSError as exc:
            print("  cannot read %s: %s" % (path, exc))
            continue
        for i, line in enumerate(lines):
            if "set download path, path = " in line:
                tail = line.split("set download path, path = ", 1)[1].strip()
                name = tail.rsplit("/", 1)[-1].split("]")[0].strip()
                if name:
                    starts.append((i, name))
                    note(name)
            elif "try_update_download_size, net size = " in line:
                tail = line.split("try_update_download_size, net size = ", 1)[1]
                digits = ""
                for ch in tail:
                    if ch.isdigit():
                        digits += ch
                    else:
                        break
                if digits:
                    sizes.append((i, int(digits)))
            elif '"subject_id"' in line and '"url"' in line and '"path"' in line:
                at = line.find('{"subject_id"')
                if at < 0:
                    continue
                obj = _first_json(line[at:])
                if not obj:
                    continue
                raw_path = str(obj.get("path", "")).replace("\\/", "/")
                name = raw_path.rsplit("/", 1)[-1].strip()
                url = str(obj.get("url", "")).replace("\\/", "/")
                if not name or not url.startswith("http"):
                    continue
                urls[name] = {"url": url, "subject_id": str(obj.get("subject_id", "")),
                              "ep": str(obj.get("ep", ""))}
                note(name)

    # A size belongs to the most recent task that started before it and has no size yet.
    by_name = {}
    pointer = 0
    pending = list(starts)
    for index, size in sizes:
        while pointer < len(pending) and pending[pointer][0] < index:
            pointer += 1
        chosen = None
        for back in range(pointer - 1, -1, -1):
            name = pending[back][1]
            if name not in by_name:
                chosen = name
                break
        if chosen:
            by_name[chosen] = size

    targets = []
    for name in first_seen:
        info = urls.get(name)
        if not info:
            continue                     # started but never finished: nothing to repair from
        targets.append(Target(name, info["url"], info["subject_id"], info["ep"],
                              by_name.get(name, 0), paths[0] if paths else ""))
    return targets


def plan_windows(size, edges):
    """The first and last `edges` bytes, as (offset, length) pairs, never overlapping."""
    if size <= 0:
        return []
    if edges * 2 >= size:
        return [(0, size)]
    return [(0, edges), (size - edges, edges)]


def _chunk_name(url, offset, length):
    h = hashlib.sha1(("%s|%d|%d" % (url, offset, length)).encode("utf-8"))
    return h.hexdigest() + ".bin"


def http_range(url, offset, length, retries=3, timeout=60):
    """Fetch exactly `length` bytes at `offset`. Returns the bytes."""
    end = offset + length - 1
    last = None
    for attempt in range(retries):
        try:
            req = urllib.request.Request(url, headers={
                "Range": "bytes=%d-%d" % (offset, end),
                "User-Agent": USER_AGENT,
                "Accept": "*/*",
            })
            with urllib.request.urlopen(req, timeout=timeout) as resp:
                status = getattr(resp, "status", None) or resp.getcode()
                body = resp.read()
                if status == 206:
                    crange = resp.headers.get("Content-Range", "")
                    if crange and not crange.startswith("bytes %d-" % offset):
                        raise IOError("asked for %d, got %r" % (offset, crange))
                    if len(body) != length:
                        raise IOError("short read: %d of %d" % (len(body), length))
                    return body
                if status == 200:
                    # The server ignored Range. Only usable if it sent the whole object.
                    if len(body) < offset + length:
                        raise IOError("server ignored Range and the body is too small")
                    return body[offset:offset + length]
                raise IOError("HTTP %s" % status)
        except Exception as exc:                      # noqa: BLE001 - retried below
            last = exc
            time.sleep(min(2 ** attempt, 8) + random.random())
    raise IOError("gave up on %s @%d: %s" % (url.rsplit("?", 1)[0], offset, last))


class Store(object):
    """The state file and the chunk cache, side by side in the download directory."""

    def __init__(self, state_path, cache_dir):
        self.state_path = state_path
        self.cache_dir = cache_dir
        self.data = {"version": STATE_VERSION, "edges": EDGES, "files": {}}

    def load(self):
        try:
            with open(self.state_path, "r") as fh:
                data = json.load(fh)
            if isinstance(data, dict) and data.get("version") == STATE_VERSION:
                self.data = data
        except (OSError, ValueError):
            pass
        return self

    def save(self):
        tmp = self.state_path + ".tmp"
        with open(tmp, "w") as fh:
            json.dump(self.data, fh, indent=1, sort_keys=True)
        os.replace(tmp, self.state_path)

    def entry(self, name):
        return self.data["files"].setdefault(name, {"chunks": {}})

    def chunk_path(self, chunk):
        return os.path.join(self.cache_dir, chunk)

    def have(self, name, offset, length):
        entry = self.data["files"].get(name) or {}
        chunk = entry.get("chunks", {}).get(str(offset))
        if not chunk or chunk.get("length") != length:
            return None
        path = self.chunk_path(chunk.get("file", ""))
        if not os.path.isfile(path):
            return None
        if chunk.get("md5") and local_md5(path) != chunk["md5"]:
            return None
        return path


def find_local(directory, name):
    """The file as it is on disk, tolerating the app's own name mangling."""
    direct = os.path.join(directory, name)
    if os.path.isfile(direct):
        return direct
    flat = lambda s: s.lower().replace("__", "_").replace("_", "")
    key = flat(name)
    try:
        for entry in os.listdir(directory):
            if flat(entry) == key:
                return os.path.join(directory, entry)
    except OSError:
        pass
    return None


def fetch_phase(targets, directories, store, workers=8, quiet=False):
    """Phase 1: everything the write phase will need, and nothing else."""
    os.makedirs(store.cache_dir, exist_ok=True)
    jobs = []
    plan = []
    for target in targets:
        path = None
        for directory in directories:
            path = find_local(directory, target.name)
            if path:
                break
        real = os.path.getsize(path) if path else 0
        # The log knows how long the file should be, so the ends can be fetched with the file
        # absent, somewhere else, or under another name. That is the point: get the bytes now,
        # find the files later, write offline.
        size = target.size or real
        if not size:
            print("  no length      %s (absent, and the log has no size for it) - cannot plan"
                  % target.name)
            continue
        if path and real != size:
            print("  size differs   %s: %d on disk, %d in the log - planning from the log"
                  % (target.name, real, size))
        if not path:
            print("  absent         %-42s planning from the log's %d bytes"
                  % (target.name[:42], size))
        windows = plan_windows(size, EDGES)
        entry = store.entry(target.name)
        entry.update({"path": os.path.abspath(path) if path else None, "size": size,
                      "url": target.url, "subject_id": target.subject_id, "ep": target.ep,
                      "name": target.name})
        needed = []
        for offset, length in windows:
            if store.have(target.name, offset, length):
                continue
            needed.append((offset, length))
        store.save()
        plan.append((target, size, windows, needed))
        for offset, length in needed:
            jobs.append((target, offset, length))

    total = sum(length for _, _, length in jobs)
    print("\nfetch: %d window(s), %d file(s), %.1f MiB to get"
          % (len(jobs), len(plan), total / 2 ** 20))
    if not jobs:
        print("  every window is already cached - nothing to fetch")
        return 0

    fetched = [0]
    done = [0]

    def work(job):
        target, offset, length = job
        try:
            body = http_range(target.url, offset, length)
        except Exception as exc:                  # noqa: BLE001 - reported per window
            return (target, offset, length, None, str(exc))
        return (target, offset, length, body, None)

    with ThreadPoolExecutor(max_workers=max(1, workers)) as pool:
        for target, offset, length, body, error in pool.map(work, jobs):
            if body is None:
                print("  FAILED  %s @%d: %s" % (target.name, offset, error))
                continue
            name = _chunk_name(target.url, offset, length)
            path = os.path.join(store.cache_dir, name)
            with open(path + ".tmp", "wb") as fh:
                fh.write(body)
            os.replace(path + ".tmp", path)
            entry = store.entry(target.name)
            entry["chunks"][str(offset)] = {
                "length": length, "file": name, "md5": local_md5(path),
                "fetched_at": int(time.time()), "url": target.url,
            }
            store.save()
            fetched[0] += len(body)
            done[0] += 1
            if not quiet:
                print("  got %-42s @%-10d %6.1f MiB  (%.1f/%.1f MiB)"
                      % (target.name[:42], offset, len(body) / 2 ** 20,
                         fetched[0] / 2 ** 20, total / 2 ** 20))
    print("  fetched %.1f MiB over %d window(s)" % (fetched[0] / 2 ** 20, done[0]))
    return 0 if done[0] == len(jobs) else 1


def write_phase(targets, store, directories=None, extend=True, quiet=False):
    """Phase 2: no network. Compare with the cached windows and write the differences.

    The file is looked for again here, in the directories given to this run - so the fetch phase
    can happen on a phone dump in one place and the writing in another, later, offline. A file
    that is shorter than the log says is grown to its real length first, because the last window
    is measured from the end of the object, not the end of the truncated file.
    """
    written = 0
    clean = 0
    missing = 0
    for target in targets:
        entry = store.data["files"].get(target.name)
        if not entry:
            print("  not planned    %s (run the fetch phase first)" % target.name)
            missing += 1
            continue
        size = entry.get("size") or 0
        path = entry.get("path")
        if not path or not os.path.isfile(path):
            found = None
            for directory in (directories or []):
                found = find_local(directory, target.name)
                if found:
                    break
            path = found
            if path:
                entry["path"] = os.path.abspath(path)
                store.save()
        if not path or not os.path.isfile(path):
            print("  gone           %s (not in %s)" % (target.name, ", ".join(directories or [])))
            missing += 1
            continue
        real = os.path.getsize(path)
        if size and real < size:
            if not extend:
                print("  short          %s: %d of %d bytes - rerun without --no-extend to grow it"
                      % (target.name, real, size))
                missing += 1
                continue
            with open(path, "r+b") as fh:
                fh.truncate(size)
            # Growing fills the missing tail with zeros. If any of it falls before the last
            # window, those bytes were never downloaded and no amount of repairing the ends
            # recovers them - say so instead of reporting a clean md5 that will not match.
            gap = max(0, (size - EDGES) - real)
            print("  grown          %-42s %d -> %d bytes%s"
                  % (target.name[:42], real, size,
                     (", but %d bytes before the last window are zeros and cannot be recovered"
                      % gap) if gap else ""))
            if gap:
                entry["gap_bytes"] = gap
        elif size and real > size:
            print("  too long       %s: %d bytes on disk, %d in the log - not touching it"
                  % (target.name, real, size))
            missing += 1
            continue
        windows = plan_windows(size, EDGES)
        chunks = []
        for offset, length in windows:
            chunk = store.have(target.name, offset, length)
            if not chunk:
                print("  no bytes       %s @%d - rerun the fetch phase (online)" % (target.name, offset))
                chunks = None
                break
            chunks.append((offset, length, chunk))
        if not chunks:
            missing += 1
            continue
        changed = 0
        spans = 0
        with open(path, "r+b") as fh:
            for offset, length, chunk_path in chunks:
                with open(chunk_path, "rb") as cfh:
                    want = cfh.read()
                fh.seek(offset)
                have = fh.read(length)
                if have == want:
                    continue
                # Write only the spans that differ, so an untouched file is not rewritten.
                i = 0
                while i < length:
                    if i < len(have) and have[i] == want[i]:
                        i += 1
                        continue
                    start = i
                    while i < length and (i >= len(have) or have[i] != want[i]):
                        i += 1
                    fh.seek(offset + start)
                    fh.write(want[start:i])
                    changed += i - start
                    spans += 1
            fh.flush()
            os.fsync(fh.fileno())
        entry["written_at"] = int(time.time())
        entry["bytes_written"] = changed
        store.save()
        got = local_md5(path)
        entry["md5"] = got
        store.save()
        if changed:
            written += 1
            print("  repaired       %-42s %8.1f MiB written in %d span(s), md5 %s"
                  % (target.name[:42], changed / 2 ** 20, spans, got))
        else:
            clean += 1
            if not quiet:
                print("  already clean  %-42s md5 %s" % (target.name[:42], got))
    print("\nwrite: %d repaired, %d already clean, %d skipped" % (written, clean, missing))
    return 0 if missing == 0 else 1


def main(argv):
    ap = argparse.ArgumentParser(description="Repair what the app wrote: fetch first, write after.")
    ap.add_argument("directory", nargs="*", default=[], help="where the app wrote the files")
    ap.add_argument("--log", action="append", default=[], metavar="FILE",
                    help="the app's logcat dump; repeat for more than one")
    ap.add_argument("--state", default=None, help="state file (default: <dir>/%s)" % DEFAULT_STATE)
    ap.add_argument("--cache", default=None, help="chunk cache (default: <dir>/%s)" % DEFAULT_CACHE)
    ap.add_argument("--edges", type=int, default=EDGES, help="bytes at each end (default 3 MiB)")
    ap.add_argument("--workers", type=int, default=8, help="parallel fetches (default 8)")
    ap.add_argument("--fetch-only", action="store_true", help="phase 1 only: download, write nothing")
    ap.add_argument("--write-only", action="store_true", help="phase 2 only: no network at all")
    ap.add_argument("--plan", action="store_true", help="show what the log says, fetch nothing")
    ap.add_argument("--list-log", action="store_true", help="print every target the log names")
    ap.add_argument("--verify", action="store_true", help="report only, never write")
    ap.add_argument("--no-extend", action="store_true", dest="no_extend",
                    help="never grow a short file to the length the log gives")
    args = ap.parse_args(argv)

    if not args.log:
        # Offline repair with no log at hand: the state file already names every file, its
        # length and its windows, which is everything phase 2 needs.
        if args.write_only:
            base = os.path.abspath((args.directory or ["."])[0])
            store = Store(args.state or os.path.join(base, DEFAULT_STATE),
                          args.cache or os.path.join(base, DEFAULT_CACHE)).load()
            if store.data["files"]:
                targets = [Target(name, entry.get("url", ""), entry.get("subject_id", ""),
                                  entry.get("ep", ""), entry.get("size", 0))
                           for name, entry in store.data["files"].items()]
                print("state: %d file(s) in %s" % (len(targets), store.state_path))
                return write_phase(targets, store,
                                   directories=[os.path.abspath(d) for d in (args.directory or ["."])],
                                   extend=not args.no_extend)
            print("no state file at %s - pass --log to say what to repair" % store.state_path)
            return 2
        return legacy_main(argv)

    set_edges(args.edges)
    directories = [os.path.abspath(d) for d in (args.directory or ["."])]
    targets = parse_logs(args.log)
    if not targets:
        print("no downloads in %s - is this the app's logcat dump?" % ", ".join(args.log))
        return 2
    print("log: %d download(s) in %s" % (len(targets), ", ".join(args.log)))
    if args.list_log:
        for target in targets:
            print("  %-46s size=%-12s ep=%-3s %s" % (target.name, target.size or "?",
                                                      target.ep or "-",
                                                      target.url.rsplit("?", 1)[0]))
        return 0

    base = directories[0]
    store = Store(args.state or os.path.join(base, DEFAULT_STATE),
                  args.cache or os.path.join(base, DEFAULT_CACHE)).load()
    store.data["edges"] = EDGES
    if args.plan:
        total = 0
        for target in targets:
            path = None
            for directory in directories:
                path = find_local(directory, target.name)
                if path:
                    break
            size = target.size or (os.path.getsize(path) if path else 0)
            if not size:
                print("  %-46s no length in the log and no file - cannot plan" % target.name)
                continue
            windows = plan_windows(size, EDGES)
            total += sum(length for _, length in windows)
            print("  %-46s %s  %d window(s), %.1f MiB"
                  % (target.name, "present" if path else "MISSING", len(windows),
                     sum(length for _, length in windows) / 2 ** 20))
        print("  total to fetch: %.1f MiB in one go, then write offline" % (total / 2 ** 20))
        return 0

    rc = 0
    if not args.write_only:
        rc |= fetch_phase(targets, directories, store, workers=args.workers)
        print("\nphase 1 done. The bytes are in %s - you can go offline now." % store.cache_dir)
    if not args.fetch_only and not args.verify:
        rc |= write_phase(targets, store, directories=directories, extend=not args.no_extend)
    return rc


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
