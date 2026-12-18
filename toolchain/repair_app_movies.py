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
    python3 repair_app_movies.py --log logcat.txt --lengths           # disk vs log vs the server
    python3 repair_app_movies.py --log logcat.txt /path/to/Download/d  # fetch, then write
    python3 repair_app_movies.py --log logcat.txt --fetch-only ...     # phase 1 only, then unplug
    python3 repair_app_movies.py --log logcat.txt --write-only ...     # phase 2, no network at all
    python3 repair_app_movies.py --write-only --restore ...            # undo an accidental growth
    python3 repair_app_movies.py --log logcat.txt --check-middle ...   # is this really that episode?

The length of every file comes from the server's own Content-Range, not from the log: when the app
queues two episodes at once its log can attach one episode's length to the other, and a file that
is then "too long" or "grown" is not damaged - the log's pairing is. `--lengths` shows all three
numbers side by side, and nothing is ever grown unless `--extend` is given.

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
import collections
from collections import Counter
import hashlib
import importlib.util
import os
import re
import shutil
import sys
import threading
import time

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


def _flat(text):
    """Lower-case, letters and digits only - so "The_Secret Circle" and "the secret circle" match."""
    return "".join(ch for ch in str(text).lower() if ch.isalnum())


def select_targets(targets, wanted):
    """Keep only the targets the user named. Returns (kept, unmatched selectors).

    A selector matches when its flattened form appears in the flattened file name, or when it is
    the subject_id. So all of these pick the same file:

        --only "the secret circle"      --only The_Secret_Circle_1080P_S01_E14
        --only e14                      --only 1080P_E14.mp4
    """
    if not wanted:
        return targets, []
    kept, matched = [], set()
    for target in targets:
        haystack = _flat(target.name)
        for want in wanted:
            needle = _flat(want)
            if needle and (needle in haystack or (target.subject_id and
                                                  needle == _flat(target.subject_id))):
                kept.append(target)
                matched.add(want)
                break
    unmatched = [want for want in wanted if want not in matched]
    return kept, unmatched


def read_log_lines(path):
    """Every line of a log, whatever Notepad or PowerShell did to its encoding.

    A log that has been opened and saved on Windows comes back as UTF-8 with a BOM, or as
    UTF-16LE / UTF-16BE, and read as UTF-8 it is half NUL bytes and no matches at all - which
    looks exactly like "the app logged nothing". This sniffs the encoding first.
    """
    with open(path, "rb") as handle:
        raw = handle.read()
    if raw[:2] in (b"\xff\xfe", b"\xfe\xff"):
        text = raw.decode("utf-16", "replace")
    elif raw[:3] == b"\xef\xbb\xbf":
        text = raw[3:].decode("utf-8", "replace")
    elif raw.count(b"\x00") > len(raw) // 4:          # UTF-16 without a BOM
        text = raw.decode("utf-16-le" if raw[1:2] == b"\x00" else "utf-16-be", "replace")
    else:
        text = raw.decode("utf-8", "replace")
    return text.splitlines(True)


URL_LINE = re.compile(r"url = (https?://[^\s\]]+\.mp4(?:\?[^\s\]]*)?)")
SIZE_LINE = re.compile(r"try_update_download_size, net size = (\d+)")


def _episode_key(name):
    """'Legacies S01 E16' and 'Legacies_1080P_S01_E16.mp4' both become 's1e16'."""
    match = re.search(r"s(\d+)\s*[_ ]?e(\d+)", str(name).lower().replace("_", " "))
    return "s%se%s" % (match.group(1), match.group(2)) if match else str(name).strip().lower()


def parse_logs(paths, details=None):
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
    candidates = {}          # name -> {"urls": Counter, "size": int} - see resolve_candidates()
    paused_keys = set()
    nonet_keys = set()
    status_keys = {}
    if details is not None:
        details.setdefault("paused", set())
        details.setdefault("nonet", set())
        details.setdefault("status", {})
    lines_all = []   # every line of every log, in order, for the window scan below
    starts = []      # (line index, file name)
    sizes = []       # (line index, bytes)
    urls = {}        # file name -> dict(url, subject_id, ep)
    first_seen = []  # file names, in the order the app started them

    def note(name):
        if name and name not in first_seen:
            first_seen.append(name)

    for path in paths:
        try:
            lines = read_log_lines(path)
        except OSError as exc:
            print("  cannot read %s: %s" % (path, exc))
            continue
        offset = len(lines_all)
        lines_all.extend(lines)
        for i, line in enumerate(lines):
            if details is not None:
                match = re.search(r"downloadPauseException name:\s*(.+?)[，,]\s*status", line)
                if match:
                    paused_keys.add(_episode_key(match.group(1)))
                match = re.search(r"onStatusChanged[，,]\s*name\s*=\s*(.+?)[，,]\s*status\s*=\s*(\d+)",
                                  line)
                if match:
                    status_keys.setdefault(_episode_key(match.group(1)), set()).add(int(match.group(2)))
                if "noNetWork" in line:
                    match = re.search(r'"ep":"(\d+)"', line)
                    if match:
                        nonet_keys.add(match.group(1))
            if "set download path, path = " in line:
                tail = line.split("set download path, path = ", 1)[1].strip()
                name = tail.rsplit("/", 1)[-1].split("]")[0].strip()
                if name:
                    starts.append((offset + i, name))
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

    # The app also logs the URL of every range request it makes ("thread = ..., url = https://...").
    # Those lines carry no file name, so one is only attributed to the task whose window in the log
    # it falls in - and even then it is treated as a candidate until the origin proves it, because
    # two downloads running at once put their requests in each other's windows.
    for position, (index, name) in enumerate(starts):
        end = starts[position + 1][0] if position + 1 < len(starts) else len(lines_all)
        found = Counter()
        size_in_window = 0
        for j in range(index, min(end, len(lines_all))):
            match = URL_LINE.search(lines_all[j])
            if match:
                found[match.group(1)] += 1
            if not size_in_window:
                match = SIZE_LINE.search(lines_all[j])
                if match:
                    size_in_window = int(match.group(1))
        if found:
            candidates[name] = {"urls": found, "size": size_in_window}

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
    unusable = []
    for name in first_seen:
        info = urls.get(name)
        if not info:
            key = _episode_key(name)
            reason = []
            if key in paused_keys:
                reason.append("paused")
            if any(status in (3, 4) for status in status_keys.get(key, ())):
                reason.append("status %s" % ",".join(str(s) for s in sorted(status_keys[key])))
            unusable.append((name, ", ".join(dict.fromkeys(reason)) or "never finished"))
            continue                     # started but never finished: nothing to repair from
        targets.append(Target(name, info["url"], info["subject_id"], info["ep"],
                              by_name.get(name, 0), paths[0] if paths else ""))
    if details is not None:
        details["candidates"] = candidates
        details["started"] = list(first_seen)
        details["unusable"] = unusable
        details["paused"] = paused_keys
        details["nonet"] = nonet_keys
    return targets


def who_has_size(paths, wanted):
    """Which episode is this many bytes? Reads the logs and prints the lines that say so.

    The app writes the size on the same line as the episode's name when a task finishes:

        D/MB_DownloadImp-Response: [onStatusChanged，name = The Secret Circle S01 E03,status =5,
                                    progress:1639515440, size:1639515440, ...]

    That is a far better witness than pairing a size line with the nearest task, which can attach
    one episode's length to another's name - and did, in this very log. Read-only.
    """
    hits, seen = [], set()
    for path in paths:
        try:
            lines = read_log_lines(path)
        except OSError as exc:
            print("  cannot read %s: %s" % (path, exc))
            continue
        for line in lines:
            if str(wanted) not in line:
                continue
            name = None
            match = re.search(r"name\s*[=:]\s*([^,\]]+)", line)
            if match:
                name = match.group(1).strip()
            if "set download path, path = " in line:
                name = line.split("set download path, path = ", 1)[-1].split("]")[0]
                name = name.rsplit("/", 1)[-1].strip()
            state = ""
            match = re.search(r"status\s*[=:]\s*(\d)", line)
            if match:
                state = "status " + match.group(1)
            if "onDownloadSuccess" in line:
                state = "success"
            key = (name, state, line.strip())
            if key in seen:
                continue
            seen.add(key)
            hits.append((name, state, line.strip()[:180]))
    if not hits:
        print("  nothing in %s gives %d bytes" % (", ".join(paths), wanted))
        return 1
    names = sorted({name for name, _state, _line in hits if name})
    print("  %d line(s) give %d bytes" % (len(hits), wanted))
    if names:
        print("  the log names it: %s" % ", ".join(names))
    for name, state, line in hits[:12]:
        print("    %s%s" % (("[%s] " % state) if state else "", line))
    return 0


PROBE_TTL = 600          # a length probed ten minutes ago is still true; no need to ask again


def prefetch_lengths(targets, store=None, quiet=False, workers=16, label="checking links"):
    """Ask the origin how long every object is - all at once, not one after another.

    This is what used to make the tool look asleep: every episode got its own one-byte request,
    in turn, before any real data moved, and on a slow link fifty of those is a minute of blank
    screen. Now they go out together, a line counts them, and answers are kept in the state file
    for ten minutes so a rerun does not ask twice.
    """
    urls = []
    seen = set()
    for target in targets:
        url = getattr(target, "url", None)
        if url and url not in seen:
            seen.add(url)
            urls.append(url)
    if not urls:
        return {}
    answers = {}
    cached = (store.data.get("probes") if store is not None else None) or {}
    now = time.time()
    todo = []
    for url in urls:
        entry = cached.get(url) or {}
        if entry.get("size") and now - float(entry.get("at") or 0) < PROBE_TTL:
            answers[url] = int(entry["size"])
        else:
            todo.append(url)
    if cached:
        print("  %d of %d link(s) still checked from a moment ago" % (len(answers), len(urls)))
    if not todo:
        return answers
    bar = Progress(label, len(todo), quiet=quiet, counts=True)
    with ThreadPoolExecutor(max_workers=max(1, min(workers, len(todo)))) as pool:
        for position, (url, size) in enumerate(zip(todo, pool.map(probe_length, todo)), 1):
            answers[url] = int(size or 0)
            bar.update(position, note="%d no answer" % sum(1 for s in answers.values() if not s)
                       if not size else "")
            if store is not None and size > 1:
                store.data.setdefault("probes", {})[url] = {"size": int(size), "at": now}
    if not quiet:
        bar.finish()
    if store is not None:
        store.save()
    return answers


def resolve_candidates(unusable, details, quiet=False, lengths=None):
    """Turn a URL recovered from range requests into a real target - only if the origin proves it.

    A task the app paused never writes its own URL, but the app does log the URL of every range
    request it makes. If a task's window in the log holds exactly ONE such URL, and the origin says
    that URL is exactly the length the app recorded for that file, then the URL is that file's:
    one URL, one length, both checked. When the window holds several URLs (two downloads at once)
    nothing is recovered - a wrong URL would write one film's bytes into another.

    Returns (recovered_targets, still_unusable) where the unusable entries gain a reason.
    """
    recovered = []
    left = []
    candidates = details.get("candidates") or {}
    if lengths is None:
        probe_targets = []
        for name, _why in unusable:
            urls = list(((candidates.get(name) or {}).get("urls") or {}))
            if len(urls) == 1:
                probe_targets.append(Target(name, urls[0], "", "", 0, ""))
        lengths = prefetch_lengths(probe_targets, quiet=quiet, label="checking recovered links")
    for name, why in unusable:
        found = candidates.get(name) or {}
        urls = found.get("urls") or {}
        if len(urls) != 1:
            left.append((name, why + (", %d different URLs in its window" % len(urls)
                                      if len(urls) > 1 else ", no URL request logged")))
            continue
        url = list(urls)[0]
        expected = found.get("size") or 0
        origin = lengths.get(url) or 0
        if origin <= 1:
            left.append((name, why + ", the recovered URL no longer answers"))
            continue
        if expected and origin != expected:
            left.append((name, why + ", the recovered URL serves %d bytes but the log says %d"
                         % (origin, expected)))
            continue
        if not quiet:
            print("  recovered      %s\n                 %s\n                 from the task's own"
                  " range requests; the origin serves %d bytes%s"
                  % (name, url.rsplit("?", 1)[0], origin,
                     ", exactly what the app logged" if expected else ""))
        recovered.append(Target(name, url, "", "", expected or origin, ""))
    return recovered, left


def plan_windows(size, edges):
    """The first and last `edges` bytes, as (offset, length) pairs, never overlapping."""
    if size <= 0:
        return []
    if edges * 2 >= size:
        return [(0, size)]
    return [(0, edges), (size - edges, edges)]


def probe_length(url, timeout=20):
    """The whole object's length, in one byte of traffic - or 0 if the server will not say."""
    req = urllib.request.Request(url, headers={
        "Range": "bytes=0-0", "User-Agent": USER_AGENT, "Accept": "*/*"})
    try:
        with urllib.request.urlopen(req, timeout=timeout) as resp:
            crange = resp.headers.get("Content-Range", "")
            if "/" in crange:
                return int(crange.rsplit("/", 1)[1])
            return int(resp.headers.get("Content-Length", 0) or 0)
    except Exception:                                  # noqa: BLE001 - a report, not a repair
        return 0


def _chunk_name(url, offset, length):
    h = hashlib.sha1(("%s|%d|%d" % (url, offset, length)).encode("utf-8"))
    return h.hexdigest() + ".bin"


def http_range(url, offset, length, retries=3, timeout=60, total_out=None):
    """Fetch exactly `length` bytes at `offset`. Returns the bytes.

    The server's own length for the whole object comes back in every Content-Range, so it is
    reported through `total_out` (a list) whenever the caller asks for it - the log's number is a
    hint, this one is the object that is actually being served.
    """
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
                    if total_out is not None and "/" in crange:
                        try:
                            total_out.append(int(crange.rsplit("/", 1)[1]))
                        except ValueError:
                            pass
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


def fetch_phase(targets, directories, store, workers=8, quiet=False, progress=True, lengths=None):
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
        if path and already_complete(store.entry(target.name), real):
            print("  complete       %-42s %d bytes, downloaded by this tool earlier"
                  % (target.name[:42], real))
            continue
        # The log knows how long the file should be, so the ends can be fetched with the file
        # absent, somewhere else, or under another name. That is the point: get the bytes now,
        # find the files later, write offline.
        #
        # But the log is not the authority on that number. The app queues a season's episodes
        # together and logs two tasks at once, and a size line can then be attached to the wrong
        # episode - so two episodes end up "short" and "too long" while both files are perfectly
        # good. One byte of traffic settles it: the server's Content-Range says how long the
        # object it is about to serve really is, and that is what gets planned and written.
        log_size = target.size or 0
        size = log_size or real
        origin = (lengths or {}).get(target.url) or (probe_length(target.url)
                                                     if lengths is None else 0)
        if origin > 1:
            size = origin
        if not size:
            print("  no length      %s (absent, the origin would not say, and the log has no size)"
                  % target.name)
            continue
        if origin <= 1:
            print("  no answer      %-42s the origin would not say; planning from the %s's %d bytes"
                  % (target.name[:42], "log" if log_size else "file", size))
        if path and real != size:
            where = "the origin" if origin > 1 else "the log"
            print("  size differs   %s: %d on disk, %d in %s - planning from that%s"
                  % (target.name, real, size, where,
                     "" if origin > 1 else
                     " (the origin did not answer, so the log's number is being trusted - rerun"
                     " when the link works before writing anything)"))
        if not path:
            print("  absent         %-42s planning from the origin's %d bytes"
                  % (target.name[:42], size))
        windows = plan_windows(size, EDGES)
        entry = store.entry(target.name)
        entry.update({"path": os.path.abspath(path) if path else None, "size": size,
                      "url": target.url, "subject_id": target.subject_id, "ep": target.ep,
                      "name": target.name})
        if origin > 1:
            entry["origin_size"] = origin
        if log_size:
            entry["log_size"] = log_size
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
    _record_origin_lengths(store)
    if not jobs:
        print("  every window is already cached - nothing to fetch")
        return 0

    fetched = [0]
    done = [0]

    def work(job):
        target, offset, length = job
        seen = []
        try:
            body = http_range(target.url, offset, length, total_out=seen)
        except Exception as exc:                  # noqa: BLE001 - reported per window
            return (target, offset, length, None, str(exc), seen)
        return (target, offset, length, body, None, seen)

    bar = Progress("the ends", total, quiet=(quiet or not progress))
    with ThreadPoolExecutor(max_workers=max(1, workers)) as pool:
        for target, offset, length, body, error, seen in pool.map(work, jobs):
            if seen:
                entry = store.entry(target.name)
                if entry.get("origin_size") not in (None, seen[0]):
                    print("  length         %s: the server says %d now and %d a moment ago"
                          % (target.name, seen[0], entry.get("origin_size")))
                entry["origin_size"] = seen[0]
                store.save()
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
            bar.update(fetched[0], note="%s" % _short(target.name, 18))
        if not quiet:
            bar.finish()
    print("  fetched %s over %d window(s)" % (human_bytes(fetched[0]), done[0]))
    return 0 if done[0] == len(jobs) else 1


FILL_CHUNK = 16 << 20         # 16 MiB ranges: fewer round trips, still small enough to resume


def human_bytes(count):
    """1,488,257,024 -> '1.39 GB'.  Nobody reads nine digits off a progress line."""
    count = float(count)
    for unit, scale in (("GB", 1e9), ("MB", 1e6), ("kB", 1e3)):
        if count >= scale:
            return "%.2f %s" % (count / scale, unit) if scale == 1e9 else "%.1f %s" % (count / scale, unit)
    return "%d B" % count


def human_time(seconds):
    seconds = int(max(0, seconds))
    hours, rest = divmod(seconds, 3600)
    minutes, secs = divmod(rest, 60)
    return ("%d:%02d:%02d" % (hours, minutes, secs)) if hours else ("%d:%02d" % (minutes, secs))


class Progress(object):
    """One line, rewritten in place: bar, percentage, bytes, speed, ETA.

        E04 1080P  [#########---------------]  37.4%  546.2 MB / 1.39 GB  58.4 MB/s  ETA 0:14

    It rewrites itself only when the output is a terminal; when the output is a file or a pipe it
    prints one line every few seconds instead, so a saved log stays readable.
    """

    WIDTH = 26

    def __init__(self, label, total, stream=None, quiet=False, in_place=None, every=0.15,
                 counts=False):
        self.label = label
        self.total = max(int(total), 1)
        self.stream = stream if stream is not None else sys.stdout
        self.quiet = quiet
        self.counts = counts
        self.done = 0
        self.started = time.time()
        self.every = every
        self.last_print = 0.0
        self.last_len = 0
        self.printed_done = -1
        self.samples = collections.deque(maxlen=60)
        self.samples.append((self.started, 0))
        if in_place is None:
            in_place = getattr(self.stream, "isatty", lambda: False)()
        self.in_place = bool(in_place) and not quiet

    def speed(self):
        """Bytes a second over the last few samples - a rolling rate, not the average of a stall."""
        if len(self.samples) < 2:
            return 0.0
        for start, done in list(self.samples)[:6]:
            elapsed = self.samples[-1][0] - start
            if elapsed >= 1.0:
                return max(0.0, (self.samples[-1][1] - done) / elapsed)
        start, done = self.samples[0]
        elapsed = self.samples[-1][0] - start
        return (self.samples[-1][1] - done) / elapsed if elapsed > 0.05 else 0.0

    def text(self, note=""):
        fraction = min(1.0, self.done / self.total)
        filled = int(round(self.WIDTH * fraction))
        bar = "#" * filled + "-" * (self.WIDTH - filled)
        if self.counts:
            rate = self.speed()
            return "%s  [%s] %5.1f%%  %d / %d%s%s" % (
                self.label, bar, 100.0 * fraction, self.done, self.total,
                ("  %.0f/s" % rate) if rate >= 1 else "",
                ("  " + note) if note else "")
        rate = self.speed()
        remaining = max(0, self.total - self.done)
        eta = remaining / rate if rate > 0.5 else 0
        return "%s  [%s] %5.1f%%  %s / %s  %s/s  ETA %s%s" % (
            self.label, bar, 100.0 * fraction, human_bytes(self.done), human_bytes(self.total),
            human_bytes(rate), human_time(eta) if eta else "--:--",
            ("  " + note) if note else "")

    def update(self, done, note="", force=False):
        self.done = int(done)
        now = time.time()
        self.samples.append((now, self.done))
        if self.quiet:
            return
        if self.in_place:
            if not force and now - self.last_print < self.every:
                return
            line = self.text(note)
            pad = max(0, self.last_len - len(line))
            self.stream.write("\r" + line + " " * pad)
            self.stream.flush()
            self.last_len = len(line)
        else:
            if not force and now - self.last_print < 5.0 and self.done < self.total:
                return
            self.stream.write("  " + self.text(note) + "\n")
            self.stream.flush()
            self.printed_done = self.done
        self.last_print = now

    def finish(self, note=""):
        self.done = self.total
        if self.quiet:
            return
        if not self.in_place and self.printed_done == self.total:
            return                      # the plain-line mode already said it
        line = self.text(note)
        if self.in_place:
            pad = max(0, self.last_len - len(line))
            self.stream.write("\r" + line + " " * pad + "\n")
        else:
            self.stream.write("  " + line + "\n")
        self.stream.flush()
        self.last_len = 0


def _short(name, width=34):
    """The bar needs a label that fits: 'The_Secret_Circle_1080P_S01_E04.mp4' -> 'E04 1080P'."""
    stem = name[:-4] if name.lower().endswith(".mp4") else name
    parts = [piece for piece in stem.replace("-", "_").split("_") if piece]
    if len(parts) >= 3 and parts[0].lower() in ("the", "a", "an"):
        parts = parts[1:]
    label = " ".join(parts[:2] + [piece for piece in parts if piece.upper().startswith("E") and
                                 piece[1:].isdigit()][-1:])
    return label[:width] if label else stem[:width]


def open_part(path):
    """Open a .part file for writing at absolute offsets, WITHOUT preallocating it.

    An earlier version sized the file to the whole episode up front. That is a one-line way to
    reserve the space, and on Linux it is free - but Windows fills every byte of a grown file with
    zeros, so a 3.9 GB episode meant writing 3.9 GB of nothing to the disk before the first byte of
    video arrived: minutes of apparent silence on a spinning disk, and a scary moment for the free
    space. The file now starts empty and grows as ranges land; each range goes to its own offset.
    """
    if os.path.exists(path):
        return open(path, "r+b")
    return open(path, "w+b")


def already_complete(entry, real):
    """True when this tool downloaded the whole file itself and it has not changed since."""
    mark = entry.get("downloaded_full") or {}
    return bool(mark) and mark.get("size") == real and real > 0


def fill_phase(targets, directories, store, workers=8, quiet=False, extend=False, chunk=None,
               progress=True, hashing=False, lengths=None):
    """Download, whole, every episode the log names that is not in the folder.

    This is the "make the folder match the log" half of --complete: the file is fetched in 8 MiB
    ranges, several at once, into NAME.part, and renamed when the last range lands. The state file
    remembers which ranges arrived, so an interrupted run resumes where it stopped instead of
    starting the episode again.

    Returns (kept, fetched): `kept` are the targets that were already on disk (they go on to the
    repair phases, which fix their ends), `fetched` are the names downloaded from scratch.
    """
    os.makedirs(store.cache_dir, exist_ok=True)
    kept, fetched = [], []
    size_chunk = chunk or FILL_CHUNK
    total_targets = len(targets)
    by_url = {}                   # url -> (name, path) already downloaded or already on disk

    for position, target in enumerate(targets, 1):
        path = None
        for directory in directories:
            path = find_local(directory, target.name)
            if path:
                break
        real = os.path.getsize(path) if path else 0
        if path and real > 0:
            by_url.setdefault(target.url, (target.name, path))
            entry = store.entry(target.name)
            if already_complete(entry, real):
                print("  complete       %-42s %d bytes, downloaded by this tool earlier"
                      % (target.name[:42], real))
                kept.append(target)
                continue
            kept.append(target)
            continue

        directory = directories[0] if directories else "."
        twin = by_url.get(target.url)
        if twin:
            twin_name, twin_path = twin
            twin_size = os.path.getsize(twin_path) if os.path.isfile(twin_path) else 0
            print("  same file      %-42s the app logged this download twice - it is %s%s"
                  % (target.name[:42], twin_name,
                     ", which is already here" if twin_size else ""))
            continue
        origin = (lengths or {}).get(target.url) or (probe_length(target.url)
                                                     if lengths is None else 0)
        if origin <= 1:
            print("  no answer      %-42s the origin would not say how long it is - skipped"
                  % target.name[:42])
            continue
        try:
            free = shutil.disk_usage(directory).free
        except OSError:
            free = origin * 2
        if free < origin + (64 << 20):
            print("  no space       %-42s needs %.1f GB, %.1f GB free in %s"
                  % (target.name[:42], origin / 1e9, free / 1e9, directory))
            continue
        entry = store.entry(target.name)
        entry.update({"path": os.path.abspath(os.path.join(directory, target.name)),
                      "size": origin, "origin_size": origin, "url": target.url,
                      "subject_id": target.subject_id, "ep": target.ep, "name": target.name})
        fill = entry.setdefault("fill", {"size": origin, "done": {}})
        if fill.get("size") != origin:
            fill = entry["fill"] = {"size": origin, "done": {}}
        part = os.path.join(directory, target.name + ".part")
        if os.path.isfile(part) and os.path.getsize(part) > origin:
            os.remove(part)                           # a leftover from a bigger object
            fill = entry["fill"] = {"size": origin, "done": {}}
        # A half-written file: only the ranges that really are inside it count as done. Nothing is
        # preallocated, so the file's length now says exactly how far the writing got.
        if os.path.isfile(part):
            present = os.path.getsize(part)
            kept = {offset: length for offset, length in fill["done"].items()
                    if int(offset) + int(length) <= present}
            if len(kept) != len(fill["done"]):
                fill["done"] = kept
        done = fill["done"]
        windows = []
        offset = 0
        while offset < origin:
            length = min(size_chunk, origin - offset)
            if str(offset) not in done:
                windows.append((offset, length))
            offset += length
        have = sum(int(chunk) for chunk in done.values()) if done else 0
        if not quiet:
            print("  downloading    %s  (%d of %d)  %s, %d range(s)%s"
                  % (target.name, position, total_targets, human_bytes(origin), len(windows),
                     ", %s already here" % human_bytes(have) if have else ""))
        store.save()
        bar = Progress(_short(target.name), origin, quiet=(quiet or not progress))
        if have or bar.in_place:
            bar.update(have, force=True)

        lock = threading.Lock()
        handle = open_part(part)
        got = [0]
        began = time.time()

        def work(job):
            offset, length = job
            try:
                return offset, length, http_range(target.url, offset, length), None
            except Exception as exc:                  # noqa: BLE001 - reported per range
                return offset, length, None, str(exc)

        saved_at = [time.time()]
        try:
            with ThreadPoolExecutor(max_workers=max(1, workers)) as pool:
                for offset, length, body, error in pool.map(work, windows):
                    if body is None:
                        bar.update(have + got[0])
                        print("\r  FAILED  %s @%d: %s" % (target.name, offset, error))
                        continue
                    with lock:
                        handle.seek(offset)
                        handle.write(body)
                    fill["done"][str(offset)] = length
                    got[0] += len(body)
                    bar.update(have + got[0])
                    if time.time() - saved_at[0] >= 3.0:     # not once per range: that is I/O
                        with lock:
                            store.save()
                        saved_at[0] = time.time()
        finally:
            handle.close()
            if not quiet:
                bar.finish("interrupted" if bar.done < origin else "fetched")

        if os.path.getsize(part) < origin:
            with open(part, "r+b") as handle:
                handle.truncate(origin)               # only a few bytes short, or never reached

        missing = [w for w in windows if str(w[0]) not in fill["done"]]
        if missing:
            print("  incomplete     %-42s %d range(s) still missing - run --complete again"
                  % (target.name[:42], len(missing)))
            continue
        os.replace(part, path or os.path.join(directory, target.name))
        final = os.path.join(directory, target.name)
        real = os.path.getsize(final)
        if real != origin:
            print("  WRONG SIZE     %s: %d bytes on disk, the origin serves %d"
                  % (target.name, real, origin))
            continue
        entry.pop("fill", None)
        elapsed = max(time.time() - began, 0.01)
        entry["downloaded_full"] = {"size": real, "at": int(time.time()), "url": target.url}
        if hashing:
            entry["downloaded_full"]["md5"] = local_md5(final)
        entry["path"] = os.path.abspath(final)
        store.save()
        by_url[target.url] = (target.name, final)
        fetched.append(target.name)
        print("  downloaded     %s  %s in %s  (%.1f MB/s)%s"
              % (target.name, human_bytes(real), human_time(elapsed), real / 1e6 / elapsed,
                 (", md5 " + entry["downloaded_full"]["md5"]) if hashing else ""))
    return kept, fetched


def declared_end(path, real=None, head_bytes=64 << 20):
    """Where the file's own MP4 box structure says it ends - offline, and without guessing.

    Every top-level box declares its length, so the last one's offset plus its size is how long the
    object was when the app wrote it. That answers "how long is this episode really" with no
    network - which is exactly what is needed to undo a zero-fill when the log's number is the one
    that is wrong.
    """
    try:
        with open(path, "rb") as fh:
            head = fh.read(head_bytes)
    except OSError:
        return 0
    end = _declared_end_from(head)
    if end <= 0:
        return 0
    if real and end > real:
        return 0                           # the boxes point past the file: not trustworthy
    return end


def _declared_end_from(head):
    """Walk the top-level boxes until they stop making sense; return where the last one ends."""
    off = 0
    end = 0
    seen = 0
    while off + 8 <= len(head) and seen < 64:
        size = int.from_bytes(head[off:off + 4], "big")
        typ = head[off + 4:off + 8]
        if typ.strip(b"\x00") == b"" or size < 8:
            break                          # padding, or junk after the last real box
        if size == 1:
            if off + 16 > len(head):
                return 0
            size = int.from_bytes(head[off + 8:off + 16], "big")
            if size < 16:
                return 0
        end = off + size
        seen += 1
        off += size
    return end if seen >= 2 else 0


IDENTITY_START = 8192          # past the damaged header, whatever the app did to the first bytes
IDENTITY_SAMPLE = 1 << 20      # one MiB is enough to tell two episodes apart
IDENTITY_LIMIT = 0.05          # a damaged window inside the sample is still only ~1% of it


def identity_mismatch(path, chunk_path, real, edges=EDGES):
    """What fraction of one MiB of a file differs from a cached window - None if it cannot tell.

    The app damages fixed windows and nothing else, so any MiB of a file that is not one of those
    windows is the object's own bytes. Comparing one of them is how a file is recognised: a file
    under the wrong name shows a completely different MiB, an honest file shows a few damaged bytes
    at most.
    """
    start = IDENTITY_START
    # Stay clear of both damaged ends: the sample must be bytes nobody ever overwrote.
    length = min(IDENTITY_SAMPLE, real - edges - start)
    if length < 8192:
        return None
    try:
        with open(path, "rb") as fh:
            fh.seek(start)
            mine = fh.read(length)
        with open(chunk_path, "rb") as fh:
            fh.seek(start)
            theirs = fh.read(length)
    except OSError:
        return None
    n = min(len(mine), len(theirs))
    if n <= 0:
        return None
    differ = sum(1 for x, y in zip(mine[:n], theirs[:n]) if x != y)
    return differ / float(n)


def rename_phase(targets, store, directories=None, write=True, quiet=False):
    """Put each episode's file under its own name, proved by a sampled window - not by size.

    Two downloads of one season can be written with their names exchanged, and then no amount of
    size checking will find it: both files are complete and both lengths belong to *some* episode.
    One MiB of each file, compared with the cached window of each URL, says exactly which is which.
    """
    dirs = directories or []
    found = []
    for target in targets:
        entry = store.data["files"].get(target.name) or {}
        path = entry.get("path")
        if not path or not os.path.isfile(path):
            path = None
            for directory in dirs:
                path = find_local(directory, target.name)
                if path:
                    break
        if not path:
            print("  gone           %s" % target.name)
            continue
        found.append((target.name, path, os.path.getsize(path)))
    if not found:
        return 1

    wanted = {}
    problems = 0
    for current, path, real in found:
        best_score = None
        best_name = None
        for target in targets:
            chunk = store.have(target.name, 0, EDGES)
            if not chunk:
                continue
            score = identity_mismatch(path, chunk, real, store.data.get("edges") or EDGES)
            if score is None:
                continue
            if best_score is None or score < best_score:
                best_score, best_name = score, target.name
        if best_score is None:
            print("  cannot tell    %s: no cached window to compare it with" % current)
            problems += 1
            continue
        if best_score > IDENTITY_LIMIT:
            print("  unknown        %s: it matches no episode (closest %.1f%% of a MiB differs)"
                  % (current, best_score * 100))
            problems += 1
            continue
        wanted[path] = (current, best_name, best_score)
        print("  %-14s %-42s is %s (%.2f%% of a MiB differs)"
              % ("ok" if current == best_name else "misnamed", current, best_name,
                 best_score * 100))

    moves = [(path, current, target) for path, (current, target, _) in wanted.items()
             if current != target]
    if not moves:
        print("  every file is already under its own name")
        return 0
    if not write:
        for path, current, target in moves:
            print("  would rename   %s -> %s" % (current, target))
        return 0

    # Two steps, so a swap cannot collide with itself.
    staged = []
    for path, current, target in moves:
        temporary = path + ".renaming"
        os.replace(path, temporary)
        staged.append((temporary, current, target))
    for temporary, current, target in staged:
        destination = os.path.join(os.path.dirname(temporary), target)
        os.replace(temporary, destination)
        entry = store.data["files"].get(target)
        if entry is not None:
            entry["path"] = destination
            entry["renamed_from"] = current
        store.save()
        print("  renamed        %s -> %s" % (current, target))
    return 0


def declared_end_offline(store, name, path, real):
    """Where the file ends, from the MP4 boxes in it - or in the cached first window.

    The app damages the first bytes of every file, so the file's own ftyp/moov are usually garbage
    and say nothing. The repair cache, however, already holds the *real* first window for this URL,
    fetched before anything was written - and that says exactly where the object ends. No network.
    """
    end = declared_end(path, real)
    if end > 0:
        return end, "its own boxes"
    chunk = store.have(name, 0, EDGES)
    if chunk:
        try:
            with open(chunk, "rb") as fh:
                head = fh.read(64 << 20)
        except OSError:
            head = b""
        end = _declared_end_from(head)
        if 0 < end <= real:
            return end, "the boxes in the cached first window"
    return 0, ""


def zero_bytes_in(path, start, end, block=4 << 20):
    """How many of the bytes in [start, end) are zero - used to recognise our own zero-fill."""
    zeros = 0
    try:
        with open(path, "rb") as fh:
            fh.seek(start)
            left = max(0, end - start)
            while left > 0:
                chunk = fh.read(min(block, left))
                if not chunk:
                    break
                left -= len(chunk)
                zeros += chunk.count(0)
    except OSError:
        return 0
    return zeros


def _record_origin_lengths(store):
    """Say it out loud when the log and the server disagree about how long an episode is."""
    for name, entry in store.data["files"].items():
        origin = entry.get("origin_size") or 0
        log_size = entry.get("log_size") or 0
        if origin > 1 and log_size and origin != log_size:
            print("  length         %-42s the log says %d, the origin says %d - using the origin"
                  % (name[:42], log_size, origin))


def lengths_report(targets, directories=None, lengths=None):
    """One byte per file: what the log says, what is on disk, and what the server serves.

    This is the check that settles an episode whose repair went wrong: a file that is "too long"
    is not damaged, it is a different length than the log claims - and when two episodes' lengths
    are swapped, the log is what is wrong, not the video.
    """
    rows = []
    for target in targets:
        path = None
        for directory in (directories or []):
            path = find_local(directory, target.name)
            if path:
                break
        disk = os.path.getsize(path) if path else 0
        origin = (lengths or {}).get(target.url)
        rows.append((target, disk, target.size or 0,
                     origin if origin is not None else probe_length(target.url)))

    print("%-44s %12s %12s %12s  %s"
          % ("file", "on disk", "log says", "origin says", "verdict"))
    for target, disk, log_size, origin in rows:
        if disk and origin:
            if disk == origin:
                verdict = "ok - the right episode at the right length"
            elif disk < origin:
                verdict = "SHORT by %d B" % (origin - disk)
            else:
                verdict = "LONG by %d B (zeros? run --restore)" % (disk - origin)
        elif origin:
            verdict = "absent - the origin serves %d B" % origin
        elif disk:
            verdict = "the origin would not say (log says %d)" % log_size
        else:
            verdict = "absent, and the origin would not say"
        print("%-44s %12s %12s %12s  %s"
              % (target.name[:44], disk or "-", log_size or "-", origin or "?", verdict))

    by_origin = {}
    for target, disk, log_size, origin in rows:
        if origin:
            by_origin.setdefault(origin, []).append(target.name)
    crossed = []
    for target, disk, log_size, origin in rows:
        if not log_size or not origin or log_size == origin:
            continue
        for other in by_origin.get(log_size, []):
            if other != target.name:
                crossed.append((target.name, log_size, other))
    if crossed:
        print("\nthe log's lengths are attached to the wrong episodes:")
        for mine, log_size, other in crossed:
            print("  %s is given %d B by the log - which is what the server serves for %s"
                  % (mine, log_size, other))
        print("  the video is fine; the pairing is not. The fetch phase takes every length from"
              " the server's own Content-Range and ignores the log's, so just run it.")
    return 0


def restore_phase(targets, store, directories=None, write=True, quiet=False):
    """Trim back a file an earlier run grew with zeros.

    Growing a short file fills the tail with zeros, and those bytes are not the film. When the file
    is longer than the object it came from and everything past the object's length is zero, the
    trim is exactly undo - and it is refused when any of those bytes are real.
    """
    trimmed = 0
    tidy = 0
    refused = 0
    for target in targets:
        entry = store.data["files"].get(target.name)
        if not entry:
            print("  not planned    %s (run the fetch phase first)" % target.name)
            refused += 1
            continue
        # Only trust the fetched tail when a length was written down and may be wrong; with no
        # length at all, the boxes path below is the better answer.
        stored = entry.get("origin_size") or 0
        size = object_end(entry, 0)[0] if stored else 0
        path = entry.get("path")
        if not path or not os.path.isfile(path):
            path = None
            for directory in (directories or []):
                path = find_local(directory, target.name)
                if path:
                    break
        if not path:
            print("  gone           %s" % target.name)
            refused += 1
            continue
        real = os.path.getsize(path)
        from_boxes = 0
        if size <= 1:
            # No network and no length in the state: the file's own boxes still say where it ends.
            from_boxes, where = declared_end_offline(store, target.name, path, real)
            if from_boxes <= 0:
                print("  no length      %s: the origin's length is unknown, the file's first bytes"
                      " are the app's damage, and no cached window can say either - run the fetch"
                      " phase (online)" % target.name)
                refused += 1
                continue
            size = from_boxes
            # The boxes are the object's own words about its length, so the state can learn it
            # offline - and every later phase then plans from the truth instead of the log.
            entry["origin_size"] = size
            store.save()
            print("  from the boxes %-42s %s end it at %d bytes"
                  % (target.name[:42], where, size))
        if real <= size:
            print("  nothing to undo %-42s %d bytes, the origin serves %d"
                  % (target.name[:42], real, size))
            tidy += 1
            continue
        extra = real - size
        zeros = zero_bytes_in(path, size, real)
        if zeros != extra:
            print("  not zeros      %s: %d of the %d extra bytes are not zeros - refusing to cut"
                  " real data" % (target.name, extra - zeros, extra))
            refused += 1
            continue
        if not write:
            print("  would restore  %-42s %d -> %d bytes" % (target.name[:42], real, size))
            continue
        with open(path, "r+b") as fh:
            fh.truncate(size)
        entry["bytes_trimmed"] = extra
        entry["restored_at"] = int(time.time())
        entry.pop("gap_bytes", None)
        store.save()
        print("  restored       %-42s %d -> %d bytes (%d zero bytes trimmed)"
              % (target.name[:42], real, size, extra))
        trimmed += 1
    print("\nrestore: %d trimmed, %d already the right length, %d skipped"
          % (trimmed, tidy, refused))
    return 0 if refused == 0 else 1


def check_middle(targets, store, directories=None, windows=3, quiet=False):
    """Sample the middle of every repaired file against the object it was repaired from.

    The ends are the only bytes the tool writes, so a file whose middle belongs to another episode
    would pass every check the write phase makes. Three 1 MiB windows spread through the middle
    settle it, and cost 3 MiB of traffic.
    """
    print("\nmiddle check (online): does the middle of each file match the object it was written from?")
    bad_total = 0
    for target in targets:
        entry = store.data["files"].get(target.name) or {}
        size = entry.get("origin_size") or entry.get("size") or 0
        path = entry.get("path")
        if not path or not os.path.isfile(path):
            path = None
            for directory in (directories or []):
                path = find_local(directory, target.name)
                if path:
                    break
        if not path or not size or not target.url:
            continue
        real = os.path.getsize(path)
        if real < size:
            print("  cannot check   %s: %d of %d bytes" % (target.name, real, size))
            bad_total += 1
            continue
        lo = min(EDGES, size // 3)
        hi = max(size - EDGES, size // 3)
        offsets = sorted({lo + (hi - lo) * i // max(windows - 1, 1) for i in range(windows)})
        bad = 0
        checked = 0
        for offset in offsets:
            length = min(1 << 20, size - offset)
            if length <= 0:
                continue
            try:
                theirs = http_range(target.url, offset, length)
            except Exception as exc:              # noqa: BLE001 - reported, not fatal
                print("  unreadable     %s @%d: %s" % (target.name, offset, exc))
                continue
            with open(path, "rb") as fh:
                fh.seek(offset)
                mine = fh.read(length)
            differ = sum(1 for a, b in zip(mine, theirs) if a != b) + abs(len(mine) - len(theirs))
            checked += 1
            if differ:
                print("  differs        %s @%d: %d B" % (target.name, offset, differ))
                bad += 1
        if not bad and checked:
            print("  ok             %-42s %d window(s) sampled, none differ"
                  % (target.name[:42], checked))
        bad_total += bad
    return 0 if bad_total == 0 else 1


def object_end(entry, fallback=0):
    """How long the object is, according to the bytes already fetched, else the stored numbers.

    The tail window was fetched at `length - window`, so the window's own end IS the object's end.
    That beats any number written down earlier: a state file from an older run can carry a length
    from a different URL for the same name (the app serves two different E03s), and planning the
    tail from that stale length asks for a window that was never fetched - which reads as
    "no bytes, rerun the fetch phase" when the bytes have in fact been sitting in the cache all
    along. Returns (length, source) where source is "tail" or "stored".
    """
    chunks = entry.get("chunks") or {}
    best_offset, best_end = -1, 0
    for offset, chunk in chunks.items():
        try:
            start = int(offset)
            end = start + int(chunk.get("length") or 0)
        except (TypeError, ValueError):
            continue
        if start > best_offset:
            best_offset, best_end = start, end
    if best_offset > 0 and best_end > 0:
        return best_end, "tail"
    return (entry.get("origin_size") or entry.get("size") or fallback), "stored"


def write_phase(targets, store, directories=None, extend=False, quiet=False):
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
        # The server's own length is the object that is being repaired; the log's number is only
        # a hint, and it is the one that is wrong when two episodes are queued together.
        size, source = object_end(entry)
        stored = entry.get("origin_size") or entry.get("size") or 0
        if source == "tail" and stored and size != stored:
            print("  length         %s: the fetched tail ends at %d bytes, not the %d recorded"
                  " earlier - planning from the fetched bytes" % (target.name, size, stored))
            entry["origin_size"] = size
            entry["length_from"] = "tail"
            store.save()
        origin_known = bool(entry.get("origin_size"))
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
        if already_complete(entry, real):
            print("  already whole  %s (this tool downloaded it)" % target.name)
            clean += 1
            continue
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
            extra = real - size
            print("  too long       %s: %d bytes on disk, %d in the %s - not touching it"
                  % (target.name, real, size, "origin" if origin_known else "log"))
            if zero_bytes_in(path, size, real) == extra:
                print("                 the %d extra bytes are all zeros: an earlier run grew this"
                      " file. Run --restore to trim it back to %d bytes." % (extra, size))
            else:
                print("                 the extra bytes are real video. Either this file is"
                      " another episode saved under this name, or the %d bytes came from the log"
                      " pairing this name with a different episode's size line - run --lengths to"
                      " see what the origin itself serves for this URL, and --repair-names to")
                print("                 compare one MiB of each file with each episode's own bytes.")
            missing += 1
            continue
        head_chunk = store.have(target.name, 0, EDGES)
        if head_chunk:
            score = identity_mismatch(path, head_chunk, real, store.data.get("edges") or EDGES)
            if score is not None and score > IDENTITY_LIMIT:
                print("  wrong file     %s: %.1f%% of its first MiB is not this episode - writing"
                      " these ends into it would leave one file with two episodes in it."
                      " Run --repair-names to put the files under their own names."
                      % (target.name, score * 100))
                missing += 1
                continue
        windows = plan_windows(size, EDGES)
        chunks = []
        for offset, length in windows:
            chunk = store.have(target.name, offset, length)
            if not chunk:
                if size and real > size:
                    print("  no bytes       %s @%d (%.1f MiB) - this file is %d bytes longer"
                          " than the object; run again with --restore-first to trim it"
                          % (target.name, offset, length / 2 ** 20, real - size))
                else:
                    print("  no bytes       %s @%d (%.1f MiB) - rerun the fetch phase (online)"
                          % (target.name, offset, length / 2 ** 20))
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


def resolve_edges(args, store=None):
    """Which window size to use: the flag, else what the state was fetched with, else the default.

    A state file records the window it was fetched for. Writing with a different one looks for
    chunk lengths that were never fetched, and every window then reports "no bytes" - so the
    state's own value is used whenever the flag is not given.
    """
    if args.edges:
        set_edges(args.edges)
        return EDGES
    if store is not None:
        stored = store.data.get("edges")
        if isinstance(stored, int) and stored > 0:
            set_edges(stored)
            return EDGES
    set_edges(EDGES)
    return EDGES


def main(argv):
    ap = argparse.ArgumentParser(description="Repair what the app wrote: fetch first, write after.")
    ap.add_argument("directory", nargs="*", default=[], help="where the app wrote the files")
    ap.add_argument("--log", action="append", default=[], metavar="FILE",
                    help="the app's logcat dump; repeat for more than one")
    ap.add_argument("--state", default=None, help="state file (default: <dir>/%s)" % DEFAULT_STATE)
    ap.add_argument("--cache", default=None, help="chunk cache (default: <dir>/%s)" % DEFAULT_CACHE)
    ap.add_argument("--edges", type=int, default=None,
                    help="bytes at each end (default: whatever the state was fetched with, else"
                         " 3 MiB) - the window the bytes were fetched for is the window that must"
                         " be written, so the state wins unless this is given")
    ap.add_argument("--workers", type=int, default=8, help="parallel fetches (default 8)")
    ap.add_argument("--complete", action="store_true",
                    help="make the folder match the log: download whole every episode that is not"
                         " there, then repair the ends of the ones that are")
    ap.add_argument("--fill-workers", type=int, default=8, dest="fill_workers",
                    help="parallel ranges when downloading a missing episode (default 8)")
    ap.add_argument("--fill-chunk", type=int, default=16, dest="fill_chunk", metavar="MiB",
                    help="size of each range when downloading (default 16 MiB: fewer round trips,"
                         " still small enough to resume)")
    ap.add_argument("--md5", action="store_true",
                    help="hash each downloaded episode when it finishes (off by default: it is"
                         " another full read of 1.5 GB and nothing else needs it)")
    ap.add_argument("--no-progress", action="store_true", dest="no_progress",
                    help="one plain line per file instead of the rewriting progress line")
    ap.add_argument("--fetch-only", action="store_true", help="phase 1 only: download, write nothing")
    ap.add_argument("--write-only", action="store_true", help="phase 2 only: no network at all")
    ap.add_argument("--plan", action="store_true", help="show what the log says, fetch nothing")
    ap.add_argument("--list-log", action="store_true", help="print every target the log names")
    ap.add_argument("--who", default=None, metavar="BYTES|FILE",
                    help="read-only: which episode is this many bytes? Pass a size, or the path"
                         " of a file on disk to use its size. Reads the log, fetches nothing.")
    ap.add_argument("--only", action="append", nargs="+", default=[], metavar="NAME",
                    help="repair only the files named here, and leave every other file in the log"
                         " alone; repeat or separate with commas. A fragment of the name is"
                         " enough (--only e14, --only \"the secret circle\"), and a subject_id"
                         " works too. Use --list-log to see the names.")
    ap.add_argument("--verify", action="store_true", help="report only, never write")
    ap.add_argument("--extend", action="store_true",
                    help="grow a short file to the length the origin serves (off by default: the"
                         " bytes it fills with are zeros, not film)")
    ap.add_argument("--no-extend", action="store_true", dest="no_extend",
                    help="kept for compatibility; not growing is now the default")
    ap.add_argument("--restore-first", action="store_true", dest="restore_first",
                    help="trim a file an earlier run grew with zeros, then carry on and write the"
                         " ends in the same run - the one command for a file that is too long")
    ap.add_argument("--restore", action="store_true",
                    help="trim back a file an earlier run grew with zeros (needs the origin's"
                         " length, so run the fetch phase first)")
    ap.add_argument("--check-middle", action="store_true", dest="check_middle",
                    help="after writing, sample 3 MiB from the middle of each file against the"
                         " origin - the only way to know the file is this episode, not another")
    ap.add_argument("--repair-names", action="store_true", dest="repair_names",
                    help="put each episode's file under its own name, proved by comparing one MiB"
                         " with the cached window - for two downloads written the wrong way round")
    ap.add_argument("--lengths", action="store_true",
                    help="online, read-only: what the log says, what is on disk, and what the"
                         " server actually serves - the first thing to run when a repair goes wrong")
    args = ap.parse_args(argv)
    _flat_only = []
    for chunk in args.only:
        for piece in (chunk if isinstance(chunk, list) else [chunk]):
            _flat_only.extend(p.strip() for p in str(piece).split(",") if p.strip())
    args.only = _flat_only

    if not args.log:
        # Offline repair with no log at hand: the state file already names every file, its
        # length and its windows, which is everything phase 2 needs.
        if args.write_only:
            base = os.path.abspath((args.directory or ["."])[0])
            store = Store(args.state or os.path.join(base, DEFAULT_STATE),
                          args.cache or os.path.join(base, DEFAULT_CACHE)).load()
            resolve_edges(args, store)
            if store.data["files"]:
                targets = [Target(name, entry.get("url", ""), entry.get("subject_id", ""),
                                  entry.get("ep", ""), entry.get("size", 0))
                           for name, entry in store.data["files"].items()]
                print("state: %d file(s) in %s" % (len(targets), store.state_path))
                if args.only:
                    targets, unmatched = select_targets(targets, args.only)
                    for want in unmatched:
                        print("  nothing in the state matches: %s" % want)
                    if not targets:
                        print("  nothing selected, so nothing was touched.")
                        return 2
                    print("  only: %d selected" % len(targets))
                directories = [os.path.abspath(d) for d in (args.directory or ["."])]
                rc = 0
                if args.repair_names:
                    rc = rename_phase(targets, store, directories=directories,
                                      write=not args.verify)
                    if not args.restore and not args.verify:
                        return rc | write_phase(targets, store, directories=directories,
                                                extend=args.extend and not args.no_extend)
                    if rc:
                        return rc
                if args.restore or args.restore_first:
                    # Offline, with no log: the cached tail (or the file's own boxes) says where
                    # the object ends, which is all a trim needs.
                    rc = restore_phase(targets, store, directories=directories,
                                       write=not args.verify)
                    if args.restore and not args.restore_first:
                        return rc
                return rc | write_phase(targets, store, directories=directories,
                                        extend=args.extend and not args.no_extend)
            print("no state file at %s - pass --log to say what to repair" % store.state_path)
            return 2
        return legacy_main(argv)

    if args.who is not None:
        wanted = args.who.strip()
        if not wanted.lstrip("-").isdigit() and os.path.isfile(wanted):
            wanted = str(os.path.getsize(wanted))
            print("  %s is %s bytes on disk" % (args.who, wanted))
        if not wanted.isdigit():
            print("--who wants a byte count or a file that exists: %r" % args.who)
            return 2
        return who_has_size(args.log, int(wanted))

    directories = [os.path.abspath(d) for d in (args.directory or ["."])]
    details = {}
    targets = parse_logs(args.log, details)
    started = details.get("started") or []
    unusable = details.get("unusable") or []
    if not targets and not unusable:
        print("no downloads in %s - is this the app's logcat dump?" % ", ".join(args.log))
        return 2
    print("log: %d download(s) with a URL in %s" % (len(targets), ", ".join(args.log)))
    if unusable:
        paused = sum(1 for _name, why in unusable if "paused" in why)
        print("     %d task(s) were started but have no URL of their own in this log"
              " (%d of them the app logged as paused)" % (len(unusable), paused))
    if args.only:
        found, unmatched = select_targets(targets, args.only)
        if unmatched:
            print("  nothing in the log matches: %s" % ", ".join(unmatched))
            print("  the log names these - copy one of them, or a fragment of one:")
            for target in targets:
                print("    %s" % target.name)
        selected_unusable = [(name, why) for name, why in unusable
                             if any(_flat(want) and _flat(want) in _flat(name)
                                    for want in args.only)]
        if not found and not selected_unusable:
            print("  nothing selected, so nothing was touched.")
            return 2
        targets = found
        unusable = selected_unusable
        print("  only: %d file(s) with a URL%s" % (len(targets),
              ", %d whose URL has to be recovered" % len(unusable) if unusable else ""))
        for target in targets:
            print("    %s" % target.name)
        for name, _why in unusable:
            print("    %s (no link yet)" % name)
    if unusable and not args.write_only and not args.list_log:
        # The app logs the URL of every range request too, so a task it never finished can often be
        # recovered from its own traffic - but only when the origin agrees on the length.
        recovered, unusable = resolve_candidates(unusable, details)
        if recovered:
            targets = targets + recovered
            print("     %d recovered from the range requests the app logged, and checked against"
                  " the origin" % len(recovered))
        details["unusable"] = unusable
    if args.list_log:
        for target in targets:
            print("  %-46s size=%-12s ep=%-3s %s" % (target.name, target.size or "?",
                                                      target.ep or "-",
                                                      target.url.rsplit("?", 1)[0]))
        if unusable:
            candidates = details.get("candidates") or {}
            print("")
            print("  started, but the app never wrote a URL of their own:")
            for name, why in unusable:
                hint = ""
                found = candidates.get(name) or {}
                if len(found.get("urls") or {}) == 1:
                    hint = " (recoverable: one URL in its range requests - checked when it runs)"
                elif len(found.get("urls") or {}) > 1:
                    hint = " (%d different URLs in its range requests - too many to trust)" % len(
                        found["urls"])
                print("    %-46s %s%s" % (name, why, hint))
            print("")
            print("  The app signs a URL when a task actually starts moving bytes, and logs the URL"
                  " of every range request it makes. A task it paused or queued writes the file name"
                  " and a status, not a link - but if exactly one URL appears in that task's traffic"
                  " the tool recovers it, and uses it only when the origin confirms the length.")
        print("")
        recoverable = sum(1 for name, _why in unusable
                          if len(((details.get("candidates") or {}).get(name) or {}).get("urls") or {}) == 1)
        print("  %d usable, %d recoverable from range requests, of %d started"
              % (len(targets), recoverable, len(started) or len(targets)))
        return 0

    if args.lengths:
        return lengths_report(targets, directories,
                              lengths=prefetch_lengths(targets, label="checking every link"))

    base = directories[0]
    store = Store(args.state or os.path.join(base, DEFAULT_STATE),
                  args.cache or os.path.join(base, DEFAULT_CACHE)).load()
    resolve_edges(args, store)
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
            if args.complete and not path:
                print("  %-46s download the whole thing, %.1f MiB (the origin decides the"
                      " length)" % (target.name, size / 2 ** 20))
                total += size
                continue
            windows = plan_windows(size, EDGES)
            total += sum(length for _, length in windows)
            print("  %-46s %s  %d window(s), %.1f MiB"
                  % (target.name, "present" if path else "MISSING", len(windows),
                     sum(length for _, length in windows) / 2 ** 20))
        if args.complete:
            print("  total: %.1f MiB to fetch - whole episodes where the folder is empty, three"
                  " MiB at each end where it is not" % (total / 2 ** 20))
        else:
            print("  total to fetch: %.1f MiB in one go, then write offline" % (total / 2 ** 20))
        return 0

    rc = 0
    lengths = {}
    if not args.write_only:
        lengths = prefetch_lengths(targets, store, quiet=args.no_progress)
    if args.complete and not args.write_only:
        print("")
        kept, fetched = fill_phase(targets, directories, store, workers=args.fill_workers,
                                   chunk=max(1, args.fill_chunk) << 20,
                                   progress=not args.no_progress, hashing=args.md5,
                                   lengths=lengths)
        if fetched:
            print("  %d episode(s) downloaded whole, %d already on disk to repair"
                  % (len(fetched), len(kept)))
        targets = kept                        # what was just downloaded needs no repair
        if not targets:
            print("\nnothing on disk to repair. Done.")
            return rc
    if not args.write_only:
        rc |= fetch_phase(targets, directories, store, workers=args.workers,
                          progress=not args.no_progress, lengths=lengths)
        print("\nphase 1 done. The bytes are in %s - you can go offline now." % store.cache_dir)
    if args.restore or args.restore_first:
        rc |= restore_phase(targets, store, directories=directories, write=not args.verify)
        if args.restore and not args.restore_first:
            return rc
    if not args.fetch_only and not args.verify:
        rc |= write_phase(targets, store, directories=directories,
                          extend=args.extend and not args.no_extend)
        if args.check_middle:
            rc |= check_middle(targets, store, directories=directories)
    return rc


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
