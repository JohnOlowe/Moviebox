#!/usr/bin/env python3
"""How fast can this disk actually read?  Prints MB/s for the biggest .mp4 in a folder.

    python measure_speed.py "E:\\Movies\\Series Movies\\The Secret Circle"
    python measure_speed.py . --seconds 20

A healthy USB 3 hard disk gives 80-150 MB/s.  Under about 20 MB/s, checking 27 GB of video will
take most of an hour and the problem is the cable, the port, or the drive - not this tool.
"""

import argparse
import glob
import os
import sys
import time


def main(argv=None):
    ap = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    ap.add_argument("folder", nargs="?", default=".")
    ap.add_argument("--seconds", type=float, default=8.0, help="how long to read for (default 8)")
    args = ap.parse_args(argv)

    files = sorted(glob.glob(os.path.join(args.folder, "*.mp4")), key=os.path.getsize, reverse=True)
    if not files:
        raise SystemExit("no .mp4 files in %s" % os.path.abspath(args.folder))
    target = files[0]
    size = os.path.getsize(target)
    print("reading: %s (%.0f MB)" % (target, size / 1e6))

    read = 0
    started = time.time()
    block = 8 << 20
    with open(target, "rb", buffering=block) as handle:
        while time.time() - started < args.seconds:
            data = handle.read(block)
            if not data:
                break
            read += len(data)
    elapsed = max(time.time() - started, 0.001)
    rate = read / 1e6 / elapsed
    print("%.0f MB read in %.1f s = %.1f MB/s" % (read / 1e6, elapsed, rate))
    if rate < 20:
        print("That is very slow. Check the USB cable and port (a USB 2.0 port caps at ~35 MB/s),")
        print("and make sure the drive is not spinning down.")
    elif rate < 60:
        print("Workable, but a full 27 GB check will take about %d minutes." % (27_000 / rate / 60))
    else:
        print("Good speed for an external drive.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
