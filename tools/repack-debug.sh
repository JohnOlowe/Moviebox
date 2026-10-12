#!/usr/bin/env bash
# repack-debug.sh -- turn an APK into a re-signed debug APK whose code can be edited.
#
#   bash tools/repack-debug.sh APK OUT_APK [--tree DIR] [--keep-tree]
#
# What it does, in order:
#
#   1. decode APK with Apktool (apktool-decode.sh) - smali + resources
#   2. make sure <application> carries android:debuggable="true"
#   3. apktool b      smali -> dex, res/ + resources.arsc -> a new resource table
#   4. apkpack.py     rewrite the zip: sizes filled in, stored entries 4-byte aligned
#                     (apktool streams its entries with data descriptors, which
#                     apksigner refuses, and leaves them unaligned)
#   5. apksigner      v1 + v2 signature with GhostHand's stable debug key
#
# Step 2 is the only edit this script makes by itself. To change behaviour, edit
# the .smali under the decoded tree and run the build steps again - see --tree.
#
#   --tree DIR      use (or write) the decoded tree there instead of a temp dir
#   --keep-tree     keep the temp tree afterwards; the script prints where it is
#
# Signing needs the v1 (JAR) signature as well as v2, because minSdk is 23:
# anything below API 24 has no idea what a v2 signature is.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"
KEYSTORE="${REPACK_KEYSTORE:-$HERE/keystore/damjay_debug.keystore}"
# From GhostHand's gradle.properties. PKCS12 stores have one password, not two:
# its GHOSTHAND_KEY_PASSWORD is one character short of the store password because
# its own toolchain/lib.sh overwrites it with the store password.
KEY_ALIAS="${REPACK_KEY_ALIAS:-photo-triage}"
KEY_PASS="${REPACK_KEY_PASS:-1b53591ced9ecd8d978eb6ef01b32498}"

APK="" OUT="" TREE="" KEEP=0
while [ $# -gt 0 ]; do
  case "$1" in
    --tree) TREE="$2"; shift 2 ;;
    --keep-tree) KEEP=1; shift ;;
    -h|--help) sed -n '2,24p' "$0"; exit 0 ;;
    *) if [ -z "$APK" ]; then APK="$1"; elif [ -z "$OUT" ]; then OUT="$1"; else
         echo "unexpected argument: $1" >&2; exit 2; fi; shift ;;
  esac
done
[ -n "$APK" ] && [ -n "$OUT" ] || { echo "usage: bash tools/repack-debug.sh APK OUT_APK [--tree DIR]" >&2; exit 2; }
[ -f "$APK" ] || { echo "no such APK: $APK" >&2; exit 1; }

if [ ! -x "$GH_TOOLS/vendor/jre/bin/java" ] || [ ! -s "$GH_TOOLS/vendor/apksigner.jar" ]; then
  echo "== toolchain missing - bootstrapping" >&2
  bash "$HERE/bootstrap-tools.sh" --tools-dir "$GH_TOOLS"
fi
JAVA="$GH_TOOLS/vendor/jre/bin/java"
APKTOOL="$GH_TOOLS/bin/apktool.jar"
APKSIGNER="$GH_TOOLS/vendor/apksigner.jar"
FRAMEWORK="${APKTOOL_FRAMEWORK:-/tmp/decompile-work/framework}"

if [ -z "$TREE" ]; then
  TREE="$(mktemp -d /tmp/repack-debug.XXXXXX)/tree"
  TREE_PARENT="$(dirname "$TREE")"
else
  TREE_PARENT=""
fi
cleanup() { [ "$KEEP" = 1 ] || [ -z "$TREE_PARENT" ] || rm -rf "$TREE_PARENT"; }
trap cleanup EXIT

apktool() {
  JAVA_TOOL_OPTIONS="-Djdk.lang.Process.launchMechanism=FORK" \
    "$JAVA" -Djava.util.prefs.userRoot=/tmp/decompile-work/prefs \
            -Djava.util.prefs.systemRoot=/tmp/decompile-work/prefs-sys \
            -jar "$APKTOOL" "$@"
}

# --- 1. decode ---------------------------------------------------------------
if [ -f "$TREE/AndroidManifest.xml" ]; then
  echo "== reusing decoded tree $TREE"
else
  echo "== 1/5 decode"
  bash "$HERE/apktool-decode.sh" "$APK" "$TREE"
fi

# --- 2. debuggable -----------------------------------------------------------
echo "== 2/5 android:debuggable"
python3 - "$TREE/AndroidManifest.xml" <<'PY'
import re, sys
path = sys.argv[1]
xml = open(path, encoding="utf-8").read()
m = re.search(r"<application\b[^>]*>", xml)
if not m:
    raise SystemExit("no <application> element in the manifest")
tag = m.group(0)
if re.search(r'android:debuggable="(true|1)"', tag):
    print("   already debuggable")
else:
    patched = tag[:-1] + ' android:debuggable="true">'
    xml = xml[:m.start()] + patched + xml[m.end():]
    open(path, "w", encoding="utf-8").write(xml)
    print("   added android:debuggable=\"true\"")
PY

# --- 3. build ----------------------------------------------------------------
echo "== 3/5 build"
UNSIGNED="${OUT%.apk}.unsigned.apk"
apktool b -f -p "$FRAMEWORK" -o "$UNSIGNED" "$TREE"
[ -s "$UNSIGNED" ] || { echo "apktool produced no APK" >&2; exit 1; }

# --- 4. repack the container -------------------------------------------------
echo "== 4/5 repack + align"
PACKED="${OUT%.apk}.aligned.apk"
python3 "$HERE/apkpack.py" "$UNSIGNED" "$PACKED" --page-align-so

# --- 5. sign -----------------------------------------------------------------
echo "== 5/5 sign"
[ -s "$KEYSTORE" ] || { echo "no keystore at $KEYSTORE" >&2; exit 1; }
mkdir -p "$(dirname "$OUT")"
"$JAVA" -jar "$APKSIGNER" sign \
  --ks "$KEYSTORE" --ks-key-alias "$KEY_ALIAS" \
  --ks-pass "pass:$KEY_PASS" --key-pass "pass:$KEY_PASS" \
  --v1-signing-enabled true --v2-signing-enabled true \
  --out "$OUT" "$PACKED" 2>&1 | grep -viE '^WARNING|restricted method' || true

"$JAVA" -jar "$APKSIGNER" verify --print-certs "$OUT" 2>&1 | grep -viE '^WARNING|restricted method'
rm -f "$UNSIGNED" "$PACKED"

echo "== $OUT"
ls -l "$OUT"
echo "== smoke check"
bash "$HERE/verify-apk.sh" "$APK" "$OUT" || true
