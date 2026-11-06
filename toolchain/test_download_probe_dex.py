#!/usr/bin/env python3
"""Validate the actual native file-info bytecode patch, not just the script's text."""
from pathlib import Path
import struct
import sys
import tempfile
import unittest
from zipfile import ZipFile
from patch_dex import patch_classes7, patch_classes8
from verify_apk import verify_dex_code_items

BASE = Path(sys.argv.pop(1))


class NativeProbeTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        with ZipFile(BASE) as apk:
            cls.original = apk.read('classes8.dex')
            cls.original7 = apk.read('classes7.dex')
        with tempfile.TemporaryDirectory(prefix='moviebox-probe-dex-') as temp:
            path = Path(temp) / 'classes8.dex'
            path.write_bytes(cls.original)
            patch_classes8(str(path))
            cls.patched = path.read_bytes()
            path7 = Path(temp) / 'classes7.dex'
            path7.write_bytes(cls.original7)
            patch_classes7(str(path7))
            cls.patched7 = path7.read_bytes()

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

    def test_build_info_returns_official_client_build_without_native_apk_hash(self):
        # ART DexFileVerifier must accept every code_item and padding word in classes7.dex and classes8.dex.
        self.assertIsNone(verify_dex_code_items(self.patched7, 'classes7.dex'))
        self.assertIsNone(verify_dex_code_items(self.patched, 'classes8.dex'))
        # BuildInfo.b(String) at 0xA20228 preserves tries=1 (try=[5..55), catch_all=56) so
        # kDexTypeCodeItem stream offsets never shift, while skipping libimg_utils.so.
        self.assertEqual(1, struct.unpack_from('<H', self.patched7, 0xA20228 + 6)[0])
        self.assertEqual((0x0012, 0x1071, 0x6A57, 0x0000),
                         struct.unpack_from('<4H', self.patched7, 0xA20228 + 16 + 5 * 2))
        self.assertEqual((0x000E, 0x000D, 0x000E),
                         struct.unpack_from('<3H', self.patched7, 0xA20228 + 16 + 55 * 2))
        # BuildInfo.a() at 0xA201B0 preserves tries=1 (try=[7..11), catch_all=16) and delegates
        # to MemberProvider.h(null) (method_id 0x6A57) to return official CLIENT_BUILD.
        self.assertEqual(1, struct.unpack_from('<H', self.patched7, 0xA201B0 + 6)[0])
        self.assertEqual((0x0012, 0x1071, 0x6A57, 0x0000, 0x000C, 0x0011),
                         struct.unpack_from('<6H', self.patched7, 0xA201B0 + 16 + 7 * 2))
        self.assertEqual((0x000D, 0x001A, 0x0000, 0x0011),
                         struct.unpack_from('<4H', self.patched7, 0xA201B0 + 16 + 16 * 2))


if __name__ == '__main__':
    unittest.main(verbosity=2)
