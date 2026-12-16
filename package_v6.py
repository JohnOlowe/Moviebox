#!/usr/bin/env python3
"""v6 package: v5 APK + rebuilt classes_v6.dex + REMOVE libSecShell-x86.so
(no second lib at all), strip sigs, zipalign, damjay sign."""
import zipfile, subprocess, os, re, hashlib

BASE = '/home/user/output/modv5-gadget-damjay.apk'
NEW_DEX = '/home/user/v6w/classes_v6.dex'
DROP_LIB = 'lib/arm64-v8a/libSecShell-x86.so'
OUT_UNSIGNED = '/home/user/v6w/v6-unsigned.apk'
OUT = '/home/user/output/modv6-gadget-damjay.apk'
BT = '/tmp/bt/android-14'
KS = '/home/user/Moviebox/keystore/damjay_debug.keystore'
STOREPASS = '1b53591ced9ecd8d978eb6ef01b32498'

new_dex = open(NEW_DEX, 'rb').read()
sig_re = re.compile(r'^META-INF/[^/]+\.(SF|RSA|DSA|EC)$')
zin = zipfile.ZipFile(BASE)
n_swap = n_strip = n_keep = n_drop = 0
with zipfile.ZipFile(OUT_UNSIGNED, 'w', zipfile.ZIP_DEFLATED) as zout:
    for info in zin.infolist():
        name = info.filename
        if sig_re.match(name) or name == 'META-INF/MANIFEST.MF':
            n_strip += 1
            continue
        if name == DROP_LIB:
            n_drop += 1
            continue
        if name == 'classes.dex':
            zout.writestr(name, new_dex)
            n_swap += 1
            continue
        zout.writestr(info, zin.read(name))
        n_keep += 1
zin.close()
print(f'kept={n_keep} dex_swapped={n_swap} stripped={n_strip} dropped_lib={n_drop}')
assert n_swap == 1 and n_drop == 1 and n_strip >= 3

r = subprocess.run([f'{BT}/zipalign', '-f', '-p', '4', OUT_UNSIGNED, OUT_UNSIGNED + '.al'],
                   capture_output=True, text=True)
assert r.returncode == 0, r.stderr
os.replace(OUT_UNSIGNED + '.al', OUT_UNSIGNED)

r = subprocess.run([f'{BT}/apksigner', 'sign', '--ks', KS,
                    '--ks-key-alias', 'photo-triage',
                    '--ks-pass', f'pass:{STOREPASS}',
                    '--key-pass', f'pass:{STOREPASS}',
                    '--out', OUT, OUT_UNSIGNED],
                   capture_output=True, text=True)
print(r.stdout, r.stderr)
assert r.returncode == 0, 'sign failed'

r = subprocess.run([f'{BT}/apksigner', 'verify', '--verbose', OUT],
                   capture_output=True, text=True)
print(r.stdout)
assert 'Verified' in r.stdout

z = zipfile.ZipFile(OUT)
names = z.namelist()
assert 'classes.dex' in names and DROP_LIB not in names
assert z.read('classes.dex')[:8] == b'dex\n037\x00'
data = open(OUT, 'rb').read()
print(f'{OUT} {len(data)} bytes sha256={hashlib.sha256(data).hexdigest()}')
print('entries:', len(names))
os.remove(OUT_UNSIGNED)
print('V6 OK')
