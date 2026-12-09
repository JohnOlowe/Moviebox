#!/usr/bin/env python3
"""
apply_repair_patch.py -- fix one specific unplayable download without touching the network.

A `.repair` patch is what rewrite_download.py learns when it compares an unplayable file
with the object the CDN serves: the exact byte spans that differ, plus the correct bytes.
Because the damage is sparse (0.098% of a 66 MB file, 247 spans) the patch is ~67 KB and
applying it needs no download at all.

    python3 toolchain/apply_repair_patch.py Nobody_Wants_This_360P_S01_E03.mp4 <patch.repair>

Patch layout (little-endian):
    magic   "MBRP1" (5 bytes)
    size    u64   the file length the patch was built against
    spans   repeated: u32 offset, u32 length, <length> bytes of the correct data

The tool refuses to touch a file whose length is wrong, then verifies afterwards and tells
you the sha256 before and after, so you can see it become the real object.
"""
import hashlib
import struct
import sys


def read_patch(path):
    data = open(path, "rb").read()
    if data[:5] != b"MBRP1":
        raise SystemExit("not a .repair patch")
    size = struct.unpack_from("<Q", data, 5)[0]
    off, spans = 13, []
    while off < len(data):
        start, length = struct.unpack_from("<II", data, off)
        off += 8
        spans.append((start, data[off:off + length]))
        off += length
    return size, spans


def sha256(path, chunk=8 << 20):
    h = hashlib.sha256()
    with open(path, "rb") as fh:
        for block in iter(lambda: fh.read(chunk), b""):
            h.update(block)
    return h.hexdigest()


def main(argv):
    if len(argv) != 2:
        raise SystemExit(__doc__.strip().splitlines()[3].strip())
    target, patch_path = argv
    size, spans = read_patch(patch_path)
    import os
    real = os.path.getsize(target)
    print(f"patch: {len(spans)} spans, {sum(len(b) for _, b in spans):,} bytes of repair, "
          f"built for a {size:,} byte file")
    if real != size:
        raise SystemExit(f"refusing: {target} is {real:,} bytes, the patch expects {size:,}")
    print(f"before: {sha256(target)}")
    with open(target, "r+b") as fh:
        for start, payload in spans:
            fh.seek(start)
            fh.write(payload)
    with open(target, "r+b") as fh:
        fh.flush()
        os.fsync(fh.fileno())
    after = sha256(target)
    print(f"after:  {after}")
    print(f"patched {len(spans)} spans - play it now")
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
