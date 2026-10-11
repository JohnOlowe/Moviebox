#!/usr/bin/env bash
# smali-to-dex.sh -- assemble an Apktool-decoded tree's smali back into dex files.
#
#   bash tools/smali-to-dex.sh DECODED_TREE OUT_DIR [apiLevel]
#
#   smali/            -> OUT_DIR/classes.dex
#   smali_classes2/   -> OUT_DIR/classes2.dex      (and so on)
#
# This is the half of the rebuild that makes behaviour changes possible: edit the
# .smali, run this, and the dex is rebuilt. It calls Apktool's own assembler
# (brut.androlib.src.SmaliBuilder) directly, because Apktool's `b` command insists
# on running its 2019 aapt first, and that aapt cannot link an API-35 app.
#
# apiLevel selects the dex version the assembler writes:
#   23 -> dex 035 (what this APK ships: minSdk 23)   24 -> 037   26 -> 038   28+ -> 039
# Default 23, so a rebuild reproduces the original dex format.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"

TREE="${1:-}"
OUT="${2:-}"
API="${3:-23}"
[ -n "$TREE" ] && [ -n "$OUT" ] || { echo "usage: bash tools/smali-to-dex.sh DECODED_TREE OUT_DIR [apiLevel]" >&2; exit 2; }
[ -d "$TREE" ] || { echo "no such decoded tree: $TREE" >&2; exit 1; }

if [ ! -x "$GH_TOOLS/vendor/jre/bin/java" ] || [ ! -s "$GH_TOOLS/vendor/apktool.jar" ]; then
  echo "== toolchain missing - bootstrapping" >&2
  bash "$HERE/bootstrap-tools.sh" --tools-dir "$GH_TOOLS"
fi
JAVA="$GH_TOOLS/vendor/jre/bin/java"
ECJ="$GH_TOOLS/vendor/ecj.jar"
APKTOOL="$GH_TOOLS/vendor/apktool.jar"

echo "== compiling SmaliToDex against apktool's dexlib2"
mkdir -p /tmp/decompile-work/classes
"$JAVA" -jar "$ECJ" -source 8 -target 8 -proc:none -nowarn \
  -cp "$APKTOOL" -d /tmp/decompile-work/classes "$HERE/SmaliToDex.java"

mkdir -p "$OUT"
echo "== assembling smali -> dex (api $API)"
for d in $(ls -d "$TREE"/smali "$TREE"/smali_classes* 2>/dev/null | sort -V); do
  name="$(basename "$d")"
  case "$name" in
    smali)        dex="classes.dex" ;;
    smali_classes*) dex="classes${name#smali_classes}.dex" ;;
    *)            dex="$name.dex" ;;
  esac
  n=$(find "$d" -name '*.smali' | wc -l)
  printf '   %-18s %6s classes -> %s\n' "$name" "$n" "$dex"
  "$JAVA" -Xmx1800m -cp "/tmp/decompile-work/classes:$APKTOOL" \
    SmaliToDex "$d" "$OUT/$dex" "$API" | sed 's/^/      /'
done
echo "== dex files in $OUT"
ls -l "$OUT"
