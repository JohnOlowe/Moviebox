#!/usr/bin/env bash
# apktool-decode.sh -- decode an APK to smali + decoded resources with Apktool 2.4.1.
#
#   bash tools/apktool-decode.sh APK OUT_DIR [--no-sources]
#
#   OUT_DIR/                 decoded tree: AndroidManifest.xml, apktool.yml,
#                            res/, assets/, lib/ and smali*/
#   --no-sources             decode resources only (no baksmali) - the quick way
#                            to find out whether a tree can be rebuilt at all.
#
# Apktool's rebuild starts its bundled native aapt, and Java 25's default
# posix_spawn launcher is blocked in this sandbox, so Apktool runs under the
# legacy FORK launcher (GhostHand's reverse-tools.sh does the same). Framework
# files and Java prefs are kept in the scratch tree, not in $HOME.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"

APK=""
OUT=""
NOSRC=0
while [ $# -gt 0 ]; do
  case "$1" in
    --no-sources) NOSRC=1; shift ;;
    -h|--help) sed -n '2,12p' "$0"; exit 0 ;;
    *) if [ -z "$APK" ]; then APK="$1"; elif [ -z "$OUT" ]; then OUT="$1"; else
         echo "unexpected argument: $1" >&2; exit 2; fi; shift ;;
  esac
done
[ -n "$APK" ] && [ -n "$OUT" ] || { echo "usage: bash tools/apktool-decode.sh APK OUT_DIR [--no-sources]" >&2; exit 2; }
[ -f "$APK" ] || { echo "no such APK: $APK" >&2; exit 1; }

if [ ! -x "$GH_TOOLS/vendor/jre/bin/java" ] || [ ! -s "$GH_TOOLS/vendor/apktool.jar" ]; then
  echo "== toolchain missing - bootstrapping" >&2
  bash "$HERE/bootstrap-tools.sh" --tools-dir "$GH_TOOLS"
fi

JAVA="$GH_TOOLS/vendor/jre/bin/java"
APKTOOL="$GH_TOOLS/vendor/apktool.jar"
FRAMEWORK="${APKTOOL_FRAMEWORK:-/tmp/decompile-work/framework}"
mkdir -p "$FRAMEWORK" /tmp/decompile-work/prefs

apktool() {
  JAVA_TOOL_OPTIONS="-Djdk.lang.Process.launchMechanism=FORK" \
    "$JAVA" -Djava.util.prefs.userRoot=/tmp/decompile-work/prefs \
            -Djava.util.prefs.systemRoot=/tmp/decompile-work/prefs-sys \
            -jar "$APKTOOL" "$@"
}

echo "== apktool $(apktool --version 2>/dev/null || echo '?')  <- $APK"
ARGS=(d -f -p "$FRAMEWORK" -o "$OUT" "$APK")
[ "$NOSRC" = 1 ] && ARGS=("${ARGS[@]:0:2}" -s "${ARGS[@]:2}")
apktool "${ARGS[@]}"
echo "== decoded to $OUT"
