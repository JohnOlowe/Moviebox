#!/usr/bin/env bash
# apktool-decode.sh -- decode an APK to smali + decoded resources with Apktool.
#
#   bash tools/apktool-decode.sh APK OUT_DIR [--no-sources]
#
#   OUT_DIR/                 decoded tree: AndroidManifest.xml, apktool.yml,
#                            res/, assets/, lib/ and smali*/
#   --no-sources             decode resources only (no baksmali) - the quick way
#                            to find out whether a tree can be rebuilt at all.
#
# Apktool's build starts a native aapt2, and Java 25's default posix_spawn
# launcher is blocked in this sandbox, so Apktool runs under the legacy FORK
# launcher (GhostHand's reverse-tools.sh does the same). Framework files and Java
# prefs are kept in the scratch tree, not in $HOME.
#
# The bundled platform jar (BuildTools' android-35.jar) is installed as Apktool's
# framework. Without it, decoding an API-35 app yields APKTOOL_DUMMY placeholders
# for every attribute and colour it cannot resolve - and a tree full of those
# cannot be rebuilt.
set -euo pipefail

HERE="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"

APK=""
OUT=""
NOSRC=0
while [ $# -gt 0 ]; do
  case "$1" in
    --no-sources) NOSRC=1; shift ;;
    -h|--help) sed -n '2,13p' "$0"; exit 0 ;;
    *) if [ -z "$APK" ]; then APK="$1"; elif [ -z "$OUT" ]; then OUT="$1"; else
         echo "unexpected argument: $1" >&2; exit 2; fi; shift ;;
  esac
done
[ -n "$APK" ] && [ -n "$OUT" ] || { echo "usage: bash tools/apktool-decode.sh APK OUT_DIR [--no-sources]" >&2; exit 2; }
[ -f "$APK" ] || { echo "no such APK: $APK" >&2; exit 1; }

if [ ! -x "$GH_TOOLS/vendor/jre/bin/java" ] || [ ! -e "$GH_TOOLS/bin/apktool.jar" ]; then
  echo "== toolchain missing - bootstrapping" >&2
  bash "$HERE/bootstrap-tools.sh" --tools-dir "$GH_TOOLS"
fi

JAVA="$GH_TOOLS/vendor/jre/bin/java"
APKTOOL="$GH_TOOLS/bin/apktool.jar"
FRAMEWORK="${APKTOOL_FRAMEWORK:-/tmp/decompile-work/framework}"
PLATFORM_JAR="$GH_TOOLS/vendor/android-35.jar"
mkdir -p "$FRAMEWORK" /tmp/decompile-work/prefs

apktool() {
  JAVA_TOOL_OPTIONS="-Djdk.lang.Process.launchMechanism=FORK" \
    "$JAVA" -Djava.util.prefs.userRoot=/tmp/decompile-work/prefs \
            -Djava.util.prefs.systemRoot=/tmp/decompile-work/prefs-sys \
            -jar "$APKTOOL" "$@"
}

VERSION="$(apktool --version 2>/dev/null | tail -1 || echo '?')"
echo "== apktool $VERSION  <- $APK"

# Apktool 3 takes a framework directory and resolves android:* against a real
# platform jar; Apktool 2 needed the framework packed into 1.apk first.
ARGS=(d -f -o "$OUT" "$APK")
if [ -s "$PLATFORM_JAR" ]; then
  if [ ! -s "$FRAMEWORK/1.apk" ]; then
    echo "== installing framework $(basename "$PLATFORM_JAR")"
    apktool if "$PLATFORM_JAR" -p "$FRAMEWORK" >/dev/null
  fi
  ARGS=("${ARGS[@]:0:2}" -p "$FRAMEWORK" "${ARGS[@]:2}")
else
  echo "!! no platform jar in $GH_TOOLS/vendor - decoding without a framework"
  echo "   (expect APKTOOL_DUMMY placeholders and an unrebuildable resource tree)"
fi
[ "$NOSRC" = 1 ] && ARGS=("${ARGS[@]:0:2}" -s "${ARGS[@]:2}")

apktool "${ARGS[@]}"
echo "== decoded to $OUT"
