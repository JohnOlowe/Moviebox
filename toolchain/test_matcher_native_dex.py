#!/usr/bin/env python3
"""Check the real native search/Retrofit ABI used by the scoped reflection bridge."""
from pathlib import Path
import struct
import sys
import unittest
from zipfile import ZipFile
from make_dex_stubs import parse_dex_classes, read_uleb128, read_encoded_int

BASE = Path(sys.argv.pop(1))


def method_string_annotations(data, target):
    """Read string-valued method annotations, including Retrofit POST/GET paths."""
    sizes = struct.unpack_from('<12I', data, 56)
    ns, os, nt, ot, _, _, _, _, nm, om, nc, oc = sizes
    strings = []
    for i in range(ns):
        off, = struct.unpack_from('<I', data, os + 4*i)
        _, off = read_uleb128(data, off)
        strings.append(data[off:data.index(0, off)].decode('utf-8', 'replace'))
    types = [strings[struct.unpack_from('<I', data, ot + 4*i)[0]] for i in range(nt)]
    methods = [strings[struct.unpack_from('<HHI', data, om + 8*i)[2]] for i in range(nm)]
    result = {}
    for i in range(nc):
        row = struct.unpack_from('<8I', data, oc + 32*i)
        if types[row[0]] != target or not row[5]:
            continue
        _, fields, count, _ = struct.unpack_from('<4I', data, row[5])
        offset = row[5] + 16 + 8*fields
        for j in range(count):
            method, ann_set = struct.unpack_from('<2I', data, offset + 8*j)
            n, = struct.unpack_from('<I', data, ann_set)
            for k in range(n):
                ann, = struct.unpack_from('<I', data, ann_set + 4 + 4*k)
                t, pos = read_uleb128(data, ann + 1)
                elems, pos = read_uleb128(data, pos)
                # Retrofit HTTP annotations have one string element named value.
                if elems != 1 or types[t] not in ('Lretrofit2/http/POST;', 'Lretrofit2/http/GET;'):
                    continue
                name, pos = read_uleb128(data, pos)
                header = data[pos]
                if strings[name] == 'value' and header & 31 == 0x17:
                    value, _ = read_encoded_int(data, pos + 1, (header >> 5) + 1)
                    result[methods[method]] = (types[t], strings[value])
    return result


class NativeSearchAbiTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        with ZipFile(BASE) as apk:
            cls.net = parse_dex_classes(apk.read('classes2.dex'))
            cls.search_dex = apk.read('classes7.dex')
            cls.search = parse_dex_classes(cls.search_dex)
            cls.retrofit = parse_dex_classes(apk.read('classes9.dex'))

    def test_native_manager_retains_the_expected_lazy_client_and_retrofit(self):
        fields = {name: (flags, desc) for flags, name, desc, _ in self.net['zg/c'][3]}
        self.assertEqual('Lkotlin/Lazy;', fields['f'][1])
        self.assertTrue(fields['f'][0] & 8)
        self.assertEqual('Lokhttp3/OkHttpClient;', fields['b'][1])
        self.assertEqual('Lretrofit2/k0;', fields['c'][1])

    def test_retrofit_clone_constructor_and_immutable_configuration_fields(self):
        info = self.retrofit['retrofit2/k0']
        methods = {(name, desc) for _, name, desc, _ in info[4]}
        self.assertIn(('<init>', '(Lokhttp3/Call$Factory;Lokhttp3/HttpUrl;Ljava/util/List;ILjava/util/List;ILjava/util/concurrent/Executor;Z)V'), methods)
        self.assertIn(('b', '(Ljava/lang/Class;)Ljava/lang/Object;'), methods)
        fields = {name: desc for _, name, desc, _ in info[3]}
        self.assertEqual({k: fields[k] for k in 'bcdefghi'}, {
            'b': 'Lokhttp3/Call$Factory;', 'c': 'Lokhttp3/HttpUrl;', 'd': 'Ljava/util/List;',
            'e': 'I', 'f': 'Ljava/util/List;', 'g': 'I', 'h': 'Ljava/util/concurrent/Executor;', 'i': 'Z'})

    def test_search_service_coroutine_descriptors_and_actual_http_annotations(self):
        methods = {(name, desc) for _, name, desc, _ in self.search['yq/g'][4]}
        signature = '(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;'
        self.assertIn(('c', signature), methods)
        self.assertIn(('e', signature), methods)
        annotations = method_string_annotations(self.search_dex, 'Lyq/g;')
        self.assertEqual(('Lretrofit2/http/POST;', '/wefeed-mobile-bff/subject-api/search/v2'), annotations['c'])
        self.assertEqual(('Lretrofit2/http/POST;', '/wefeed-mobile-bff/subject-api/search'), annotations['e'])
        self.assertEqual(('Lretrofit2/http/GET;', '/wefeed-mobile-bff/subject-api/search-suggest'), annotations['d'])


if __name__ == '__main__':
    unittest.main(verbosity=2)
