#!/usr/bin/env python3
"""Read-only check for holes in a downloaded MP4.

The app preallocates a download's full length up front and then writes it range by range.  When a
range never arrives - retries exhausted, task marked error, phone slept - the file keeps its full
length and the missing bytes are still zeros.  Playback therefore runs fine up to the first hole and
then stops, or jumps, exactly where the video data stops existing.

This script never writes to the file.  It reports:

  * the top-level boxes and the file's duration;
  * every run of zeros at least MIN_HOLE bytes long, with the time in the episode each run covers;
  * how many bytes of video that is - the hole, not the whole file;
  * whether the runs line up with the downloader's 512 KiB ranges, which is what a range that never
    arrived looks like.

Usage:
    python check_mp4_holes.py [file.mp4]
    python check_mp4_holes.py --min-hole 32768 file.mp4
"""

import argparse
import os
import re
import struct
import sys

MIN_HOLE = 64 << 10
CHUNK = 4 << 20
READ_CHUNK = 8 << 20
ZERO_BLOCK = 512 << 10
RANGE = 512 << 10  # the downloader's own range size, used only to recognise the pattern


# ---------------------------------------------------------------- boxes

def boxes(fh, start, end):
    """Yield (type, offset, size, header) for the boxes between start and end."""
    pos = start
    while pos + 8 <= end:
        fh.seek(pos)
        head = fh.read(16)
        if len(head) < 8:
            return
        size = struct.unpack(">I", head[:4])[0]
        kind = head[4:8].decode("latin-1")
        header = 8
        if size == 1:  # 64-bit size
            if len(head) < 16:
                return
            size = struct.unpack(">Q", head[8:16])[0]
            header = 16
        elif size == 0:  # to end of file/box
            size = end - pos
        if size < header or pos + size > end:
            return
        yield (kind, pos, size, header)
        pos += size


def find_box(fh, path, start=None, end=None):
    """Find a box by a slash-separated path, e.g. 'moov/trak/mdia/minf'."""
    if start is None:
        start, end = 0, os.fstat(fh.fileno()).st_size
    parts = path.split("/")
    for kind, offset, size, header in boxes(fh, start, end):
        if kind != parts[0]:
            continue
        if len(parts) == 1:
            return offset, size
        inner = find_box(fh, "/".join(parts[1:]), offset + header, offset + size)
        if inner:
            return inner
    return None


def box_data(fh, box):
    offset, size = box
    fh.seek(offset)
    head = fh.read(16)
    header = 16 if struct.unpack(">I", head[:4])[0] == 1 else 8
    fh.seek(offset + header)
    return fh.read(size - header)


# ---------------------------------------------------------------- tables

def parse_mvhd(fh):
    box = find_box(fh, "moov/mvhd")
    if not box:
        return None, None
    data = box_data(fh, box)
    version = data[0]
    if version == 1:
        timescale, duration = struct.unpack(">IQ", data[20:32])
    else:
        timescale, duration = struct.unpack(">II", data[12:20])
    return timescale, duration


def parse_mdhd(fh):
    box = find_box(fh, "moov/trak/mdia/mdhd")
    if not box:
        return None, None
    data = box_data(fh, box)
    version = data[0]
    if version == 1:
        timescale, duration = struct.unpack(">IQ", data[20:32])
    else:
        timescale, duration = struct.unpack(">II", data[12:20])
    return timescale, duration


def parse_stts(fh):
    box = find_box(fh, "moov/trak/mdia/minf/stbl/stts")
    if not box:
        return []
    data = box_data(fh, box)
    count = struct.unpack(">I", data[4:8])[0]
    out = []
    for i in range(count):
        n, delta = struct.unpack(">II", data[8 + i * 8:16 + i * 8])
        out.append((n, delta))
    return out


def parse_stsz(fh):
    box = find_box(fh, "moov/trak/mdia/minf/stbl/stsz")
    if not box:
        return []
    data = box_data(fh, box)
    uniform, count = struct.unpack(">II", data[4:12])
    if uniform:
        return [uniform] * count
    return list(struct.unpack(">%dI" % count, data[12:12 + 4 * count]))


def parse_stsc(fh):
    box = find_box(fh, "moov/trak/mdia/minf/stbl/stsc")
    if not box:
        return []
    data = box_data(fh, box)
    count = struct.unpack(">I", data[4:8])[0]
    out = []
    for i in range(count):
        first, per_chunk, desc = struct.unpack(">III", data[8 + i * 12:20 + i * 12])
        out.append((first, per_chunk, desc))
    return out


def parse_chunk_offsets(fh):
    for name, width in (("stco", 4), ("co64", 8)):
        box = find_box(fh, "moov/trak/mdia/minf/stbl/" + name)
        if not box:
            continue
        data = box_data(fh, box)
        count = struct.unpack(">I", data[4:8])[0]
        fmt = ">%d%s" % (count, "I" if width == 4 else "Q")
        return list(struct.unpack(fmt, data[8:8 + width * count]))
    return []


def sample_layout(fh):
    """[(byte offset, size, decode time in media units)] in file order, or []."""
    sizes = parse_stsz(fh)
    chunks = parse_chunk_offsets(fh)
    stsc = parse_stsc(fh)
    stts = parse_stts(fh)
    if not (sizes and chunks and stsc):
        return [], None

    # stsc: which chunk index each run of entries starts at, and how many samples each chunk holds
    times = []
    dts = 0
    for count, delta in stts:
        for _ in range(count):
            times.append(dts)
            dts += delta

    layout = []
    index = 0
    for run, (first_chunk, per_chunk, _desc) in enumerate(stsc):
        last_chunk = stsc[run + 1][0] - 1 if run + 1 < len(stsc) else len(chunks)
        for chunk_no in range(first_chunk, last_chunk + 1):
            if chunk_no - 1 >= len(chunks):
                break
            offset = chunks[chunk_no - 1]
            for _ in range(per_chunk):
                if index >= len(sizes):
                    break
                size = sizes[index]
                layout.append((offset, size, times[index] if index < len(times) else 0))
                offset += size
                index += 1
    return layout, parse_mdhd(fh)


# ---------------------------------------------------------------- holes

def zero_spans(path, min_len=MIN_HOLE, start=0, end=None):
    """[(offset, length)] for every run of zero bytes at least min_len long, in file order.

    Fast path: an all-zero block is one memcmp, which runs at disk speed.  A block that only *might*
    hold a long run (its zero count is at least min_len) is searched properly.  The earlier
    byte-by-byte version took minutes per episode, because compressed video is full of single zero
    bytes and every one of them cost interpreter steps.
    """
    size = os.path.getsize(path)
    if end is None:
        end = size
    pattern = re.compile(rb"\x00{%d,}" % max(1, min_len))
    zeros = bytes(ZERO_BLOCK)
    spans = []
    open_run = None
    pos = start

    def record(first, last):
        if last - first < min_len:
            return
        if spans and first <= spans[-1][0] + spans[-1][1]:
            previous = spans[-1]
            spans[-1] = (previous[0], max(previous[1], last - previous[0]))
        else:
            spans.append((first, last - first))

    with open(path, "rb", buffering=READ_CHUNK) as fh:
        fh.seek(start)
        while pos < end:
            data = fh.read(min(ZERO_BLOCK, end - pos))
            if not data:
                break
            if data == zeros[:len(data)]:
                if open_run is None:
                    open_run = pos
                pos += len(data)
                continue
            leading = len(data) - len(data.lstrip(b"\0"))
            if open_run is not None:
                record(open_run, pos + leading)
                open_run = None
            elif leading >= min_len:
                # a long run that starts and ends inside this block, at its very beginning
                record(pos, pos + leading)
            if data.count(0) >= min_len:
                for match in pattern.finditer(data, leading):
                    if match.end() == len(data):        # may carry on into the next block
                        open_run = pos + match.start()
                    else:
                        record(pos + match.start(), pos + match.end())
            else:
                trailing = len(data) - len(data.rstrip(b"\0"))
                if trailing:                            # small here, it may grow in the next block
                    open_run = pos + len(data) - trailing
            pos += len(data)
    if open_run is not None:
        record(open_run, end)
    return spans


def data_end(path):
    """Offset just past the last sample, when the file has a readable sample table."""
    try:
        with open(path, "rb") as fh:
            result = sample_layout(fh)
    except (OSError, ValueError):
        return None
    layout = result[0] if isinstance(result, tuple) else result
    if not layout:
        return None
    offset, length = layout[-1][0], layout[-1][1]
    return offset + length


def first_nonzero(data, start):
    """Index of the first byte that is not zero at or after start, or -1."""
    for i in range(start, len(data)):
        if data[i]:
            return i
    return -1


# ---------------------------------------------------------------- report

def clock(seconds):
    if seconds is None:
        return "?"
    seconds = float(seconds)
    hours, rest = divmod(int(seconds), 3600)
    minutes, secs = divmod(rest, 60)
    if hours:
        return "%d:%02d:%02d" % (hours, minutes, secs)
    return "%02d:%02d" % (minutes, secs)


def time_at(layout, media_timescale, offset):
    """Decode time (seconds) of the sample that starts at or contains this byte offset."""
    if not layout or not media_timescale:
        return None
    lo, hi = 0, len(layout) - 1
    best = None
    while lo <= hi:
        mid = (lo + hi) // 2
        start, size, dts = layout[mid]
        if start <= offset:
            best = layout[mid]
            lo = mid + 1
        else:
            hi = mid - 1
    if best is None:
        return 0.0
    return best[2] / float(media_timescale)


def covered_seconds(layout, media_timescale, spans):
    """How much video sits inside those holes, from the sample table itself."""
    if not layout or not media_timescale:
        return None
    total = 0
    for i, (start, size, dts) in enumerate(layout):
        delta = layout[i + 1][2] - dts if i + 1 < len(layout) else 0
        for offset, length in spans:
            if start < offset + length and start + size > offset:
                total += delta
                break
    return total / float(media_timescale)


def main(argv=None):
    ap = argparse.ArgumentParser(description="Report holes (unwritten ranges) in a downloaded MP4.")
    ap.add_argument("path", nargs="?", default=".", help="the .mp4 file (or a folder holding one)")
    ap.add_argument("--min-hole", type=int, default=MIN_HOLE, help="shortest run of zeros to report")
    args = ap.parse_args(argv)

    path = args.path
    if os.path.isdir(path):
        found = [os.path.join(path, n) for n in sorted(os.listdir(path))
                 if n.lower().endswith(".mp4")]
        if len(found) != 1:
            print("%d .mp4 files in %s - name one of them:" % (len(found), path))
            for one in found:
                print("    %s" % os.path.basename(one))
            return 2
        path = found[0]
    if not os.path.isfile(path):
        print("no such file: %s" % path)
        return 2

    size = os.path.getsize(path)
    print("file:   %s" % os.path.basename(path))
    print("size:   %s bytes (%.1f MiB)" % (format(size, ","), size / 2.0 ** 20))

    with open(path, "rb") as fh:
        top = [(k, o, s) for k, o, s, _h in boxes(fh, 0, size)]
    if not top:
        print("this is not an MP4: no boxes at the start")
        return 1
    print("boxes:  " + ", ".join("%s@%s %s" % (k, format(o, ","), format(s, ",")) for k, o, s in top[:6]))
    with open(path, "rb") as fh:
        mvhd = parse_mvhd(fh)
        layout, mdhd = sample_layout(fh)
    mv_timescale, mv_duration = mvhd
    if mv_timescale and mv_duration:
        print("length: %s (movie timescale %d)" % (clock(mv_duration / float(mv_timescale)), mv_timescale))
    media_timescale = mdhd[0] if mdhd else None
    if layout:
        print("samples: %s, first byte %s, last byte %s" % (
            format(len(layout), ","), format(layout[0][0], ","),
            format(layout[-1][0] + layout[-1][1], ",")))

    spans = zero_spans(path, args.min_hole)
    if not spans:
        print("\nno run of zeros longer than %s bytes: the file has no holes." % format(args.min_hole, ","))
    else:
        print("\n%d run(s) of zeros of %s bytes or more:" % (len(spans), format(args.min_hole, ",")))
        total = 0
        for offset, length in spans:
            total += length
            start_time = time_at(layout, media_timescale, offset)
            end_time = time_at(layout, media_timescale, offset + length)
            shifted = offset % RANGE
            print("  %14s .. %-14s %10s bytes (%6.2f MiB)  %s .. %s  %s" % (
                format(offset, ","), format(offset + length, ","), format(length, ","),
                length / 2.0 ** 20,
                clock(start_time) if start_time is not None else "?",
                clock(end_time) if end_time is not None else "?",
                "on a 512 KiB boundary" if shifted == 0 else "starts %d bytes into a range" % shifted))
        print("  total %s bytes (%.2f MiB) - %.1f%% of the file" % (
            format(total, ","), total / 2.0 ** 20, 100.0 * total / size))
        seconds = covered_seconds(layout, media_timescale, spans) if layout else None
        if seconds:
            print("  that is about %s of video with no data behind it" % clock(seconds))

    if layout:
        last = layout[-1][0] + layout[-1][1]
        if last < size:
            print("\nthe last sample ends at %s, %s bytes before the end of the file" % (
                format(last, ","), format(size - last, ",")))
    return 0


if __name__ == "__main__":
    sys.exit(main())
