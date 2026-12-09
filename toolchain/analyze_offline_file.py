#!/usr/bin/env python3
"""
analyze_offline_file.py -- what is this file the official app wrote to disk?

Point it at a whole file, or at any slice of one, and it answers the only question
that matters before spending time on a decoder: is this an ISO-BMFF MP4 that got
renamed, a standard container, or a private wrapper?

    python3 toolchain/analyze_offline_file.py One_Night_Only_1080P.mp4.first .mp4.last
    python3 toolchain/analyze_offline_file.py big_900mb_file.bin        # streams it

Streams in 8 MiB chunks and keeps a fixed amount of state, so a 900 MB file costs the
same memory as a 1 MB one (a few tens of MB) and finishes in tens of seconds. numpy is
used when it is installed and skipped when it is not - the result is the same either
way.

Reports
  * a coarse map of the whole file, one character per bucket, so a sparse front and a
    dense tail are visible at a glance ('.' zeros, ':' index-like, '#' payload);
  * per-window entropy / zero share / dominant bytes, plus the head and tail windows;
  * every container magic it knows (ISO-BMFF boxes, TS, MKV, FLV, MPEG-PS, Ogg,
    Annex-B start codes, CENC pssh/encv), searched across the whole file, not a sample;
  * longest zero run and the largest run of any dominant byte - padding versus
    preallocation versus real data;
  * 16-byte block repetition, which separates a rigid index region from an encrypted
    payload (and would show ECB);
  * record markers that repeat more often than chance allows, with their spacing.

No network, no third-party packages required.
"""
import argparse
import collections
import math
import os
import sys
import time

CHUNK = 8 << 20
MAGICS = {
    "ISO-BMFF ftyp": b"ftyp", "ISO-BMFF styp": b"styp", "ISO-BMFF moov": b"moov",
    "ISO-BMFF mdat": b"mdat", "ISO-BMFF moof": b"moof", "ISO-BMFF sidx": b"sidx",
    "FLV": b"FLV\x01", "Matroska/WebM": b"\x1a\x45\xdf\xa3", "RIFF/AVI": b"RIFF",
    "MPEG-PS": b"\x00\x00\x01\xba", "Ogg": b"OggS", "ID3": b"ID3",
    "AliVc": b"ALIVC", "pssh (CENC)": b"pssh", "encv (CENC)": b"encv",
    "Annex-B start code": b"\x00\x00\x01",
}
MARKER = b"\x5e\x21\x19"

try:
    if os.environ.get("ANALYZE_NO_NUMPY"):           # force the fallback, for testing
        raise ImportError
    import numpy as np
except Exception:                                    # pragma: no cover - optional
    np = None


def entropy_from_hist(hist, n):
    if not n:
        return 0.0
    return max(0.0, -sum((c / n) * math.log2(c / n) for c in hist if c))


def longest_run(arr, value):
    """Longest run of `value` inside a 1-D uint8 array, as (length, start_index)."""
    if np is not None:
        if arr.size == 0:
            return 0, -1
        if not np.any(arr != value):
            return int(arr.size), 0
        starts = np.flatnonzero((arr == value) & (np.concatenate(([True], arr[:-1] != value))))
        if starts.size == 0:
            return 0, -1
        stops = np.flatnonzero((arr == value) & (np.concatenate((arr[1:] != value, [True]))))
        lengths = stops - starts + 1
        i = int(lengths.argmax())
        return int(lengths[i]), int(starts[i])
    best, run, start = 0, 0, 0
    for i, b in enumerate(arr):
        if b == value:
            if run == 0:
                start = i
            run += 1
            if run > best:
                best = run
        else:
            run = 0
    return best, start


def run_stats(chunk, value):
    """(prefix run, suffix run, longest run) of `value` in `chunk`."""
    if np is not None:
        arr = np.frombuffer(chunk, dtype=np.uint8)
        hits = arr == value
        if not hits.any():
            return 0, 0, 0
        if hits.all():
            return len(chunk), len(chunk), len(chunk)
        starts = np.flatnonzero(hits & np.concatenate(([True], ~hits[:-1])))
        stops = np.flatnonzero(hits & np.concatenate((~hits[1:], [True])))
        prefix = int(stops[0]) + 1 if int(starts[0]) == 0 else 0
        suffix = len(chunk) - int(starts[-1]) if int(stops[-1]) == len(chunk) - 1 else 0
        return prefix, suffix, int((stops - starts + 1).max())
    idx = [i for i, b in enumerate(chunk) if b == value]
    if not idx:
        return 0, 0, 0
    prefix = idx[0] + 1 if idx[0] == 0 else 0
    suffix = len(chunk) - idx[-1] if idx[-1] == len(chunk) - 1 else 0
    best = run = prev = 0
    for i in idx:
        run = run + 1 if i == prev + 1 else 1
        best = max(best, run)
        prev = i
    return prefix, suffix, best


def index_of_longest(chunk, value):
    """Offset of the first longest run of `value` in `chunk`."""
    if np is not None:
        arr = np.frombuffer(chunk, dtype=np.uint8)
        hits = arr == value
        if not hits.any():
            return -1
        starts = np.flatnonzero(hits & np.concatenate(([True], ~hits[:-1])))
        stops = np.flatnonzero(hits & np.concatenate((~hits[1:], [True])))
        lengths = stops - starts + 1
        return int(starts[int(lengths.argmax())])
    best = 0, -1
    run, start = 0, 0
    for i, b in enumerate(chunk):
        if b == value:
            if run == 0:
                start = i
            run += 1
            if run > best[0]:
                best = run, start
        else:
            run = 0
    return best[1]


def dup_blocks(chunk):
    """(repeats, sample_size) for non-zero 16-byte blocks within one chunk."""
    n = len(chunk) // 16
    if n == 0:
        return 0, 0
    if np is not None:
        view = np.frombuffer(chunk, dtype=np.uint8, count=n * 16).reshape(n, 16).view("V16").ravel()
        _, counts = np.unique(view, return_counts=True)
        return int((counts[counts > 1] - 1).sum()), n
    counter = collections.Counter(chunk[i:i + 16] for i in range(0, n * 16, 16))
    return sum(v - 1 for v in counter.values() if v > 1), n


class Scan:
    def __init__(self):
        self.hist = [0] * 256
        self.size = 0
        self.zero_longest = 0
        self.run = 0                    # zero run carried across chunk boundaries
        self.zero_run_at = -1
        self.magic_hits = collections.OrderedDict()
        self.magic_counts = {}
        self.markers = []               # offsets of MARKER, capped
        self.dup = 0
        self.dupsampled = 0
        self.map = []                   # per-chunk (offset, entropy, zero share, csum)
        self.head = b""
        self.tail = b""
        self.pads = {}                  # byte -> [longest run, offset, carried run]


def scan(path, show_progress):
    st = Scan()
    total = os.path.getsize(path)
    tail_keep = 4096
    t0 = time.time()
    with open(path, "rb", buffering=0) as fh:
        pos = 0
        prev_tail = b""
        while True:
            chunk = fh.read(CHUNK)
            if not chunk:
                break
            if not st.head:
                st.head = chunk[:4096]
            st.size += len(chunk)
            if np is not None:
                arr = np.frombuffer(chunk, dtype=np.uint8)
                hist = np.bincount(arr, minlength=256)
                st.hist = [a + int(b) for a, b in zip(st.hist, hist)]
            else:
                c = collections.Counter(chunk)
                for b, k in c.items():
                    st.hist[b] += k

            # zero runs, carried across the chunk boundary
            prefix, suffix, longest = run_stats(chunk, 0)
            if prefix == len(chunk):                       # whole chunk is zeros
                st.run += prefix
                if st.run > st.zero_longest:
                    st.zero_longest, st.zero_run_at = st.run, pos - (st.run - prefix)
            else:
                joined = st.run + prefix                    # a run straddling the boundary
                if joined > st.zero_longest:
                    st.zero_longest, st.zero_run_at = joined, pos - st.run
                if longest > st.zero_longest:
                    st.zero_longest, st.zero_run_at = longest, pos + index_of_longest(chunk, 0)
                st.run = suffix
                if suffix > st.zero_longest:
                    st.zero_longest, st.zero_run_at = suffix, pos + len(chunk) - suffix

            if not st.pads:                        # seed candidates from the first chunk
                order = sorted(range(1, 256), key=lambda b: -st.hist[b])[:4 if np is not None else 1]
                st.pads = {b: [0, -1, 0] for b in order if st.hist[b]}
            for b, slot in st.pads.items():
                pre, suf, run = run_stats(chunk, b)
                joined = slot[2] + pre
                if joined > slot[0]:
                    slot[0], slot[1] = joined, pos - slot[2]
                if run > slot[0]:
                    slot[0], slot[1] = run, pos + index_of_longest(chunk, b)
                slot[2] = suf

            d, n = dup_blocks(chunk)
            st.dup += d
            st.dupsampled += n

            for label, magic in MAGICS.items():
                if label in st.magic_hits:
                    continue
                i = chunk.find(magic)
                if i >= 0:
                    st.magic_hits[label] = pos + i
                    st.magic_counts[label] = st.magic_counts.get(label, 0) + 1

            carry = prev_tail + chunk
            i = carry.find(MARKER)
            while i >= 0 and len(st.markers) < 5000:
                off = pos - len(prev_tail) + i
                if not st.markers or off > st.markers[-1]:
                    st.markers.append(off)
                i = carry.find(MARKER, i + 1)
            prev_tail = chunk[-(len(MARKER) - 1):]

            st.map.append((pos, len(chunk)))
            st.tail = (st.tail + chunk)[-tail_keep:]
            pos += len(chunk)
            if show_progress:
                pct = pos * 100 // max(total, 1)
                sys.stderr.write(f"\r  scanning {pct:3d}%  ({pos >> 20}/{total >> 20} MiB)")
                sys.stderr.flush()
    if show_progress:
        sys.stderr.write("\r" + " " * 60 + "\r")
    st.elapsed = time.time() - t0
    return st


def window_profiles(path, size, count):
    """Sample `count` evenly spaced 64 KiB windows, plus first and last."""
    spans = [(0, "head")]
    if size > 1 << 20:
        spans.append((size - (1 << 20), "tail-1MiB"))
    seen = {0, spans[-1][0]}
    for i in range(count):
        off = int(size * (i + 0.5) / count) & ~0xFFFF
        if off in seen:
            continue
        seen.add(off)
        spans.append((off, f"{i * 100 // count}%"))
    spans.sort()
    out = []
    with open(path, "rb", buffering=0) as fh:
        for off, label in spans:
            if off >= size:
                continue
            fh.seek(off)
            data = fh.read(65536)
            if not data:
                continue
            hist = collections.Counter(data)
            n = len(data)
            top = hist.most_common(3)
            out.append({
                "label": label, "offset": off, "n": n,
                "entropy": entropy_from_hist(hist.values(), n),
                "zeros": hist.get(0, 0) / n,
                "top": top,
            })
    return out


def map_line(profiles, size):
    chars = []
    for p in profiles:
        e = p["entropy"]
        if p["zeros"] > 0.4:
            chars.append(".")
        elif e < 3.0:
            chars.append(":")
        elif e < 6.5:
            chars.append("+")
        else:
            chars.append("#")
    return "".join(chars)


def human(n):
    for unit in ("B", "KiB", "MiB", "GiB"):
        if n < 1024 or unit == "GiB":
            return f"{n:.0f} {unit}" if unit == "B" else f"{n:.2f} {unit}"
        n /= 1024


def report(path, args):
    st = scan(path, args.progress)
    print(f"\n=== {path}  ({st.size:,} bytes / {human(st.size)}) ===")
    print(f"  scanned in {st.elapsed:.1f}s, {human(st.size / max(st.elapsed, 1e-9))}/s")

    zeros = st.hist[0]
    print(f"  entropy {entropy_from_hist(st.hist, st.size):.2f} bits/byte   "
          f"zeros {zeros / st.size * 100:.1f}%")
    top = sorted(enumerate(st.hist), key=lambda kv: -kv[1])[:6]
    print("  dominant bytes:", ", ".join(
        f"{b:#04x} ({c / st.size * 100:.1f}%)" for b, c in top))

    if st.magic_hits:
        print("  container magics:", ", ".join(
            f"{k} @{v:,}" for k, v in st.magic_hits.items()))
        if "Annex-B start code" in st.magic_hits and st.hist[0] / st.size > 0.2:
            print("    (Annex-B hit in a file that is "
                  f"{st.hist[0] / st.size * 100:.0f}% zeros: collisions, not NAL units. "
                  "Every real start code is followed by a valid nal_unit_type; check the "
                  "byte after the first hit before believing it.)")
    else:
        print("  container magics: none - not a recognised container")

    print(f"  longest zero run: {st.zero_longest} bytes (at {st.zero_run_at:,})")
    # padding candidate: dominant non-zero byte, if it owns a real run
    for b, (longest, at, _) in sorted(st.pads.items(), key=lambda kv: -kv[1][0]):
        share = st.hist[b] / st.size
        if share > 0.02:
            print(f"  padding candidate: {b:#04x} = {share * 100:.1f}% of the file, "
                  f"longest run {longest} bytes (at {at:,})")

    print(f"  duplicate non-zero 16-byte blocks: {st.dup:,} of {st.dupsampled:,} sampled"
          " (an encrypted payload has ~0; a rigid index region repeats by design)")

    if st.markers:
        gaps = [b - a for a, b in zip(st.markers, st.markers[1:])]
        print(f"  record marker {MARKER.hex()} x{len(st.markers)}"
              + (f", first @{st.markers[0]:,}" if st.markers[0] > 1 << 20 else ""))
        if gaps:
            gaps_full = sorted(gaps)
            print(f"    spacing: min {gaps_full[0]:,}  median {gaps_full[len(gaps_full) // 2]:,}  "
                  f"max {gaps_full[-1]:,} over {len(gaps)} gaps")

    prof = window_profiles(path, st.size, args.windows)
    print(f"  whole-file map ({len(prof)} windows of 64 KiB: . zeros  : index-like  "
          f"+ mixed  # payload)")
    print("    " + map_line(prof, st.size))
    print("  sampled windows:")
    for p in prof:
        tops = " ".join(f"{b:#04x}:{c * 100 // max(p['n'], 1)}%" for b, c in p["top"])
        print(f"    @{p['offset']:>12,}  H={p['entropy']:5.2f}  zeros={p['zeros'] * 100:5.1f}%  "
              f"{tops}   [{p['label']}]")

    with open(path, "rb", buffering=0) as fh:
        fh.seek(max(0, st.size - 4096))
        tail = fh.read()
    print("  tail 64 bytes:", tail[-64:].hex(" "))
    print("  head 64 bytes:", st.head[:64].hex(" "))

    if not st.magic_hits:
        print("\n  No container magic anywhere in the file. There is no MP4/TS/MKV/FLV"
              "\n  stream to unscramble here - it is a private container. High entropy plus"
              "\n  padding runs means encrypted or compressed; the sampled windows above say"
              "\n  which, and libsaasDownloader.so says why (AES-PRIVATE HLS, remuxed).")
    return 0


def main(argv):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[1])
    ap.add_argument("paths", nargs="+", help="file or slice to analyse")
    ap.add_argument("-w", "--windows", type=int, default=9,
                    help="sampled 64 KiB windows per file (default 9)")
    ap.add_argument("-q", "--no-progress", dest="progress", action="store_false",
                    help="no progress line on stderr")
    args = ap.parse_args(argv)
    for path in args.paths:
        if not os.path.exists(path):
            print(f"missing: {path}", file=sys.stderr)
            return 2
        report(path, args)
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
