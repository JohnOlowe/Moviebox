#!/usr/bin/env python3
"""Tests for check_mp4_holes: a synthetic MP4 with a known hole punched in it."""

import contextlib
import importlib.util
import io
import os
import struct
import tempfile
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
_spec = importlib.util.spec_from_file_location("check_mp4_holes", os.path.join(HERE, "check_mp4_holes.py"))
holes = importlib.util.module_from_spec(_spec)
_spec.loader.exec_module(holes)

SAMPLE = 100 << 10          # 100 KiB a sample
COUNT = 40                  # 40 samples, one a chunk, ~3.9 MiB
STEP = 675000               # media units a sample at 90000/s -> 7.5 s of video, 5 min in all
RANGE = 512 << 10


def box(kind, payload):
    return struct.pack(">I", 8 + len(payload)) + kind.encode("latin-1") + payload


def full_box(kind, version, payload):
    return box(kind, bytes([version, 0, 0, 0]) + payload)


def build(path, sample_bytes, hole_at_sample=None, hole_len=0):
    """Write an MP4 of COUNT samples; optionally overwrite the bytes of one sample with zeros."""
    body = bytearray()
    for i in range(COUNT):
        body += bytes([(i * 7 + 11) % 251 + 1]) * sample_bytes
    if hole_at_sample is not None:
        body[hole_at_sample * sample_bytes:(hole_at_sample * sample_bytes) + hole_len] = b"\0" * hole_len

    mvhd = full_box("mvhd", 0, struct.pack(">IIII", 0, 0, 1000, (COUNT * STEP * 1000) // 90000) + b"\0" * 80)
    mdhd = full_box("mdhd", 0, struct.pack(">IIII", 0, 0, 90000, COUNT * STEP) + b"\0" * 80)
    stsd = full_box("stsd", 0, struct.pack(">I", 0))
    stts = full_box("stts", 0, struct.pack(">I", 1) + struct.pack(">II", COUNT, STEP))
    stsz = full_box("stsz", 0, struct.pack(">II", 0, COUNT) + b"".join(struct.pack(">I", sample_bytes) for _ in range(COUNT)))
    stsc = full_box("stsc", 0, struct.pack(">I", 1) + struct.pack(">III", 1, 1, 1))
    # mdat starts after ftyp + moov; fill the chunk offsets in after the size is known
    stco_placeholder = full_box("stco", 0, struct.pack(">I", COUNT) + b"\0" * (4 * COUNT))
    stbl = box("stbl", stsd + stts + stsc + stsz + stco_placeholder)
    minf = box("minf", stbl)
    mdia = box("mdia", mdhd + minf)
    trak = box("trak", mdia)
    moov = box("moov", mvhd + trak)
    ftyp = box("ftyp", b"isom" + struct.pack(">I", 512) + b"isomiso2avc1mp41")

    mdat_start = len(ftyp) + len(moov) + 8
    offsets = [mdat_start + i * sample_bytes for i in range(COUNT)]
    stco = full_box("stco", 0, struct.pack(">I", COUNT) + b"".join(struct.pack(">I", o) for o in offsets))
    stbl = box("stbl", stsd + stts + stsc + stsz + stco)
    moov = box("moov", mvhd + box("trak", box("mdia", mdhd + box("minf", stbl))))

    with open(path, "wb") as fh:
        fh.write(ftyp + moov + box("mdat", bytes(body)))
    return path


class CheckHolesTest(unittest.TestCase):
    def setUp(self):
        self.dir = tempfile.mkdtemp()
        self.path = os.path.join(self.dir, "The_Order_720P_S02_E10.mp4")

    def run_main(self, *args):
        buf = io.StringIO()
        with contextlib.redirect_stdout(buf):
            rc = holes.main(list(args) or [self.path])
        return rc, buf.getvalue()

    def test_a_clean_file_reports_no_holes(self):
        build(self.path, SAMPLE)
        rc, out = self.run_main()
        self.assertEqual(rc, 0)
        self.assertIn("no run of zeros", out)
        self.assertIn("samples: 40", out)

    def test_it_finds_a_hole_and_says_what_time_it_falls_at(self):
        # zeros over samples 20 and 21: 200 KiB of video missing, in the middle
        build(self.path, SAMPLE, hole_at_sample=20, hole_len=2 * SAMPLE)
        spans = holes.zero_spans(self.path, holes.MIN_HOLE)
        self.assertEqual(len(spans), 1)
        offset, length = spans[0]
        self.assertEqual(length, 2 * SAMPLE)
        rc, out = self.run_main()
        self.assertEqual(rc, 0)
        self.assertIn("1 run(s) of zeros", out)
        self.assertIn(format(offset, ","), out)
        self.assertIn("02:30", out)  # 20 samples * 7.5 s = 2 min 30 s into the video
        self.assertIn("5.0% of the file", out)

    def test_a_hole_on_a_range_boundary_is_called_out(self):
        # a whole 512 KiB range of zeros is what a range that never arrived looks like
        build(self.path, SAMPLE)
        offset = RANGE
        with open(self.path, "r+b") as fh:
            fh.seek(offset)
            fh.write(b"\0" * RANGE)
        spans = holes.zero_spans(self.path, holes.MIN_HOLE)
        self.assertEqual(len(spans), 1)
        self.assertEqual(spans[0], (offset, RANGE))
        rc, out = self.run_main()
        self.assertIn("on a 512 KiB boundary", out)

    def test_small_zero_runs_are_ignored(self):
        with open(self.path, "wb") as fh:
            fh.write(b"\1" * 4096 + b"\0" * 20000 + b"\1" * 4096)
        self.assertEqual(holes.zero_spans(self.path, holes.MIN_HOLE), [])
        self.assertEqual(len(holes.zero_spans(self.path, 16384)), 1)

    def test_a_run_that_straddles_a_read_boundary_is_one_run(self):
        old = holes.CHUNK
        holes.CHUNK = 4096
        try:
            with open(self.path, "wb") as fh:
                fh.write(b"\1" * 4096 + b"\0" * (3 * 4096) + b"\1" * 4096)
            self.assertEqual(holes.zero_spans(self.path, 4096), [(4096, 3 * 4096)])
        finally:
            holes.CHUNK = old

    def test_the_sample_table_gives_a_byte_to_time_map(self):
        build(self.path, SAMPLE)
        with open(self.path, "rb") as fh:
            layout, mdhd = holes.sample_layout(fh)
        self.assertEqual(len(layout), COUNT)
        self.assertEqual(mdhd[0], 90000)
        self.assertEqual(layout[0][0], 720)  # first byte of the mdat body, per the builder
        self.assertEqual(holes.time_at(layout, 90000, layout[20][0]), 20 * STEP / 90000.0)
        self.assertEqual(holes.covered_seconds(layout, 90000, [(layout[10][0], SAMPLE)]),
                         STEP / 90000.0)

    def test_a_file_that_is_not_an_mp4_is_rejected(self):
        with open(self.path, "wb") as fh:
            fh.write(b"2026-12-10 07:31:48.929 I/MB_CommonInfo\n" * 100)
        rc, out = self.run_main()
        self.assertEqual(rc, 1)
        self.assertIn("not an MP4", out)


if __name__ == "__main__":
    unittest.main(verbosity=2)
