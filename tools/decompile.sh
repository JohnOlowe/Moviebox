#!/usr/bin/env bash
# decompile.sh -- reproduce the two decompiled trees from an APK, start to finish.
#
#   bash tools/decompile.sh APK OUT_DIR [--all] [--jadx-only|--cfr-only]
#
#   OUT_DIR/jadx   JADX java + decoded manifest and res for the app's own code
#   OUT_DIR/cfr    CFR 0.152 java, from Enjarify-produced JVM bytecode
#
# By default only the first-party packages are kept (see PACKAGES below); --all
# keeps everything, libraries included. JADX always runs over the whole APK first -
# it resolves types far better with the libraries present - and the output is
# pruned afterwards. The tools themselves are fetched by bootstrap-tools.sh if the
# scratch directory is missing, so this works on a cold machine.
#
# JADX 1.5.6 is used when bootstrap-tools.sh could fetch JohnOlowe/BuildTools, and
# 1.1.0 otherwise - `jadx --version` in the output says which. Each half writes only
# its own tree, so --jadx-only re-runs JADX without touching the CFR output.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"
WORK="${DECOMPILE_WORK:-/tmp/decompile-work}"

# MovieBox's own code. com.transsion.* is the app itself, com.transsnet.* is the
# Transsion/Transsnet downloader-and-friends code, com.community.oneroon is the
# application id, and X.* is the obfuscated code that drives this build's
# libGETMODPC.so native bridge - so it is first-party to this APK.
PACKAGES="com/transsion com/transsnet com/community/oneroon X"
JAR_PREFIXES="com/transsion/,com/transsnet/,com/community/oneroon/,X/"

APK=""
OUT=""
KEEP_ALL=0
RUN_JADX=1
RUN_CFR=1
while [ $# -gt 0 ]; do
  case "$1" in
    --all) KEEP_ALL=1; shift ;;
    --jadx-only) RUN_CFR=0; shift ;;
    --cfr-only) RUN_JADX=0; shift ;;
    -h|--help) sed -n '2,14p' "$0"; exit 0 ;;
    *) if [ -z "$APK" ]; then APK="$1"; elif [ -z "$OUT" ]; then OUT="$1"; else
         echo "unexpected argument: $1" >&2; exit 2; fi; shift ;;
  esac
done
[ -n "$APK" ] && [ -n "$OUT" ] || { echo "usage: bash tools/decompile.sh APK OUT_DIR [--all]" >&2; exit 2; }
[ -f "$APK" ] || { echo "no such APK: $APK" >&2; exit 1; }
mkdir -p "$WORK"

say() { printf '\n==> %s\n' "$*"; }

if [ ! -x "$GH_TOOLS/vendor/jre/bin/java" ] || [ ! -e "$GH_TOOLS/bin/jadx" ] \
   || [ ! -s "$GH_TOOLS/cfr-0.152.jar" ] || [ ! -d "$GH_TOOLS/enjarify-src" ]; then
  say "toolchain missing - bootstrapping"
  bash "$HERE/bootstrap-tools.sh" --tools-dir "$GH_TOOLS"
fi
JAVA="$GH_TOOLS/vendor/jre/bin/java"
JADX="$GH_TOOLS/bin/jadx"
export JAVA_HOME="$GH_TOOLS/vendor/jre"
export PATH="$JAVA_HOME/bin:$PATH"

# --------------------------------------------------------------------------- JADX
if [ "$RUN_JADX" = 1 ]; then
say "JADX $("$JADX" --version 2>&1 | tail -1 | tr -d '\r') over the whole APK"
rm -rf "$WORK/jadx-full" "$OUT/jadx"
mkdir -p "$WORK/jadx-full" "$OUT/jadx/sources" "$OUT/jadx/resources"
# The launcher defaults to -Xmx4g; JADX_OPTS is appended last, so it wins.
JADX_OPTS="-Xmx1800m" "$JADX" -j 2 -d "$WORK/jadx-full" "$APK" 2>&1 | tail -5 || true

say "pruning JADX output"
if [ "$KEEP_ALL" = 1 ]; then
  cp -a "$WORK/jadx-full/sources/." "$OUT/jadx/sources/"
else
  for p in $PACKAGES; do
    [ -d "$WORK/jadx-full/sources/$p" ] || continue
    mkdir -p "$OUT/jadx/sources/$(dirname "$p")"
    cp -a "$WORK/jadx-full/sources/$p" "$OUT/jadx/sources/$p"
  done
fi
cp -a "$WORK/jadx-full/resources/AndroidManifest.xml" "$OUT/jadx/resources/AndroidManifest.xml"
[ -d "$WORK/jadx-full/resources/res" ] && cp -a "$WORK/jadx-full/resources/res" "$OUT/jadx/resources/res"
# Binary drawables are dropped: renamed webp/9.png files carry no code value and
# are half the size of the tree.
find "$OUT/jadx/resources" -type f \( -name '*.webp' -o -name '*.png' -o -name '*.jpg' \
     -o -name '*.jpeg' -o -name '*.gif' \) -delete 2>/dev/null || true
echo "    $(find "$OUT/jadx" -name '*.java' | wc -l) java files, $(du -sh "$OUT/jadx" | cut -f1)"
fi

# ---------------------------------------------------------------------------- CFR
if [ "$RUN_CFR" = 1 ]; then
# CFR reads JVM bytecode, not Dalvik: translate first (Enjarify), then decompile.
say "Enjarify: dex -> JVM bytecode"
rm -f "$WORK/full.jar"
( cd "$GH_TOOLS/enjarify-src" && python3 -O -m enjarify.main "$APK" -o "$WORK/full.jar" -f ) 2>&1 | tail -2

say "filtering jar to first-party classes"
python3 - "$WORK/full.jar" "$WORK/app-only.jar" "$JAR_PREFIXES" <<'PY'
import sys, zipfile
src, dst, prefixes = sys.argv[1:4]
keep = tuple(p for p in prefixes.split(",") if p) or None
kept = total = 0
with zipfile.ZipFile(src) as zin, zipfile.ZipFile(dst, "w", zipfile.ZIP_DEFLATED) as zout:
    for info in zin.infolist():
        if not info.filename.endswith(".class"):
            continue
        total += 1
        if keep is None or info.filename.startswith(keep):
            zout.writestr(info, zin.read(info.filename))
            kept += 1
print(f"    kept {kept} of {total} classes")
PY

say "CFR 0.152"
rm -rf "$OUT/cfr"
mkdir -p "$OUT/cfr"
# The unfiltered jar and android.jar are classpath-only: they resolve types CFR
# would otherwise print as unresolved. Only app-only.jar is decompiled.
"$JAVA" -Xmx1800m -Djava.util.prefs.userRoot="$WORK/prefs" \
        -Djava.util.prefs.systemRoot="$WORK/prefs-sys" \
        -jar "$GH_TOOLS/cfr-0.152.jar" "$WORK/app-only.jar" --outputdir "$OUT/cfr" \
        --extraclasspath "$WORK/full.jar:$GH_TOOLS/vendor/android.jar" >"$WORK/cfr.log" 2>&1 \
  || { echo "CFR reported errors; tail of $WORK/cfr.log:"; tail -20 "$WORK/cfr.log"; }
echo "    $(find "$OUT/cfr" -name '*.java' | wc -l) java files, $(du -sh "$OUT/cfr" | cut -f1)"
fi

say "DONE"
echo "    jadx: $OUT/jadx"
echo "    cfr : $OUT/cfr"
