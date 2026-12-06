#!/usr/bin/env python3
"""
check_catalog.py -- a live drift check that needs no credentials.

Asks the real API for a handful of known titles and fails if the catalog starts
serving one file for every coordinate, which is what the placeholder notice looks
like. Run it whenever downloads break; it distinguishes "our code regressed" from
"the server is serving the notice" in a few seconds.

  python3 toolchain/live/check_catalog.py
  python3 toolchain/live/check_catalog.py --json

Exit codes: 0 healthy, 1 notice detected, 2 could not reach the API.
"""
import json
import sys

from live_client import resource, season_info

# Titles that were verified healthy at some point, across both subject types.
SUBJECTS = [
    ("5209002732488643616", "Big Little Lies S1-S2", 2),
    ("2845168888013275776", "Percy Jackson S1-S3", 2),
    ("3410163139030274272", "The Internship", 1),
    ("4785208963543501304", "Cheaper by the Dozen", 1),
]


def judge(items):
    """Mirror of NoticeSignature.inspect in Java: one link + one size over >=3 items."""
    if len(items) < 3:
        return None
    links = {i.get("resourceLink") for i in items}
    sizes = {i.get("size") for i in items}
    if len(links) != 1:
        return False
    try:
        known = all(int(s) > 0 for s in sizes)
    except (TypeError, ValueError):
        return None
    return known and len(sizes) == 1


def main(argv):
    as_json = "--json" in argv
    rows, bad, unreachable = [], 0, 0
    for sid, label, stype in SUBJECTS:
        se, ep = (1, 1) if stype == 2 else (0, 0)
        host, code, body = resource(sid, se, ep)
        if code != 200:
            unreachable += 1
            rows.append({"subject": sid, "title": label, "error": code,
                         "detail": body[:120]})
            continue
        try:
            items = json.loads(body)["data"]["list"]
        except Exception:
            unreachable += 1
            rows.append({"subject": sid, "title": label, "error": "parse"})
            continue
        notice = judge(items)
        sizes = sorted({str(i.get("size")) for i in items})
        row = {"subject": sid, "title": label, "items": len(items),
               "distinctLinks": len({i.get("resourceLink") for i in items}),
               "sizes": sizes[:4], "notice": notice}
        if notice:
            bad += 1
        rows.append(row)

    if as_json:
        print(json.dumps(rows, indent=2))
    else:
        for r in rows:
            if "error" in r:
                print("  ??  %-26s unreachable (%s)" % (r["title"], r["error"]))
            else:
                print("  %s  %-26s items=%-3d links=%-2d sizes=%s" % (
                    "NOTICE" if r["notice"] else "ok    ", r["title"],
                    r["items"], r["distinctLinks"], ",".join(r["sizes"])))

    if unreachable == len(SUBJECTS):
        print("\nCould not reach the API at all (network, region or token).", file=sys.stderr)
        return 2
    if bad:
        print("\n%d of %d subjects are serving the placeholder notice." % (bad, len(SUBJECTS)),
              file=sys.stderr)
        print("This is server-side: the catalog has metadata but withholds the files.",
              file=sys.stderr)
        return 1
    print("\nCatalog looks healthy.", file=sys.stderr)
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv[1:]))
