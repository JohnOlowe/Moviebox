#!/usr/bin/env python3
"""
repair_app_movies.py -- fix every film the official app wrote, for ~6 MiB of data each.

The app damages only the first and last 3 MiB of a file (measured: THE_TRANSFORM.md), so
each film is repaired by fetching 6 MiB of the real object, not by downloading the film
again. Where the server publishes a whole-file MD5, the result is then hashed locally and
compared, so "fixed" means byte-identical, not "probably fine".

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
import hashlib
import importlib.util
import os
import sys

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


def main(argv):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[1])
    ap.add_argument("directory", nargs="+", default=["."])
    ap.add_argument("--verify", action="store_true", help="report only, write nothing")
    ap.add_argument("--extend", action="store_true", help="grow short files to full length")
    ap.add_argument("--series", action="store_true", help="also do Normal People S01E12")
    ap.add_argument("--auto", action="store_true",
                    help="widen the repair window until the server's md5 matches (md5 films)")
    ap.add_argument("--check", action="store_true",
                    help="no repair at all: hash the local file and compare with the server's "
                         "md5 (costs zero bytes when the server publishes one)")
    ap.add_argument("--sample", type=int, default=0, metavar="N",
                    help="after repair, check N 1 MiB windows between the repaired ends")
    ap.add_argument("--entry", action="append", default=[],
                    metavar="FILE|SIZE|MD5|URL", help="test one file instead of the table")
    args = ap.parse_args(argv)

    rw, tool_path = load_tool()
    print(f"tool: {tool_path}")
    table = [e.split("|") for e in args.entry] or [
        (n, s, m, u) for n, s, m, u in (FILMS + (SERIES if args.series else []))]

    results, missing = [], []
    for name, size, md5, url in table:
        size = int(size)
        md5 = (md5 or "").lower()
        md5 = md5 if md5 and md5 != "-" else None
        path = None
        for d in args.directory:
            path = find_file(d, name)
            if path:
                break
        print(f"\n=== {name} ===")
        if not path:
            print(f"  not found in {', '.join(os.path.abspath(d) for d in args.directory)} - skipping")
            missing.append(name)
            continue
        print(f"  {path}  ({os.path.getsize(path):,} bytes, server says {size:,}"
              + (f", md5 {md5}" if md5 else ", no md5 offered") + ")")
        if args.check:
            import urllib.request
            req = urllib.request.Request(url, headers={"Range": "bytes=0-0",
                                                       "User-Agent": "okhttp/4.9.3"})
            with urllib.request.urlopen(req, timeout=60) as r:
                h = {k.lower(): v for k, v in r.headers.items()}
            server_size = int(h.get("content-range", "0/0").rsplit("/", 1)[-1])
            etag = h.get("etag", "").strip('"')
            real = os.path.getsize(path)
            print(f"  size {real:,} vs server {server_size:,}"
                  + ("  ok" if real == server_size else "  SHORT/ODD"))
            if len(etag) == 32 and "-" not in etag:
                got = local_md5(path)
                print(f"  md5  {got}")
                print(f"  server {etag.lower()}")
                verdict = "clean" if got == etag.lower() else "needs repair"
                detail = "byte-identical to the object" if got == etag.lower() else \
                    "differs from the object (repair with --auto)"
            else:
                verdict, detail = ("clean" if real == server_size else "needs repair"), \
                    "server publishes no whole-file md5 - size only"
            print(f"  {verdict.upper()}: {detail}")
            results.append((name, verdict, detail))
            continue
        try:
            if args.auto and not args.verify:
                verdict, detail = auto_repair(rw, path, url, size, md5, args.extend)
                if args.sample and verdict == "fixed":
                    print(f"  sampling {args.sample} windows between the repaired ends")
                    bad, tot = sample_outside(rw, path, url, size, max(EDGES, 0), args.sample)
                    print(f"  {bad} of {tot} sampled windows outside the ends differ")
            else:
                print(f"  fetching {2 * EDGES / 2**20:.0f} MiB (the first and last 3 MiB)")
                verdict, detail = repair_one(rw, path, url, size, md5,
                                             write=not args.verify, extend=args.extend)
        except SystemExit as exc:
            verdict, detail = "error", str(exc)
        except Exception as exc:
            verdict, detail = "error", f"{type(exc).__name__}: {exc}"
        print(f"  {verdict.upper()}: {detail}")
        results.append((name, verdict, detail))

    print("\n== summary ==")
    for name, verdict, detail in results:
        print(f"  {verdict:<14} {name}")
    if missing:
        print(f"  not present    {', '.join(missing)}")
    bad = [r for r in results if r[1] in ("error", "mismatch", "short")]
    print(f"\n{len(results) - len(bad)} of {len(results)} films are playable as they stand."
          if not args.verify else "")
    return 0 if not bad else 1


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
