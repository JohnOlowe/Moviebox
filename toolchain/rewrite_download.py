#!/usr/bin/env python3
"""
rewrite_download.py -- turn a half-broken offline copy into the real file.

The app's own log gives us signed URLs of the shape

    https://bcdn.hakunaymatata.com/resource/h265/<md5>.mp4?sign=<hex>&t=<int>

and those URLs serve the untouched MP4. This tool uses one to fix a local copy, three ways:

  verify   compare the local file against the server block by block and report the damage
           map (how many bytes differ, which ranges). Writes nothing.
  repair   same pass, but overwrite every block that differs, in place, resumably.
           Use --header-only N to only look at the first N bytes - that is the cheap
           experiment: the box headers and moov live there, and if they are the only damage
           the file plays again for a few MB of traffic.
  fetch    download the object from scratch into <out>.part, resuming from a journal, and
           verify the MD5 against the OSS ETag when the ETag is a plain MD5.

Examples

    python3 toolchain/rewrite_download.py verify  One_Night_Only_1080P.mp4 '<url>'
    python3 toolchain/rewrite_download.py repair  One_Night_Only_1080P.mp4 '<url>' --header-only 8388608
    python3 toolchain/rewrite_download.py fetch   One_Night_Only_1080P.mp4 '<url>'

Nothing is deleted and nothing is written until a block is known to differ. The journal
(<file>.journal) records finished blocks so an interrupted run resumes instead of restarting.

Stdlib only.
"""
import argparse
import concurrent.futures
import hashlib
import json
import os
import sys
import threading
import time
import urllib.error
import urllib.request

UA = "okhttp/4.9.3"
BLOCK = 4 << 20
RETRIES = 4


def http_range(url, start, end):
    last = None
    for attempt in range(RETRIES):
        try:
            req = urllib.request.Request(
                url, headers={"Range": f"bytes={start}-{end}", "User-Agent": UA})
            with urllib.request.urlopen(req, timeout=120) as r:
                return r.read()
        except (urllib.error.URLError, urllib.error.HTTPError, TimeoutError) as exc:
            last = exc
            code = getattr(exc, "code", None)
            if code in (403, 404):
                raise SystemExit(f"server refused the range {start}-{end}: {exc}")
            time.sleep(1.5 * (attempt + 1))
    raise SystemExit(f"giving up on range {start}-{end}: {last}")


def ask_size(url):
    req = urllib.request.Request(url, headers={"Range": "bytes=0-0", "User-Agent": UA})
    with urllib.request.urlopen(req, timeout=60) as r:
        h = {k.lower(): v for k, v in r.headers.items()}
    cr = h.get("content-range", "")
    if "/" not in cr:
        raise SystemExit(f"no content-range; server said {h.get('content-type')}")
    return int(cr.rsplit("/", 1)[1]), h


def walk_top(data, limit=8):
    out, off = [], 0
    while off + 8 <= len(data) and len(out) < limit:
        size = int.from_bytes(data[off:off + 4], "big")
        typ = data[off + 4:off + 8]
        if size == 1:
            size = int.from_bytes(data[off + 8:off + 16], "big")
        out.append((off, size, typ))
        if size < 8:
            return out
        if size == 0:
            break
        off += size
    return out


def table_sanity(path, size):
    """Read moov and check its sample tables can describe the mdat that follows.

    A file whose moov survived is a file that will demux; this catches the case where the
    header was patched but a table entry is still wrong, without downloading anything.
    """
    try:
        with open(path, "rb") as fh:
            head = fh.read(8 << 20)
    except OSError as exc:
        return f"cannot read: {exc}"
    if head[4:8] != b"ftyp":
        return "no ftyp - header still damaged"
    boxes = {t: (o, sz) for o, sz, t in walk_top(head)}
    if b"moov" not in boxes:
        return "no moov in the first 8 MiB"
    mo, msz = boxes[b"moov"]
    moov = head[mo:mo + msz]
    def find_atom(name, buf=moov):
        i = buf.find(name)
        if i < 4:
            return None
        start = i - 4
        length = int.from_bytes(buf[start:i], "big")
        return buf[start + 8:start + length] if 0 < length <= len(buf) - start else None
    stsz, stco = find_atom(b"stsz"), find_atom(b"stco")
    if not stsz or not stco:
        return "moov present but stsz/stco not found"
    try:
        sample_size = int.from_bytes(stsz[4:8], "big")
        count = int.from_bytes(stsz[8:12], "big")
        entries = int.from_bytes(stco[4:8], "big")
        if entries == 0:
            return "stco has no entries - moov damaged"
        last = int.from_bytes(stco[8 + 4 * (entries - 1):12 + 4 * entries], "big")
    except Exception:
        return "moov tables unreadable - still damaged"
    fits = last < size
    return (f"{count:,} samples ({sample_size} B each), {entries:,} chunk offsets, "
            f"highest offset {last:,} -> {'inside' if fits else 'OUTSIDE'} the file "
            f"({size:,} B)")


def describe(path, size):
    """Structure check: is the repaired file a box chain that adds up to its own length?"""
    if not os.path.exists(path):
        return "missing"
    real = os.path.getsize(path)
    with open(path, "rb") as fh:
        head = fh.read(1 << 20)
    if head[4:8] != b"ftyp":
        return f"no ftyp at 0 (first 8 bytes {head[:8].hex(' ')})"
    boxes = walk_top(head)
    names = "  ".join(f"{t.decode('latin1', 'replace')}@{o:,}" for o, s, t in boxes)
    want = [t for o, s, t in boxes]
    ok = b"moov" in want and b"mdat" in want
    note = f"{names}"
    if real != size:
        note += f"\n  length is {real:,} but the object is {size:,} - still short or truncated"
    return note + ("" if ok else "\n  (mdat not inside the first 1 MiB - normal for a big moov)")


def load_journal(path):
    """{"checked": [block offsets compared], "damaged": [...], "fixed": [...]}"""
    try:
        with open(path) as fh:
            j = json.load(fh)
        return {k: set(j.get(k, [])) for k in ("checked", "damaged", "fixed")}
    except Exception:
        return {"checked": set(), "damaged": set(), "fixed": set()}


def save_journal(path, j):
    tmp = path + ".tmp"
    with open(tmp, "w") as fh:
        json.dump({k: sorted(v) for k, v in j.items()}, fh)
    os.replace(tmp, path)


def runs_within(mine, theirs, base, limit=5000):
    """Exact differing byte runs inside one block."""
    out, cur = [], None
    for i in range(len(mine)):
        if mine[i] != theirs[i]:
            if cur and cur[1] == base + i - 1:
                cur[1] = base + i
            else:
                if cur:
                    out.append(tuple(cur))
                cur = [base + i, base + i]
            if len(out) >= limit:
                break
    if cur:
        out.append(tuple(cur))
    return out


def edge_windows(size, total, edges):
    """The windows the app's writer actually damages: the first and last `edges` bytes."""
    size = min(size, total)
    head_end = min(edges, size)
    tail_start = max(head_end, size - edges)
    win = []
    if head_end > 0:
        win.append((0, head_end - 1))
    if tail_start < size:
        win.append((tail_start, size - 1))
    return win


def compare_windows(local, url, windows, write, journal_path, quiet=False):
    """Compare only the given byte windows; fetch only those ranges."""
    j = load_journal(journal_path)
    damaged_blocks = damaged_bytes = 0
    runs, t0 = [], time.time()
    span_total = sum(b - a + 1 for a, b in windows)
    done_bytes = 0
    for wstart, wend in windows:
        pos = wstart
        while pos <= wend:
            end = min(pos + BLOCK - 1, wend)
            if write and pos in j["checked"] and pos not in j["damaged"]:
                done_bytes += end - pos + 1
                pos = end + 1
                continue
            with open(local, "rb") as fh:
                fh.seek(pos)
                mine = fh.read(end - pos + 1)
            theirs = http_range(url, pos, end)
            if len(theirs) != len(mine):
                theirs = theirs[:len(mine)]
            if mine != theirs:
                damaged_blocks += 1
                damaged_bytes += sum(1 for a, b in zip(mine, theirs) if a != b)
                runs.extend(runs_within(mine, theirs, pos))
                j["damaged"].add(pos)
                if write:
                    with open(local, "r+b") as fh:
                        fh.seek(pos)
                        fh.write(theirs)
                        fh.flush()
                        os.fsync(fh.fileno())
                    j["fixed"].add(pos)
            else:
                j["damaged"].discard(pos)
            if not write:
                j["checked"].add(pos)
            save_journal(journal_path, j)
            done_bytes += end - pos + 1
            pos = end + 1
            if not quiet:
                pct = done_bytes * 100 // max(span_total, 1)
                sys.stderr.write(f"\r  {pct:3d}%  {done_bytes >> 20}/{span_total >> 20} MiB  "
                                 f"damaged {damaged_bytes:,} B")
                sys.stderr.flush()
    if not quiet:
        sys.stderr.write("\r" + " " * 78 + "\r")
    return damaged_blocks, damaged_bytes, runs, time.time() - t0


def compare_local(local, url, total, limit, write, journal_path, quiet=False):
    size = os.path.getsize(local)
    span = min(total, limit or total, size)
    j = load_journal(journal_path)
    damaged_blocks, damaged_bytes = 0, 0
    runs, t0 = [], time.time()
    pos = 0
    while pos < span:
        end = min(pos + BLOCK, span) - 1
        already_fixed = write and pos in j["fixed"]
        checked = pos in j["checked"]
        if already_fixed or (not write and checked):
            pos = end + 1
            continue
        with open(local, "rb") as fh:
            fh.seek(pos)
            mine = fh.read(end - pos + 1)
        if write and checked and pos not in j["damaged"]:
            # a previous pass already compared this block and it matched: nothing to fetch
            pos = end + 1
            continue
        theirs = http_range(url, pos, end)
        if len(theirs) != len(mine):
            theirs = theirs[:len(mine)]
        if mine != theirs:
            damaged_blocks += 1
            damaged_bytes += sum(1 for a, b in zip(mine, theirs) if a != b)
            runs.extend(runs_within(mine, theirs, pos))
            j["damaged"].add(pos)
            if write:
                with open(local, "r+b") as fh:
                    fh.seek(pos)
                    fh.write(theirs)
                    fh.flush()
                    os.fsync(fh.fileno())
                j["fixed"].add(pos)
        else:
            j["damaged"].discard(pos)
        if not write:
            j["checked"].add(pos)
        save_journal(journal_path, j)
        pos = end + 1
        if not quiet:
            pct = pos * 100 // max(span, 1)
            sys.stderr.write(f"\r  {pct:3d}%  {pos >> 20}/{span >> 20} MiB  "
                             f"damaged {damaged_bytes:,} B")
            sys.stderr.flush()
    if not quiet:
        sys.stderr.write("\r" + " " * 78 + "\r")
    return damaged_blocks, damaged_bytes, runs, time.time() - t0


def sample_check(local, url, total, n, quiet=False):
    """Cheap triage: compare n evenly spaced 1 MiB windows. Writes nothing."""
    size = os.path.getsize(local)
    span = min(total, size)
    win = 1 << 20
    if span <= win:
        offs = [0]
    else:
        offs = sorted({(span - win) * i // max(n - 1, 1) & ~0xFFFFF for i in range(n)})
    bad = 0
    total_diff = 0
    for off in offs:
        end = min(off + win, span) - 1
        with open(local, "rb") as fh:
            fh.seek(off)
            mine = fh.read(end - off + 1)
        theirs = http_range(url, off, end)
        if len(theirs) != len(mine):
            theirs = theirs[:len(mine)]
        diff = sum(1 for a, b in zip(mine, theirs) if a != b)
        total_diff += diff
        if diff:
            bad += 1
        if not quiet:
            state = f"{diff:,} B differ ({diff / len(mine) * 100:.2f}%)" if diff else "clean"
            print(f"    @{off:>12,}  {state}")
    print(f"  {bad} of {len(offs)} windows differ, {total_diff:,} bytes in the sample")
    if bad == 0:
        print("  every sampled window is byte-identical to the server's copy")
    elif bad == len(offs):
        print("  damage is spread across the whole file, not just the header - "
              "a full pass (repair or fetch) is needed")
    else:
        print("  damage is localised: run 'repair --header-only <bytes>' first and retest")
    return bad, len(offs)


def span_done(done, total):
    return sum(min(BLOCK, total - b) for b in done if 0 <= b < total)


def main(argv):
    ap = argparse.ArgumentParser(description="verify, repair or fetch one signed resource")
    ap.add_argument("mode", choices=["verify", "repair", "fetch"])
    ap.add_argument("path", help="local file (verify/repair) or destination (fetch)")
    ap.add_argument("url")
    ap.add_argument("--header-only", type=int, default=0, metavar="BYTES",
                    help="stop after this many bytes (the header/moov experiment)")
    ap.add_argument("--edges", type=int, default=0, metavar="BYTES",
                    help="compare only the first and last BYTES of the file (the app's writer "
                         "damages 3 MiB at each end; 3145728 is a good default)")
    ap.add_argument("--extend", action="store_true",
                    help="grow a short local file to the object's length and fetch the missing tail")
    ap.add_argument("-c", "--connections", type=int, default=4,
                    help="parallel range connections for fetch (default 4; the app uses 5)")
    ap.add_argument("-q", "--quiet", action="store_true")
    ap.add_argument("--sample", type=int, default=0, metavar="N",
                    help="triage only: compare N evenly spaced 1 MiB windows, write nothing")
    args = ap.parse_args(argv)

    total, h = ask_size(args.url)
    print(f"object: {total:,} bytes ({total / 2**20:.1f} MiB)   "
          f"type {h.get('content-type')}   {h.get('content-disposition', '')}")
    etag = h.get("etag", "").strip('"')
    md5_known = len(etag) == 32 and "-" not in etag
    if md5_known:
        print(f"md5 from ETag: {etag}  (whole-file checksum, so the result is verifiable)")

    if args.mode == "fetch":
        part = args.path + ".part"
        if not os.path.exists(part):
            with open(part, "wb") as fh:
                fh.truncate(total)
            print(f"created {part} ({total:,} bytes, sparse)")
        j = load_journal(part + ".journal")
        done = j["checked"]
        todo = [b for b in range(0, total, BLOCK) if b not in done]
        lock = threading.Lock()
        progress = {"bytes": span_done(done, total), "t0": time.time()}

        def grab(start):
            end = min(start + BLOCK, total) - 1
            data = http_range(args.url, start, end)
            with open(part, "r+b") as fh:
                fh.seek(start)
                fh.write(data)
            with lock:
                done.add(start)
                j["checked"] = done
                save_journal(part + ".journal", j)
                progress["bytes"] += len(data)
                if not args.quiet:
                    rate = progress["bytes"] / max(time.time() - progress["t0"], 1e-9)
                    sys.stderr.write(f"\r  {progress['bytes'] * 100 // total:3d}%  "
                                     f"{progress['bytes'] >> 20}/{total >> 20} MiB  "
                                     f"{rate / 2**20:.1f} MiB/s")
                    sys.stderr.flush()

        print(f"fetching {len(todo)} blocks of {BLOCK >> 20} MiB over "
              f"{min(args.connections, max(len(todo), 1))} connections")
        with concurrent.futures.ThreadPoolExecutor(max_workers=max(1, args.connections)) as pool:
            futures = [pool.submit(grab, b) for b in todo]
            for f in concurrent.futures.as_completed(futures):
                f.result()                     # surface the first real failure
        if not args.quiet:
            sys.stderr.write("\r" + " " * 78 + "\r")
        if md5_known:
            if not args.quiet:
                sys.stderr.write("  hashing ...\r")
            h5 = hashlib.md5()
            with open(part, "rb") as fh:
                for chunk in iter(lambda: fh.read(8 << 20), b""):
                    h5.update(chunk)
            if h5.hexdigest() != etag:
                print(f"  MD5 MISMATCH: got {h5.hexdigest()}, server says {etag}")
                print(f"  kept {part}; rerun to retry the failed blocks")
                return 1
            print(f"  MD5 ok: {etag}")
        os.replace(part, args.path)
        try:
            os.remove(part + ".journal")
        except FileNotFoundError:
            pass
        print(f"wrote {args.path}  ({describe(args.path, total)})")
        return 0

    # verify / repair
    if not os.path.exists(args.path):
        return f"no such file: {args.path}" and 2
    size = os.path.getsize(args.path)
    print(f"local:  {size:,} bytes ({size / 2**20:.1f} MiB)")
    if args.sample:
        print(f"sampling {args.sample} windows of 1 MiB across the file")
        sample_check(args.path, args.url, total, args.sample, quiet=args.quiet)
        return 0
    if size > total:
        print(f"  local file is LONGER than the object by {size - total:,} bytes")
    if size < total:
        print(f"  local file is SHORT of the object by {total - size:,} bytes"
              + ("" if args.extend else "  (rerun with --extend to grow it and fetch the rest)"))
    if args.mode == "repair" and args.extend and size < total and not args.header_only:
        print(f"  local file is SHORT by {total - size:,} bytes - extending it to the full "
              f"length and fetching the missing tail")
        with open(args.path, "ab") as fh:
            fh.truncate(total)
        size = total
    if args.edges:
        windows = edge_windows(size, total, args.edges)
        span = sum(b - a + 1 for a, b in windows)
        print(f"checking {len(windows)} windows totalling {span:,} bytes "
              f"({span / 2**20:.1f} MiB of traffic, not {total / 2**20:.0f} MiB)")
        for a, b in windows:
            print(f"    {a:,}-{b:,}")
        blocks, nbytes, ranges, secs = compare_windows(
            args.path, args.url, windows, write=(args.mode == "repair"),
            journal_path=args.path + ".journal", quiet=args.quiet)
    else:
        span = min(total, args.header_only or total, size)
        print(f"checking the first {span:,} bytes" + (" (header only)" if args.header_only else ""))
        blocks, nbytes, ranges, secs = compare_local(
            args.path, args.url, total, span, write=(args.mode == "repair"),
            journal_path=args.path + ".journal", quiet=args.quiet)
    share = nbytes / span * 100 if span else 0
    print(f"  {nbytes:,} bytes differ ({share:.2f}% of the span) in {blocks} blocks, {secs:.1f}s")
    if ranges:
        shown = ranges[:12]
        print("  damaged ranges:" + "".join(f"\n    {a:,}-{b:,}  ({b - a + 1:,} B)"
                                            for a, b in shown)
              + (f"\n    ... and {len(ranges) - len(shown)} more" if len(ranges) > len(shown) else ""))
    if args.mode == "repair":
        print(f"  repaired {nbytes:,} bytes in {args.path}")
        try:
            os.remove(args.path + ".journal")
        except FileNotFoundError:
            pass
        if md5_known and span == total:
            h5 = hashlib.md5()
            with open(args.path, "rb") as fh:
                for chunk in iter(lambda: fh.read(8 << 20), b""):
                    h5.update(chunk)
            ok = h5.hexdigest() == etag.lower()
            print(f"  md5 {h5.hexdigest()}  {'== the server copy' if ok else '!= ' + etag}"
                  + ("" if ok else "  (rerun to catch any block that failed)"))
        print(f"  structure: {describe(args.path, total)}")
        print(f"  tables:    {table_sanity(args.path, total)}")
    elif nbytes == 0:
        print("  file is byte-identical to the server's copy over this span - nothing to fix here")
    else:
        print("  rerun with 'repair' to overwrite exactly those bytes")
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
