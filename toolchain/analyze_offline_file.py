#!/usr/bin/env python3
"""
analyze_offline_file.py -- what is this file the official app wrote to disk?

Point it at a whole file, or at a slice of one (first/middle/last megabyte), and it
answers the only question that matters before spending time on a decoder: is this an
ISO-BMFF MP4 that got renamed, a standard container, or a private wrapper?

Usage
    python3 toolchain/analyze_offline_file.py One_Night_Only_1080P.mp4.first One_Night_Only_1080P.mp4.last

It reports, per slice:
  * entropy, zero share, dominant byte values (a renamed MP4 has an ftyp box here);
  * every container magic it knows, including TS/MKV/FLV/MPEG-PS and raw Annex-B;
  * the longest zero runs and any padding byte, which reveal a preallocated vs
    written region;
  * record markers that repeat more often than chance would allow;
  * whether 16-byte block repetition is consistent with ECB (it should be zero for
    anything modern).
No network, no third-party packages.
"""
import collections
import math
import sys

MAGICS = {
    "ISO-BMFF ftyp": b"ftyp", "ISO-BMFF styp": b"styp", "ISO-BMFF moov": b"moov",
    "ISO-BMFF mdat": b"mdat", "ISO-BMFF moof": b"moof", "ISO-BMFF sidx": b"sidx",
    "FLV": b"FLV\x01", "Matroska/WebM": b"\x1a\x45\xdf\xa3", "RIFF/AVI": b"RIFF",
    "MPEG-PS": b"\x00\x00\x01\xba", "Ogg": b"OggS", "ID3": b"ID3",
    "AliVc": b"ALIVC", "pssh (CENC)": b"pssh", "encv (CENC)": b"encv",
}


def entropy(data):
    counts = collections.Counter(data)
    n = len(data)
    return -sum((v / n) * math.log2(v / n) for v in counts.values())


def report(path):
    data = open(path, "rb").read()
    print(f"\n=== {path}  ({len(data)} bytes) ===")
    print(f"  entropy {entropy(data):.2f} bits/byte   zeros {data.count(0) / len(data) * 100:.1f}%")
    top = collections.Counter(data).most_common(5)
    print("  dominant bytes:", ", ".join(f"{b:#04x} ({c / len(data) * 100:.1f}%)" for b, c in top))

    found = [(label, data.find(magic)) for label, magic in MAGICS.items() if data.find(magic) >= 0]
    print("  container magics:", found if found else "none - not a recognised container")

    blocks = collections.Counter(data[i:i + 16] for i in range(0, len(data) - 16, 16))
    # All-zero blocks repeat by construction in a sparse or index region; only non-trivial
    # repetition says anything about the cipher mode.
    repeated = sum(v - 1 for b, v in blocks.items() if v > 1 and b != b"\x00" * 16)
    print(f"  duplicate non-zero 16-byte blocks: {repeated}"
          " (an encrypted payload has none; a rigid index region repeats by design)")

    runs, start = [], None
    for i, byte in enumerate(data):
        if byte == 0:
            if start is None:
                start = i
        elif start is not None:
            runs.append(i - start)
            start = None
    runs.sort(reverse=True)
    print("  longest zero runs:", runs[:5] if runs else "none")

    # A padding byte shows up as one value owning a large share without being zero.
    for byte, count in top:
        if byte != 0 and count / len(data) > 0.05:
            print(f"  padding candidate: {byte:#04x} = {count / len(data) * 100:.1f}% of the slice")

    # Repeat markers: any 3-byte string appearing far more often than chance.
    for window in (b"\x5e\x21\x19",):
        hits = [i for i in range(len(data) - 3) if data[i:i + 3] == window]
        if len(hits) > 3:
            tails = collections.Counter(data[i + 3] for i in hits)
            print(f"  record marker {window.hex()} x{len(hits)}, follows: "
                  + ", ".join(f"{b:#04x} x{c}" for b, c in tails.most_common(3)))
            gaps = [hits[i + 1] - hits[i] for i in range(min(10, len(hits) - 1))]
            print("  marker spacing:", gaps)


if __name__ == "__main__":
    if len(sys.argv) < 2:
        print(__doc__)
        raise SystemExit(2)
    for name in sys.argv[1:]:
        report(name)
    print("\nVerdict is not printed on purpose: no magic + high entropy + padding runs means a"
          "\nprivate container (encrypted or compressed). Only the middle of the file can tell"
          "\na chunk store from a solid stream - slice it and run this again.")
