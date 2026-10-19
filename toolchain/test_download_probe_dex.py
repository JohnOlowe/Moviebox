#!/usr/bin/env python3
"""Validate the actual native file-info bytecode patch, not just the script's text."""
from pathlib import Path
import struct
import sys
import tempfile
import unittest
from zipfile import ZipFile
from patch_dex import patch_classes8

BASE = Path(sys.argv.pop(1))


class NativeProbeTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        with ZipFile(BASE) as apk:
            cls.original = apk.read('classes8.dex')
        with tempfile.TemporaryDirectory(prefix='moviebox-probe-dex-') as temp:
            path = Path(temp) / 'classes8.dex'
            path.write_bytes(cls.original)
            patch_classes8(str(path))
            cls.patched = path.read_bytes()

    def test_native_size_probe_explicitly_uses_head(self):
        offset = 0x9ABD98 + 16 + 94 * 2
        self.assertEqual((0x0A1A, 0x1FA5, 0x0B12, 0x0000, 0x306E, 0xF2F2, 0x0BA9),
                         struct.unpack_from('<7H', self.patched, offset))
        # Method size/register/try metadata remains unchanged: no relocation or new references.
        self.assertEqual(self.original[0x9ABD98:0x9ABD98+16], self.patched[0x9ABD98:0x9ABD98+16])
        b = self.original
        string_ids = struct.unpack_from('<I', b, 60)[0]
        offset = struct.unpack_from('<I', b, string_ids + 4 * 0x1FA5)[0]
        while b[offset] & 128:
            offset += 1
        offset += 1
        self.assertEqual(b'HEAD', b[offset:b.index(0, offset)])

    def test_probe_failure_clears_stale_notice_size(self):
        self.assertEqual((0x2071, 0xCECD, 0x00A9, 0x090C, 0x206E, 0x0C5E, 0x0098, 0x000E),
                         struct.unpack_from('<8H', self.patched, 0x9ABCC4 + 16))
        # Non-200/206 branch still reaches the zero-size setter, not a stale successful probe.
        self.assertEqual(0x0E28, struct.unpack_from('<H', self.patched, 0x9ABD98 + 16 + 125 * 2)[0])

    def test_unexpected_native_probe_shape_is_not_patched_blindly(self):
        b = bytearray(self.original)
        struct.pack_into('<H', b, 0x9ABD98 + 16 + 94 * 2, 0)
        with tempfile.TemporaryDirectory(prefix='moviebox-probe-mismatch-') as temp:
            path = Path(temp) / 'classes8.dex'
            path.write_bytes(b)
            with self.assertRaises(AssertionError):
                patch_classes8(str(path))


if __name__ == '__main__':
    unittest.main(verbosity=2)
