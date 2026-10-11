#!/usr/bin/env python3
"""dexscan.py -- minimal DEX reader: dex version, class count, package histogram."""
import struct
import sys
from collections import Counter


def uleb128(buf, off):
    result = 0
    shift = 0
    while True:
        b = buf[off]
        off += 1
        result |= (b & 0x7F) << shift
        if not (b & 0x80):
            return result, off
        shift += 7


class Dex:
    def __init__(self, path):
        self.buf = open(path, "rb").read()
        b = self.buf
        self.magic = b[:8]
        (self.file_size,) = struct.unpack_from("<I", b, 32)
        (self.endian_tag,) = struct.unpack_from("<I", b, 40)
        self.string_ids_size, self.string_ids_off = struct.unpack_from("<II", b, 56)
        self.type_ids_size, self.type_ids_off = struct.unpack_from("<II", b, 64)
        self.class_defs_size, self.class_defs_off = struct.unpack_from("<II", b, 96)
        self._strings = None

    def strings(self):
        if self._strings is None:
            b = self.buf
            out = []
            for i in range(self.string_ids_size):
                (off,) = struct.unpack_from("<I", b, self.string_ids_off + i * 4)
                _len, start = uleb128(b, off)
                raw = b[start:start + _len]
                out.append(raw.decode("utf-8", "replace"))
            self._strings = out
        return self._strings

    def type_name(self, idx):
        (desc_idx,) = struct.unpack_from("<I", self.buf, self.type_ids_off + idx * 4)
        return self.strings()[desc_idx]

    def classes(self):
        for i in range(self.class_defs_size):
            (class_idx,) = struct.unpack_from("<I", self.buf, self.class_defs_off + i * 32)
            yield self.type_name(class_idx)


def pkg_of(desc):
    name = desc[1:-1] if desc.startswith("L") and desc.endswith(";") else desc
    return name.rpartition("/")[0].replace("/", ".")


def main(paths):
    total = Counter()
    for p in paths:
        d = Dex(p)
        classes = list(d.classes())
        pkgs = Counter(pkg_of(c) for c in classes)
        total.update(pkgs)
        print(f"{p}: dex {d.magic.decode('utf-8','replace').strip()}, "
              f"{len(classes)} classes, {len(pkgs)} packages, {d.file_size/1e6:.1f} MB",
              file=sys.stderr)
    print(f"\n{'classes':>8}  package")
    for pkg, n in total.most_common(80):
        print(f"{n:>8}  {pkg}")


if __name__ == "__main__":
    main(sys.argv[1:])
