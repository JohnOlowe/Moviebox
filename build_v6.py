#!/usr/bin/env python3
"""v6 dex build: smali-rebuilt front (Java dumper, no2nd lib) + original tail.
Footer map_end must equal the NEW front length (the only front<->tail binding).
Checksums recomputed over the full file; magic relabeled037 like the original."""
import struct, hashlib, zipfile, sys

FRONT = '/home/user/v6w/front_v6.dex'
V5APK = '/home/user/output/modv6-gadget-damjay.apk'   # current carrier of the tail
OUT = '/home/user/v6w/classes_v6.dex'

front = bytearray(open(FRONT, 'rb').read())
# tail = everything after the previous front (same79,384,608 bytes as ground truth)
v5dex = zipfile.ZipFile(V5APK).read('classes.dex')
ORIG_FRONT_LEN = 1615264
tail = bytearray(v5dex[ORIG_FRONT_LEN:])
assert len(tail) == 79384608, len(tail)
assert tail[-4:] == b'fdex', tail[-4:]

# sanity on the smali front
assert bytes(front[:4]) == b'dex\n', bytes(front[:8])
magic_ver = bytes(front[4:7])
print('smali magic:', magic_ver)
front[4:7] = b'037'                      # relabel to match the original

front_len = len(front)
# patch footer map_end (tail[-12:-8]) to the new front length
struct.pack_into('<I', tail, len(tail) - 12, front_len)

dex = bytes(front) + bytes(tail)
total = len(dex)
dex = bytearray(dex)

# header: file_size @32
struct.pack_into('<I', dex, 32, total)
# magic final check
assert bytes(dex[:8]) == b'dex\n037\x00', bytes(dex[:8])

# checksums: sha1(bytes[32:total]) -> @12..32 ; adler32(bytes[12:total]) -> @8
sig = hashlib.sha1(bytes(dex[32:total])).digest()
dex[12:32] = sig
import zlib
adler = zlib.adler32(bytes(dex[12:total])) & 0xffffffff
struct.pack_into('<I', dex, 8, adler)

open(OUT, 'wb').write(bytes(dex))
print(f'wrote {OUT}: {total} bytes (front={front_len}, tail={len(tail)})')

# ---------------- battery ----------------
d = bytes(dex)
ok = True
def chk(name, cond, extra=''):
    global ok
    print(('PASS ' if cond else 'FAIL ') + name + (' ' + str(extra) if extra else ''))
    if not cond: ok = False

chk('magic037', d[:8] == b'dex\n037\x00')
chk('file_size', struct.unpack_from('<I', d, 32)[0] == total)
map_off = struct.unpack_from('<I', d, 52)[0]
# walk map list of the FRONT portion
p = map_off
size = struct.unpack_from('<I', d, p)[0]; p += 4
last_end = None
for i in range(size):
    t, u, c, off = struct.unpack_from('<HHII', d, p); p += 12
map_bytes = 4 + 12 * size
map_end = map_off + map_bytes
chk('map_end==front_len', map_end == front_len, f'{map_end} vs {front_len}')
footer_map_end = struct.unpack_from('<I', d, total - 12)[0]
chk('footer==map_end', footer_map_end == front_len, footer_map_end)
data_size = struct.unpack_from('<I', d, 104)[0]
data_off = struct.unpack_from('<I', d, 108)[0]
chk('data end==front_len', data_off + data_size == front_len, f'{data_off}+{data_size}')
# tail identity except footer map_end field
orig_tail = v5dex[ORIG_FRONT_LEN:]
new_tail = bytes(dex[front_len:])
chk('tail len', len(new_tail) == len(orig_tail))
chk('tail identical except map_end field',
    new_tail[:len(new_tail)-12] == orig_tail[:len(orig_tail)-12] and
    new_tail[len(new_tail)-4:] == orig_tail[len(orig_tail)-4:])
# id tables inside front
str_ids_sz = struct.unpack_from('<I', d, 56)[0]
chk('string_ids in front', str_ids_sz and struct.unpack_from('<I', d, 60)[0] < front_len)
class_defs_sz = struct.unpack_from('<I', d, 96)[0]
chk('class_defs count', class_defs_sz == 1197, class_defs_sz)

sys.exit(0 if ok else 1)
