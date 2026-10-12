#!/usr/bin/env python3
"""apkpack.py -- rewrite an APK's zip container cleanly, then it can be signed.

    python3 tools/apkpack.py IN_APK OUT_APK [--align N] [--page-align-so]

Apktool 3 builds its APK with streaming zip entries (general-purpose flag bit 3,
sizes left at zero in the local header). That is legal ZIP, but older versions of
apksigner refuse it - "Malformed ZIP entry" - so the build can never be signed as
produced. This rewrites the container with the sizes filled in and the data
descriptors gone.

It also does the alignment that `zipalign` would: every stored (uncompressed) entry
starts on a 4-byte boundary, and with --page-align-so every stored native library
starts on a 4 KiB boundary as well. Alignment is padding in the local header's
extra field, exactly as Android's own zipalign does it, so it costs a few bytes and
changes no content.

Compression decisions are preserved per entry: whatever Apktool chose to store
stays stored (including resources.arsc and the dexopt baseline profiles, which must
not be compressed), everything else stays deflated.

Exit codes: 0 ok, 1 input problem, 2 usage.
"""
import argparse
import struct
import sys
import zipfile
import zlib

ALIGN_EXTRA_ID = 0xD935      # what Android's zipalign puts its padding under
LOCAL_SIG, CENTRAL_SIG, EOCD_SIG = 0x04034B50, 0x02014B50, 0x06054B50
VERSION_MADE_BY, VERSION_NEEDED = 20, 20


def alignment_extra(header_offset: int, name_len: int, align: int) -> bytes:
    """Padding so the file data starts on an `align` boundary."""
    if align <= 1:
        return b""
    pad = (-(header_offset + 30 + name_len)) % align
    if pad == 0:
        return b""
    if pad < 4:                  # an extra field is at least 4 bytes
        pad += align
    payload = pad - 4
    return struct.pack("<HH", ALIGN_EXTRA_ID, payload) + b"\x00" * payload


def repack(in_apk: str, out_apk: str, align: int, page_align_so: bool) -> None:
    src = zipfile.ZipFile(in_apk)
    offset = 0
    central = []
    stored = deflated = aligned = 0

    with open(out_apk, "wb") as out:
        for info in src.infolist():
            if info.is_dir():
                continue
            name = info.filename.encode("utf-8")
            data = src.read(info.filename)

            store = info.compress_type == zipfile.ZIP_STORED
            is_page_so = (page_align_so and store
                          and info.filename.startswith("lib/")
                          and info.filename.endswith(".so"))
            extra = b""
            if store:
                extra = alignment_extra(offset, len(name), 4096 if is_page_so else align)
            if extra:
                aligned += 1

            if store:
                method, payload, csize, usize = 0, data, len(data), len(data)
                stored += 1
            else:
                co = zlib.compressobj(9, zlib.DEFLATED, -15)
                payload = co.compress(data) + co.flush()
                method, csize, usize = 8, len(payload), len(data)
                deflated += 1

            crc = zlib.crc32(data) & 0xFFFFFFFF
            year, month, day, hour, minute, second = info.date_time
            dos_time = (hour << 11) | (minute << 5) | (second // 2)
            dos_date = ((year - 1980) << 9) | (month << 5) | day
            # bit 11: UTF-8 names; bit 2: deflate's "maximum compression" hint
            flags = 0x0800 | (0x0002 if method == 8 else 0)

            local_header = struct.pack(
                "<IHHHHHIIIHH", LOCAL_SIG, VERSION_NEEDED, flags, method,
                dos_time, dos_date, crc, csize, usize, len(name), len(extra))
            out.write(local_header)
            out.write(name)
            out.write(extra)
            out.write(payload)

            central.append((name, flags, method, dos_time, dos_date,
                            crc, csize, usize, offset))
            offset += len(local_header) + len(name) + len(extra) + csize

        cd_start = offset
        for name, flags, method, dos_time, dos_date, crc, csize, usize, local_at in central:
            record = struct.pack(
                "<IHHHHHHIIIHHHHHII", CENTRAL_SIG, VERSION_MADE_BY, VERSION_NEEDED,
                flags, method, dos_time, dos_date, crc, csize, usize,
                len(name), 0, 0, 0, 0, 0, local_at)
            out.write(record)
            out.write(name)
            offset += len(record) + len(name)
        cd_size = offset - cd_start

        count = len(central)
        out.write(struct.pack("<IHHHHIIH", EOCD_SIG, 0, 0, count, count,
                              cd_size, cd_start, 0))

    print(f"   {stored} stored, {deflated} deflated, {aligned} aligned "
          f"-> {out_apk} ({cd_start + cd_size} bytes)")


def main() -> int:
    p = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    p.add_argument("in_apk")
    p.add_argument("out_apk")
    p.add_argument("--align", type=int, default=4)
    p.add_argument("--page-align-so", action="store_true")
    args = p.parse_args()
    try:
        repack(args.in_apk, args.out_apk, args.align, args.page_align_so)
    except (OSError, zipfile.BadZipFile) as e:
        print(f"apkpack: {e}", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
