#!/usr/bin/env python3
"""
probe_cdn_url.py -- what exactly does a signed resource URL serve?

The app's own download log hands us URLs of the shape

    https://bcdn.hakunaymatata.com/resource/h265/<md5>.mp4?sign=<hex>&t=<int>

This tool answers three questions about one of them without downloading the file:
the exact byte count, whether the object is a well-formed ISO-BMFF MP4 (ftyp and a
top-level box chain, moov tables included), and what the server thinks it is.

    python3 toolchain/probe_cdn_url.py 'https://bcdn…/x.mp4?sign=…&t=…'
    python3 toolchain/probe_cdn_url.py --file urls.txt          # one URL per line

Reads only: 0-0 (size), the first 64 KiB plus the moov payload (capped), and the last
64 KiB. A 1 GB title costs a few megabytes of traffic.

No dependencies beyond the standard library.
"""
import argparse
import sys
import urllib.request

UA = "okhttp/4.9.3"
PARENTS = {b"moov", b"trak", b"mdia", b"minf", b"stbl", b"edts", b"dinf", b"udta",
           b"mvex", b"moof", b"traf"}


def fetch(url, rng, limit=None):
    req = urllib.request.Request(url, headers={"Range": f"bytes={rng}", "User-Agent": UA})
    with urllib.request.urlopen(req, timeout=60) as r:
        data = r.read()
        return data, dict(r.headers)


def total_size(url):
    _, h = fetch(url, "0-0")
    cr = h.get("Content-Range") or h.get("content-range") or ""
    if "/" in cr:
        return int(cr.rsplit("/", 1)[1]), h
    cl = h.get("Content-Length") or h.get("content-length")
    return (int(cl) if cl else 0), h


def walk(buf, base, depth, out, budget):
    off = 0
    while off + 8 <= len(buf) and len(out) < budget:
        size = int.from_bytes(buf[off:off + 4], "big")
        typ = buf[off + 4:off + 8]
        if size == 1:
            size = int.from_bytes(buf[off + 8:off + 16], "big")
        elif size == 0:
            out.append((base + off, "to-end", typ, depth))
            return
        if size < 8:
            out.append((base + off, f"BAD({size})", typ, depth))
            return
        out.append((base + off, size, typ, depth))
        if typ in PARENTS and depth < 4 and off + size <= len(buf):
            walk(buf[off + 8:off + size], base + off + 8, depth + 1, out, budget)
        off += size


def probe(url, verbose=True):
    size, head = total_size(url)
    print(f"\n=== {url.split('?')[0].rsplit('/', 1)[-1]} ===")
    print(f"  exact size: {size:,} bytes ({size / 2**20:.1f} MiB)")
    for key in ("Content-Type", "Content-Disposition", "ETag", "Last-Modified",
                "X-Oss-Cdn-Auth", "Accept-Ranges"):
        v = head.get(key) or head.get(key.lower())
        if v:
            print(f"  {key.lower():<20} {v}")

    first, _ = fetch(url, "0-65535")
    ok_ftyp = first[4:8] == b"ftyp"
    print(f"  ftyp at 0:        {ok_ftyp}"
          + (f"  brand={first[8:12].decode('latin1', 'replace')}" if ok_ftyp else ""))
    if not ok_ftyp:
        print("  not a plain MP4 - stop here")
        return {"url": url, "size": size, "mp4": False}

    top = []
    walk(first, 0, 0, top, 8)
    moov = next(((o, s) for o, s, t, d in top if t == b"moov"), None)
    if moov:
        off, msize = moov
        cap = min(msize, 8 << 20)
        data, _ = fetch(url, f"{off}-{off + cap - 1}")
        boxes = []
        walk(data, off, 0, boxes, 40)
        print(f"  top-level:        " + "  ".join(
            f"{t.decode('latin1', 'replace')}@{o:,}({s if isinstance(s, str) else format(s, ',')})"
            for o, s, t, d in top))
        for want in (b"stbl", b"stco", b"stsz", b"stts", b"stss", b"avc1", b"hvc1", b"hev1"):
            print(f"  moov has {want.decode():<5}      {want in data}")
        print(f"  moov boxes walked: {len(boxes)}"
              + ("  (moov bigger than the 8 MiB read cap)" if msize > cap else ""))
        after = off + msize
        nxt, _ = fetch(url, f"{after}-{after + 15}")
        if len(nxt) >= 8:
            box_size = int.from_bytes(nxt[:4], "big")
            print(f"  after moov:         {nxt[4:8].decode('latin1', 'replace')}"
                  f" @{after:,} size={box_size:,}"
                  f"  -> ends at {after + box_size:,} (file is {size:,})")
    tail, _ = fetch(url, f"{max(0, size - 65536)}-{size - 1}")
    print(f"  tail 64 KiB:       {len(tail):,} bytes, last 16 = {tail[-16:].hex(' ')}")
    return {"url": url, "size": size, "mp4": ok_ftyp}


def main(argv):
    ap = argparse.ArgumentParser(description="probe a signed resource URL")
    ap.add_argument("url", nargs="?")
    ap.add_argument("--file", help="text file with one URL per line")
    args = ap.parse_args(argv)
    urls = []
    if args.file:
        urls += [l.strip() for l in open(args.file) if l.strip() and not l.startswith("#")]
    if args.url:
        urls.append(args.url)
    if not urls:
        ap.error("give a URL or --file")
    for u in urls:
        try:
            probe(u)
        except Exception as exc:
            print(f"\n=== {u.split('?')[0]} ===\n  failed: {exc}")
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
