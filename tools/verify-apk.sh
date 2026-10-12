#!/usr/bin/env bash
# verify-apk.sh -- check a rebuilt APK really is the same app as the original.
#
#   bash tools/verify-apk.sh ORIGINAL_APK REBUILT_APK
#
# A repack that installs but runs wrong is worse than no repack, so this compares
# the things an Android app actually depends on:
#
#   * badging        package, versionCode/Name, min/target SDK, debuggable flag
#   * dex            per-dex class sets and method counts (the code that runs)
#   * resource ids   every resource name -> numeric id (code refers to ids, not
#                    names, so an id that shifts is a runtime crash)
#   * container      res/, lib/, assets/ entry counts, and that stored entries are
#                    4-byte aligned with no streaming data descriptors
#   * signature      it verifies, and who signed it
#
# Exit status is 0 when every check passes. Differences are printed with a marker.
set -uo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"
JAVA="$GH_TOOLS/vendor/jre/bin/java"
AAPT2="$GH_TOOLS/vendor/aapt2"
FAIL=0

ORIG="${1:-}"; NEW="${2:-}"
[ -n "$ORIG" ] && [ -n "$NEW" ] || { echo "usage: bash tools/verify-apk.sh ORIGINAL_APK REBUILT_APK" >&2; exit 2; }
for f in "$ORIG" "$NEW"; do [ -f "$f" ] || { echo "no such APK: $f" >&2; exit 2; }; done

ok()   { printf '   OK    %s\n' "$*"; }
bad()  { printf '   FAIL  %s\n' "$*"; FAIL=1; }
same() { if [ "$2" = "$3" ]; then ok "$1: $2"; else bad "$1: $2 -> $3"; fi; }

echo "== badging"
"$AAPT2" dump badging "$ORIG" 2>/dev/null > /tmp/verify-badging-orig.txt
"$AAPT2" dump badging "$NEW"  2>/dev/null > /tmp/verify-badging-new.txt
python3 - <<'PY' || FAIL=1
import re
def fields(path):
    text = open(path, errors="replace").read()
    out = {}
    for key in ("name", "versionCode", "versionName", "compileSdkVersion",
                "platformBuildVersionCode", "sdkVersion", "targetSdkVersion"):
        m = re.search(rf"\b{key}[=:]\s*'([^']*)'", text)
        out[key] = m.group(1) if m else ""
    out["permissions"] = len(re.findall(r"^uses-permission:", text, re.M))
    m = re.search(r"launchable-activity: name='([^']*)'", text)
    out["launchable"] = m.group(1) if m else ""
    out["debuggable"] = bool(re.search(r"^application-debuggable$", text, re.M))
    return out
o = fields("/tmp/verify-badging-orig.txt")
n = fields("/tmp/verify-badging-new.txt")
fail = False
for key in ("name", "versionCode", "versionName", "compileSdkVersion",
            "platformBuildVersionCode", "sdkVersion", "targetSdkVersion",
            "permissions", "launchable"):
    ov, nv = str(o[key]), str(n[key])
    if not ov:
        print(f"   FAIL  {key}: nothing read from the original (check aapt2)"); fail = True
    elif ov == nv:
        print(f"   OK    {key}: {ov}")
    else:
        print(f"   FAIL  {key}: {ov} -> {nv}"); fail = True
if n["debuggable"]:
    print("   OK    rebuilt is application-debuggable")
else:
    print("   FAIL  rebuilt is NOT debuggable"); fail = True
raise SystemExit(1 if fail else 0)
PY

echo "== dex"
python3 - "$HERE" "$ORIG" "$NEW" <<'PY'
import sys, zipfile, struct, os, tempfile
sys.path.insert(0, sys.argv[1])
from dexscan import Dex

def uleb(buf, off):
    r = 0; s = 0
    while True:
        b = buf[off]; off += 1; r |= (b & 0x7F) << s
        if not (b & 0x80): return r, off
        s += 7

def methods(d):
    n = 0
    for i in range(d.class_defs_size):
        (off,) = struct.unpack_from("<I", d.buf, d.class_defs_off + i * 32 + 24)
        if off == 0:
            continue
        o = off; vals = []
        for _ in range(4):
            v, o = uleb(d.buf, o); vals.append(v)
        n += vals[2] + vals[3]
    return n

def dexes(apk):
    """Read every classes*.dex into a Dex, via a temp file per entry."""
    out = {}
    z = zipfile.ZipFile(apk)
    with tempfile.TemporaryDirectory() as tmp:
        for name in z.namelist():
            if name.endswith(".dex"):
                path = os.path.join(tmp, name)
                open(path, "wb").write(z.read(name))
                out[name] = Dex(path)
    return out

orig, new = dexes(sys.argv[2]), dexes(sys.argv[3])
fail = False
if set(orig) != set(new):
    print(f"   FAIL  dex names differ: {sorted(set(orig) ^ set(new))}"); fail = True
else:
    total_c = total_m = 0
    for name in sorted(orig, key=lambda s: int(s[7:-4]) if s[7:-4] else 0):
        oc, nc = set(orig[name].classes()), set(new[name].classes())
        om, nm = methods(orig[name]), methods(new[name])
        total_c += len(oc); total_m += om
        if oc == nc and om == nm:
            print(f"   OK    {name:<14} {len(oc):>6} classes, {om:>6} methods")
        else:
            fail = True
            print(f"   FAIL  {name:<14} classes {len(oc)}->{len(nc)} "
                  f"(only-orig {len(oc - nc)}, only-new {len(nc - oc)}), methods {om}->{nm}")
    print(f"   {'OK   ' if not fail else 'FAIL '} total {total_c} classes, {total_m} methods")
raise SystemExit(1 if fail else 0)
PY
[ $? -eq 0 ] || FAIL=1

echo "== resource ids"
"$AAPT2" dump resources "$ORIG" > /tmp/verify-res-orig.txt 2>/dev/null
"$AAPT2" dump resources "$NEW"  > /tmp/verify-res-new.txt  2>/dev/null
python3 - <<'PY' || FAIL=1
import re
def ids(path):
    out = {}
    for line in open(path, errors="replace"):
        m = re.search(r"resource (0x[0-9a-f]{8})\s+(\S+)", line)
        if m:
            out[m.group(2)] = m.group(1)
    return out
o, n = ids("/tmp/verify-res-orig.txt"), ids("/tmp/verify-res-new.txt")
moved = {k: (o[k], n[k]) for k in o if k in n and o[k] != n[k]}
gone = [k for k in o if k not in n]
new = [k for k in n if k not in o]
print(f"   entries: {len(o)} -> {len(n)}")
if not moved and not gone and not new:
    print(f"   OK    all {len(o)} resource ids identical")
    raise SystemExit(0)
for k, v in list(moved.items())[:10]:
    print(f"   FAIL  {k}: {v[0]} -> {v[1]}")
print(f"   FAIL  ids moved {len(moved)}, missing {len(gone)}, added {len(new)}")
raise SystemExit(1)
PY

echo "== container"
python3 - "$ORIG" "$NEW" <<'PY' || FAIL=1
import struct, sys, zipfile

def survey(path):
    z = zipfile.ZipFile(path)
    names = [i.filename for i in z.infolist()]
    d = open(path, "rb").read()
    eocd = d.rfind(b"PK\x05\x06")
    _, _, _, _, n_tot, _, cd_off, _ = struct.unpack_from("<IHHHHIIH", d, eocd)
    pos, storage = cd_off, []
    for _ in range(n_tot):
        (sig, vmb, vn, flags, method, t, dt, crc, cs, us, nl, el, cl,
         dsk, ia, ea, lho) = struct.unpack_from("<IHHHHHHIIIHHHHHII", d, pos)
        name = d[pos + 46:pos + 46 + nl].decode("utf-8", "replace")
        pos += 46 + nl + el + cl
        if method == 0:
            *_, lnl, lel = struct.unpack_from("<IHHHHHIIIHH", d, lho)
            storage.append((name, lho + 30 + lnl + lel, bool(flags & 0x8)))
    return names, storage

on, ostore = survey(sys.argv[1])
nn, nstore = survey(sys.argv[2])
fail = False
for label in ("res/", "lib/", "assets/"):
    a = len([x for x in on if x.startswith(label)])
    b = len([x for x in nn if x.startswith(label)])
    if a == b:
        print(f"   OK    {label} {a} entries")
    else:
        print(f"   FAIL  {label} {a} -> {b}"); fail = True
stored = len([x for x in nstore])
aligned = len([1 for _, off, _ in nstore if off % 4 == 0])
descr = len([1 for _, _, dd in nstore if dd])
print(f"   OK    {stored} stored entries, all 4-byte aligned"
      if aligned == stored else f"   FAIL  {stored - aligned} of {stored} stored entries misaligned")
if aligned != stored:
    fail = True
print(f"   OK    no streaming data descriptors"
      if descr == 0 else f"   FAIL  {descr} stored entries use data descriptors")
if descr:
    fail = True
aris = "resources.arsc"
zi = zipfile.ZipFile(sys.argv[2]).getinfo(aris)
print(f"   OK    {aris} is stored uncompressed"
      if zi.compress_type == 0 else f"   FAIL  {aris} is deflated")
raise SystemExit(1 if fail else 0)
PY

echo "== signature"
"$JAVA" -jar "$GH_TOOLS/vendor/apksigner.jar" verify --print-certs "$NEW" 2>&1 \
  | grep -viE '^WARNING|restricted method' | sed 's/^/   /'
if "$JAVA" -jar "$GH_TOOLS/vendor/apksigner.jar" verify "$NEW" >/dev/null 2>&1; then
  ok "signature verifies"
else
  bad "signature does not verify"
fi

echo
if [ "$FAIL" = 0 ]; then echo "== ALL CHECKS PASSED"; else echo "== CHECKS FAILED"; fi
exit "$FAIL"
