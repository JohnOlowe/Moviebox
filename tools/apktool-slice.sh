#!/usr/bin/env bash
# apktool-slice.sh -- turn an Apktool-decoded tree into the readable slice that
# lands in decompiled/apktool.
#
#   bash tools/apktool-slice.sh DECODED_TREE OUT_DIR
#
# Apktool lays smali out the way the dex files did (smali/, smali_classes2/...),
# which is what a rebuild needs but not what a reader wants. This copies the
# first-party packages into one tree keyed by package, so it lines up with
# decompiled/jadx and decompiled/cfr, and adds the decoded manifest and the
# text resources (binary drawables are dropped - renamed webp/9.png files that
# say nothing about behaviour).
#
# The full smali tree stays where it is: it is the build input for repacking,
# and apktool-decode.sh regenerates it.
set -euo pipefail

# com.transsion.* is the app; com.transsnet.* is Transsion's downloader-and-friends;
# com.community.oneroon is the application id; X.* drives this build's libGETMODPC.so.
PACKAGES="com/transsion com/transsnet com/community/oneroon X"

TREE="${1:-}"
OUT="${2:-}"
[ -n "$TREE" ] && [ -n "$OUT" ] || { echo "usage: bash tools/apktool-slice.sh DECODED_TREE OUT_DIR" >&2; exit 2; }
[ -d "$TREE" ] || { echo "no such decoded tree: $TREE" >&2; exit 1; }

echo "== slicing $TREE -> $OUT"
python3 - "$TREE" "$OUT" "$PACKAGES" <<'PY'
import os, shutil, sys
tree, out, packages = sys.argv[1], sys.argv[2], sys.argv[3].split()
prefixes = tuple(p.replace(".", "/") + "/" for p in packages) + ("X/",)

smali_out = os.path.join(out, "smali")
kept = 0
for d in sorted(os.listdir(tree)):
    if not (d == "smali" or d.startswith("smali_classes")):
        continue
    root = os.path.join(tree, d)
    for base, _dirs, files in os.walk(root):
        for name in files:
            if not name.endswith(".smali"):
                continue
            src = os.path.join(base, name)
            rel = os.path.relpath(src, root)
            if not rel.startswith(prefixes):
                continue
            dst = os.path.join(smali_out, rel)
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.copy2(src, dst)
            kept += 1
print(f"    smali: {kept} first-party classes")

res_out = os.path.join(out, "resources")
os.makedirs(res_out, exist_ok=True)
manifest = os.path.join(tree, "AndroidManifest.xml")
if os.path.exists(manifest):
    shutil.copy2(manifest, os.path.join(res_out, "AndroidManifest.xml"))
nres = 0
res_src = os.path.join(tree, "res")
if os.path.isdir(res_src):
    binary = (".webp", ".png", ".jpg", ".jpeg", ".gif", ".so")
    for base, _dirs, files in os.walk(res_src):
        for name in files:
            if name.lower().endswith(binary):
                continue
            src = os.path.join(base, name)
            dst = os.path.join(res_out, "res", os.path.relpath(src, res_src))
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.copy2(src, dst)
            nres += 1
print(f"    resources: {nres} text resource files + AndroidManifest.xml")
PY
du -sh "$OUT"
