#!/usr/bin/env python3
"""patch_framework.py -- strip RES_TABLE_STAGED_ALIAS_TYPE (0x0206) from API 34 android.jar.

Apktool 2.4.1's ARSCDecoder only recognizes ResTable_package inner chunk types
0x0201 (STRING_POOL), 0x0202 (TYPE_SPEC), 0x0203 (LIBRARY), 0x0204 (OVERLAYABLE),
and 0x0205 (OVERLAYABLE_POLICY). Android 12L+ (API 32-34) android.jar includes
chunk 0x0206 (RES_TABLE_STAGED_ALIAS_TYPE) and a second empty staged package,
which causes `apktool if` to fail with:
    brut.androlib.AndrolibException: Invalid chunk type: expected=0x00000200, got=0x00000206

This script strips chunk 0x0206 from package #0 and sets packageCount=1 so
Apktool can install and link against the API 34 framework cleanly.
"""

import struct
import sys
import zipfile


def patch_arsc(data: bytes) -> bytes:
    _, hdr_size, _ = struct.unpack_from("<HHI", data, 0)
    pos = hdr_size
    out_chunks = []

    while pos < len(data):
        ctype, chdr, csize = struct.unpack_from("<HHI", data, pos)
        chunk = data[pos : pos + csize]
        if ctype == 0x0001:  # RES_STRING_POOL_TYPE
            out_chunks.append(chunk)
        elif ctype == 0x0200:  # RES_TABLE_PACKAGE_TYPE (keep primary framework pkg)
            ipos = chdr
            kept = bytearray(chunk[:chdr])
            while ipos < len(chunk):
                ictype, _, icsize = struct.unpack_from("<HHI", chunk, ipos)
                if ictype != 0x0206:  # drop RES_TABLE_STAGED_ALIAS_TYPE
                    kept.extend(chunk[ipos : ipos + icsize])
                ipos += icsize
            struct.pack_into("<I", kept, 4, len(kept))
            out_chunks.append(bytes(kept))
            break
        pos += csize

    body = b"".join(out_chunks)
    new_hdr = bytearray(data[:hdr_size])
    struct.pack_into("<I", new_hdr, 4, hdr_size + len(body))
    struct.pack_into("<I", new_hdr, 8, 1)  # packageCount = 1
    return bytes(new_hdr) + body


def main() -> int:
    if len(sys.argv) != 3:
        print(f"Usage: {sys.argv[0]} <input-android.jar> <output-android-clean.jar>", file=sys.stderr)
        return 2
    in_jar, out_jar = sys.argv[1], sys.argv[2]
    with zipfile.ZipFile(in_jar, "r") as zin:
        arsc = zin.read("resources.arsc")
        manifest = zin.read("AndroidManifest.xml")
    patched = patch_arsc(arsc)
    with zipfile.ZipFile(out_jar, "w", zipfile.ZIP_STORED) as zout:
        zout.writestr("resources.arsc", patched)
        zout.writestr("AndroidManifest.xml", manifest)
    return 0


if __name__ == "__main__":
    sys.exit(main())
