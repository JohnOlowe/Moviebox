#!/usr/bin/env python3
"""Download an episode straight from the CDN, without the app.

The app's own downloader is the fragile part: it gives up after a handful of retries and leaves a
preallocated file full of zeros.  The CDN itself is simple - a signed https URL, plain HTTP Range
requests, and the exact length in the Content-Range header.  This script does only that, in
parallel, with resume, and it fills in whatever is missing from a file it finds on disk.

  list the episodes in a logcat:
      python fetch_episode.py --log logcat.txt --list

  download one of them (name matched against the episode's file name in the log):
      python fetch_episode.py --log logcat.txt --name S02E10 --out C:\\Users\\Beloved\\Videos

  repair a file the app left half written - it fetches only the empty parts:
      python fetch_episode.py --log logcat.txt --name S02E10 --out C:\\...\\Downloads --fill

  a URL you already have:
      python fetch_episode.py --url "https://bcdn...mp4?sign=...&t=..." --out .

Nothing here needs the app, a rooted phone, or a decryption step: the URL is the whole capability,
and it expires a few hours after the app asks for it, so take a fresh log if it says 403.
"""

import argparse
import datetime
import hashlib
import json
import os
import re
import sys
import threading
import time
import urllib.error
import urllib.request
from concurrent.futures import ThreadPoolExecutor

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
try:
    from check_mp4_holes import zero_spans, MIN_HOLE
except ImportError:  # pragma: no cover - only when the two files are separated
    zero_spans, MIN_HOLE = None, 64 << 10

UA = "okhttp/4.9.3"          # the app's own user agent; the CDN is happy with it and nothing else
SEGMENT = 4 << 20            # work unit; the app uses 512 KiB, this is fewer round trips
DEFAULT_WORKERS = 6          # same as the app's ThreadSize
RETRIES = 4

URL_RE = re.compile(r"https://[a-z0-9.]*hakunaymatata\.com/resource/[0-9a-f]{32}\.mp4\?sign=[0-9a-f]+&t=\d+")


class Expired(Exception):
    pass


# ---------------------------------------------------------------- log parsing

def parse_log(path):
    """[(file name, title, url, expiry)] - one per episode, freshest signature kept."""
    try:
        text = open(path, "r", encoding="utf-8", errors="replace").read()
    except OSError as exc:
        raise SystemExit("cannot read %s: %s" % (path, exc))

    found = {}
    # The app logs one block per download request: a name, the URL, and the file it will write.
    for block in text.split("OkHttp executeDownload----")[1:]:
        url_match = URL_RE.search(block)
        if not url_match:
            continue
        url = url_match.group(0)
        name_match = re.search(r"name = ([^,\uff0c]+)", block)
        path_match = re.search(r"path = (\S+\.mp4)", block)
        title = name_match.group(1).strip() if name_match else ""
        filename = os.path.basename(path_match.group(1)) if path_match else ""
        if not filename:
            stem = title.replace(" ", "_").replace(",", "")
            filename = (stem or "episode") + ".mp4"
        expiry = int(re.search(r"&t=(\d+)", url).group(1))
        old = found.get(filename)
        if old is None or expiry > old[3]:
            found[filename] = (filename, title, url, expiry)

    # Any URL that only appears bare (a pre-download line) still counts, keyed by its resource id.
    for url in set(URL_RE.findall(text)):
        expiry = int(re.search(r"&t=(\d+)", url).group(1))
        resource = re.search(r"/resource/([0-9a-f]{32})", url).group(1)
        if any(entry[2].split("?")[0] == url.split("?")[0] for entry in found.values()):
            continue
        filename = "resource_%s.mp4" % resource[:8]
        if filename not in found:
            found[filename] = (filename, "", url, expiry)

    return sorted(found.values(), key=lambda entry: entry[0])


def pick(entries, needle):
    """The entry whose file name or title contains needle (case-insensitive)."""
    wanted = needle.lower().replace(" ", "")
    hits = [e for e in entries
            if wanted in e[0].lower().replace("_", "").replace("-", "")
            or (e[1] and wanted in e[1].lower().replace(" ", ""))]
    if not hits:
        raise SystemExit("nothing in the log matches %r. Try --list." % needle)
    if len(hits) > 1:
        print("that matches %d entries, taking the freshest:" % len(hits))
        for entry in hits:
            print("    %s  (t=%d)" % (entry[0], entry[3]))
    return max(hits, key=lambda entry: entry[3])


# ---------------------------------------------------------------- http

def probe(url):
    """The object's exact length, from a one-byte request."""
    request = urllib.request.Request(url, headers={"Range": "bytes=0-0", "User-Agent": UA})
    try:
        with urllib.request.urlopen(request, timeout=30) as response:
            header = response.headers.get("Content-Range") or ""
    except urllib.error.HTTPError as exc:
        if exc.code in (401, 403, 410):
            raise Expired("the link has expired (HTTP %d). Take a fresh logcat from the app and "
                          "use its URL." % exc.code)
        raise SystemExit("the CDN refused the length request: HTTP %d %s" % (exc.code, exc.reason))
    except urllib.error.URLError as exc:
        raise SystemExit("cannot reach the CDN: %s" % exc.reason)
    match = re.search(r"/(\d+)$", header)
    if not match:
        raise SystemExit("the CDN did not send a Content-Range total: %r" % header)
    return int(match.group(1))


def fetch_span(url, offset, length, path, progress, total, state):
    """Download one span and write it at its offset. Returns bytes written."""
    expect_end = offset + length - 1
    last = None
    for attempt in range(RETRIES):
        request = urllib.request.Request(
            url, headers={"Range": "bytes=%d-%d" % (offset, expect_end), "User-Agent": UA})
        try:
            with urllib.request.urlopen(request, timeout=60) as response:
                header = response.headers.get("Content-Range") or ""
                match = re.match(r"bytes (\d+)-(\d+)/(\d+)", header)
                if not match:
                    raise ValueError("no usable Content-Range: %r" % header)
                start, end, size = (int(match.group(1)), int(match.group(2)), int(match.group(3)))
                if start != offset:
                    raise ValueError("asked for %d, the CDN sent %d" % (offset, start))
                if size != total:
                    raise ValueError("the CDN says the file is %d bytes, it was %d" % (size, total))
                body = bytearray()
                while len(body) < length:
                    chunk = response.read(256 << 10)
                    if not chunk:
                        break
                    body += chunk
                if len(body) != length:
                    raise ValueError("got %d bytes of %d" % (len(body), length))
        except Expired:
            raise
        except Exception as exc:  # noqa: BLE001 - retried, then reported
            last = exc
            time.sleep(1.0 + attempt)
            continue
        with open(path, "r+b") as fh:
            fh.seek(offset)
            fh.write(body)
        with state["lock"]:
            state["done"] += length
            state["md5"][offset] = hashlib.md5(bytes(body)).hexdigest()
        progress(offset, length)
        return length
    raise SystemExit("span %d+%d failed %d times: %s" % (offset, length, RETRIES, last))


# ---------------------------------------------------------------- planning

def plan(offsets_free, segment):
    """[(offset, length)] covering every hole, cut down to work units."""
    work = []
    for offset, length in offsets_free:
        pos = offset
        while pos < offset + length:
            take = min(segment, offset + length - pos)
            work.append((pos, take))
            pos += take
    return work


def sidecar_path(path):
    return path + ".parts.json"


def load_sidecar(path):
    try:
        with open(sidecar_path(path), "r", encoding="utf-8") as fh:
            return json.load(fh)
    except (OSError, ValueError):
        return {"file": os.path.basename(path), "done": {}}


def save_sidecar(path, data):
    try:
        with open(sidecar_path(path), "w", encoding="utf-8") as fh:
            json.dump(data, fh, indent=1, sort_keys=True)
    except OSError:
        pass  # a read-only folder should not stop the download


# ---------------------------------------------------------------- main

def main(argv=None):
    ap = argparse.ArgumentParser(description="Download an episode straight from the CDN.")
    ap.add_argument("--log", help="a logcat file to read the signed URL out of")
    ap.add_argument("--name", help="part of the episode's file name, e.g. S02E10")
    ap.add_argument("--url", help="a signed CDN URL, instead of --log/--name")
    ap.add_argument("--out", default=".", help="folder to write into (default: here)")
    ap.add_argument("--list", action="store_true", help="list what the log offers and stop")
    ap.add_argument("--fill", action="store_true",
                    help="keep an existing file and fetch only the empty parts")
    ap.add_argument("--min-hole", type=int, default=MIN_HOLE,
                    help="shortest empty run to refill (default %d)" % MIN_HOLE)
    ap.add_argument("--segment", type=int, default=SEGMENT, help="work unit in bytes")
    ap.add_argument("--workers", type=int, default=DEFAULT_WORKERS, help="parallel requests")
    args = ap.parse_args(argv)

    entries = parse_log(args.log) if args.log else []
    if args.list:
        if not entries:
            raise SystemExit("--list needs --log")
        print("%d episode URL(s) in %s (t = when the signature was issued):" % (len(entries), args.log))
        for filename, title, url, expiry in entries:
            when = datetime.datetime.fromtimestamp(expiry, datetime.timezone.utc)
            print("  %-42s %-28s signed %s UTC" % (filename, title[:28] or "-",
                                                  when.strftime("%Y-%m-%d %H:%M")))
        return 0

    if args.url:
        url = args.url.strip()
        filename = re.search(r"/resource/([0-9a-f]{32})", url)
        filename = "resource_%s.mp4" % (filename.group(1)[:8] if filename else "download")
        title = ""
    elif args.log and args.name:
        filename, title, url, _expiry = pick(entries, args.name)
    else:
        raise SystemExit("give --url, or --log with --name (and --list to see what is in it)")

    os.makedirs(args.out, exist_ok=True)
    path = os.path.join(args.out, filename)
    print("file:  %s" % path)
    if title:
        print("title: %s" % title)

    total = probe(url)
    print("size:  %s bytes (%.1f MiB) - from the CDN, not from a log line" % (
        format(total, ","), total / 2.0 ** 20))

    if os.path.exists(path):
        have = os.path.getsize(path)
        if have > total:
            raise SystemExit("%s is %s bytes, longer than the %s the CDN serves - that is the "
                             "padded file from the old bug, not this one. Trim it first or use "
                             "another --out." % (os.path.basename(path), format(have, ","),
                                                 format(total, ",")))
        if have < total:
            print("note:  the file on disk is %s bytes short; extending it with zeros" % (
                format(total - have, ","),))
            with open(path, "r+b") as fh:
                fh.truncate(total)
        if not args.fill:
            pass  # still fine: only the empty parts get fetched either way
    else:
        with open(path, "wb") as fh:  # sparse on NTFS: no 268 MiB written just to reserve it
            fh.truncate(total)

    holes = zero_spans(path, args.min_hole)
    if not holes:
        print("done:  nothing is missing - the file is already complete.")
        print("       (run check_mp4_holes.py on it if you want the structure report)")
        return 0

    work = plan(holes, args.segment)
    missing = sum(length for _offset, length in work)
    print("holes: %d run(s), %s bytes to fetch (%.1f MiB)" % (
        len(holes), format(missing, ","), missing / 2.0 ** 20))
    for offset, length in holes[:6]:
        print("       %14s .. %-14s %s bytes" % (format(offset, ","),
                                                 format(offset + length, ","), format(length, ",")))
    if len(holes) > 6:
        print("       ... and %d more" % (len(holes) - 6))

    state = {"lock": threading.Lock(), "done": 0, "md5": {}}
    started = time.time()

    def progress(_offset, _length):
        done = state["done"]
        rate = done / max(time.time() - started, 0.001) / 2.0 ** 20
        percent = 100.0 * done / missing if missing else 100.0
        sys.stdout.write("\r  %5.1f%%  %8.1f / %.1f MiB  %5.1f MiB/s" % (
            percent, done / 2.0 ** 20, missing / 2.0 ** 20, rate))
        sys.stdout.flush()

    print("fetch: %d span(s) over %d connection(s)" % (len(work), args.workers))
    with ThreadPoolExecutor(max_workers=max(1, args.workers)) as pool:
        futures = [pool.submit(fetch_span, url, offset, length, path, progress, total, state)
                   for offset, length in work]
        for future in futures:
            future.result()
    sys.stdout.write("\n")

    record = load_sidecar(path)
    record.update({"total": total, "url": url.rsplit("?", 1)[0], "segment": args.segment,
                   "min_hole": args.min_hole, "updated": datetime.datetime.now().isoformat(" ", "seconds")})
    record["done"].update({str(offset): digest for offset, digest in state["md5"].items()})
    save_sidecar(path, record)

    left = zero_spans(path, args.min_hole)
    size_now = os.path.getsize(path)
    digest = hashlib.md5()
    with open(path, "rb") as fh:
        for block in iter(lambda: fh.read(4 << 20), b""):
            digest.update(block)
    print("size:  %s bytes (%.1f MiB) in %.0f s" % (format(size_now, ","),
                                                   size_now / 2.0 ** 20, time.time() - started))
    print("md5:   %s" % digest.hexdigest())
    if left:
        print("WARNING: %d empty run(s) are still there - the CDN did not serve every span" % len(left))
        for offset, length in left[:5]:
            print("         %s .. %s" % (format(offset, ","), format(offset + length, ",")))
        return 1
    if size_now != total:
        print("WARNING: the file is %s bytes, the CDN says %s" % (format(size_now, ","), format(total, ",")))
        return 1
    print("done:  complete - no empty runs, and the length matches the CDN exactly.")
    return 0


if __name__ == "__main__":
    try:
        sys.exit(main())
    except Expired as exc:
        print("\n%s" % exc)
        sys.exit(3)
    except KeyboardInterrupt:
        print("\nstopped - run the same command again and it carries on from what is already there")
        sys.exit(130)
