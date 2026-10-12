#!/usr/bin/env bash
# bootstrap-tools.sh -- rebuild the whole reverse-engineering toolchain on an
# empty machine, so that nothing in this repository has to carry a binary.
#
#   bash tools/bootstrap-tools.sh [--tools-dir DIR]
#
# Everything lands in a scratch directory (default /tmp/gh-tools) that is NOT part
# of this repository. Two sources are used:
#
#   JohnOlowe/BuildTools   Apktool 3.0.3, JADX 1.5.6, android-35.jar  (preferred)
#   fetched directly       JRE 25 (PyPI jdk4py), ECJ 3.45 (npm), Apktool 2.4.1 (npm,
#                          only if BuildTools is unavailable), aapt2 2.19 (PyPI),
#                          CFR 0.152 (built from its upstream tag), Enjarify,
#                          signing key (GhostHand arena/01a0d380-ghosthand)
#
# Whatever is ready is exposed as stable paths for the other scripts:
#   $GH_TOOLS/bin/jadx          $GH_TOOLS/bin/apktool.jar
#   $GH_TOOLS/cfr-0.152.jar     $GH_TOOLS/damjay_debug.keystore
#
# Needs network access to github.com, registry.npmjs.org and pypi.org only.
# Re-running is cheap; whatever is already in place is kept.
set -euo pipefail

GH_TOOLS="${GH_TOOLS:-/tmp/gh-tools}"
GH_REPO="https://github.com/JohnOlowe/GhostHand.git"
GH_APP_BRANCH="arena/01a0d380-ghosthand"     # app source + the shared signing key
BUILD_TOOLS_REPO="https://github.com/JohnOlowe/BuildTools.git"
JADX_SRI='sha512-Q3/hsNEE7uaY6K8oGvHE4ridtx+M7ndBvj98PG6C8l0EKs/DiqATaOFheQ48v07SlhFWZV9/vozQ1XUj7Rs10g=='
CFR_COMMIT='68477be3ff7171ee17ddd1a26064b9b253f1604f'

while [ $# -gt 0 ]; do
  case "$1" in
    --tools-dir) GH_TOOLS="$2"; shift 2 ;;
    -h|--help) sed -n '2,22p' "$0"; exit 0 ;;
    *) echo "unknown option: $1" >&2; exit 2 ;;
  esac
done

for bin in bash curl git python3 sha512sum tar unzip; do
  command -v "$bin" >/dev/null 2>&1 || { echo "missing required command: $bin" >&2; exit 1; }
done

mkdir -p "$GH_TOOLS"
export HOME="$GH_TOOLS/home"
export XDG_CACHE_HOME="$GH_TOOLS/xdg-cache"
export XDG_CONFIG_HOME="$GH_TOOLS/xdg-config"
export XDG_DATA_HOME="$GH_TOOLS/xdg-data"
export PIP_CACHE_DIR="$GH_TOOLS/pip-cache"
mkdir -p "$HOME" "$XDG_CACHE_HOME" "$XDG_CONFIG_HOME" "$XDG_DATA_HOME" "$PIP_CACHE_DIR"

say() { printf '\n==> %s\n' "$*"; }
clone() {  # clone REPO DIR - quietly, shallow; returns 1 if unreachable
  [ -d "$2/.git" ] && return 0
  git clone -q --depth 1 "$1" "$2" 2>/dev/null || return 1
}

# ---------------------------------------------------------------------------
say "1/6 JohnOlowe/BuildTools (Apktool 3, JADX 1.5.6, android-35.jar)"
mkdir -p "$GH_TOOLS/vendor"
if clone "$BUILD_TOOLS_REPO" "$GH_TOOLS/buildtools"; then
  BT="$GH_TOOLS/buildtools"
  [ -s "$BT/apktool_3.0.3.jar" ] && cp -f "$BT/apktool_3.0.3.jar" "$GH_TOOLS/vendor/apktool3.jar"
  [ -s "$BT/android-35.jar" ] && cp -f "$BT/android-35.jar" "$GH_TOOLS/vendor/android-35.jar"
  if [ -s "$BT/jadx-1.5.6.zip" ] && [ ! -f "$GH_TOOLS/jadx-1.5.6/bin/jadx" ]; then
    unzip -qo "$BT/jadx-1.5.6.zip" -d "$GH_TOOLS/jadx-1.5.6"
    chmod +x "$GH_TOOLS/jadx-1.5.6/bin/jadx"
  fi
  echo "    apktool3:  $(ls -l "$GH_TOOLS/vendor/apktool3.jar" 2>/dev/null | awk '{print $5" bytes"}')"
  echo "    android35: $(ls -l "$GH_TOOLS/vendor/android-35.jar" 2>/dev/null | awk '{print $5" bytes"}')"
else
  echo "    BuildTools unreachable - falling back to the older pinned tools"
fi

# ---------------------------------------------------------------------------
say "2/6 GhostHand toolchain (JRE + ECJ + Apktool + aapt2)"
if [ ! -d "$GH_TOOLS/ghosthand-tools/.git" ]; then
  git clone -q --depth 1 --branch arena/01a0d3a8-ghosthand "$GH_REPO" "$GH_TOOLS/ghosthand-tools"
fi
if [ -x "$GH_TOOLS/vendor/jre/bin/java" ] && [ -s "$GH_TOOLS/vendor/ecj.jar" ] && [ -s "$GH_TOOLS/vendor/apktool.jar" ]; then
  echo "    already installed"
else
  KEEP_TMP=0 bash "$GH_TOOLS/ghosthand-tools/toolchain/setup.sh" --vendor "$GH_TOOLS/vendor"
fi
JAVA="$GH_TOOLS/vendor/jre/bin/java"
export JAVA_HOME="$GH_TOOLS/vendor/jre"
export PATH="$JAVA_HOME/bin:$PATH"

# ---------------------------------------------------------------------------
say "3/6 JADX"
mkdir -p "$GH_TOOLS/bin"
if [ -f "$GH_TOOLS/jadx-1.5.6/bin/jadx" ]; then
  JADX_BIN="$GH_TOOLS/jadx-1.5.6/bin/jadx"
  JADX_VERSION="$("$JADX_BIN" --version 2>&1 | tail -1 | tr -d '\r')"
  echo "    BuildTools JADX $JADX_VERSION"
else
  echo "    (fallback: pinned npm tarball, JADX 1.1.0)"
  JADX_TGZ="$GH_TOOLS/jadx-node.tgz"
  [ -s "$JADX_TGZ" ] || curl -fLsS --retry 3 --max-time 600 \
    'https://registry.npmjs.org/@mishguru/jadx-node/-/jadx-node-3.1.0.tgz' -o "$JADX_TGZ"
  python3 - "$JADX_TGZ" "$JADX_SRI" <<'PY'
import base64, hashlib, sys
path, expected = sys.argv[1:]
actual = "sha512-" + base64.b64encode(hashlib.sha512(open(path, "rb").read()).digest()).decode()
if actual != expected:
    print("expected:", expected, "\nactual:  ", actual, file=sys.stderr)
    raise SystemExit(1)
print("    sha512 integrity ok")
PY
  if [ ! -f "$GH_TOOLS/jadx/jadx-1.1.0/bin/jadx" ]; then
    rm -rf "$GH_TOOLS/jadx"
    mkdir -p "$GH_TOOLS/jadx"
    tar xzf "$JADX_TGZ" -C "$GH_TOOLS/jadx" --strip-components=2 package/resources/jadx-1.1.0
    chmod +x "$GH_TOOLS/jadx/jadx-1.1.0/bin/"*
  fi
  JADX_BIN="$GH_TOOLS/jadx/jadx-1.1.0/bin/jadx"
  JADX_VERSION="$("$JADX_BIN" --version 2>&1 | tail -1 | tr -d '\r')"
  [ "$JADX_VERSION" = 1.1.0 ] || { echo "expected Jadx 1.1.0, got $JADX_VERSION" >&2; exit 1; }
fi
ln -sf "$JADX_BIN" "$GH_TOOLS/bin/jadx"

# Apktool: 3.0.3 when BuildTools supplied it, else the pinned 2.4.1.
if [ -s "$GH_TOOLS/vendor/apktool3.jar" ]; then
  ln -sf "$GH_TOOLS/vendor/apktool3.jar" "$GH_TOOLS/bin/apktool.jar"
else
  ln -sf "$GH_TOOLS/vendor/apktool.jar" "$GH_TOOLS/bin/apktool.jar"
fi

# ---------------------------------------------------------------------------
say "4/6 CFR 0.152 (built from upstream tag)"
if [ ! -s "$GH_TOOLS/cfr-0.152.jar" ]; then
  [ -d "$GH_TOOLS/cfr-source" ] || \
    git clone -q --depth 1 --branch 0.152 https://github.com/leibnitz27/cfr.git "$GH_TOOLS/cfr-source"
  [ "$(git -C "$GH_TOOLS/cfr-source" rev-parse HEAD)" = "$CFR_COMMIT" ] || \
    { echo "CFR tag resolved to an unexpected commit" >&2; exit 1; }
  CFR_GEN="$GH_TOOLS/cfr-generated/org/benf/cfr/reader/util/CfrVersionInfo.java"
  CFR_CLASSES="$GH_TOOLS/cfr-classes"
  rm -rf "$CFR_CLASSES"; mkdir -p "$(dirname "$CFR_GEN")" "$CFR_CLASSES"
  python3 - "$GH_TOOLS/cfr-source/src-templates/org/benf/cfr/reader/util/CfrVersionInfo.java" \
            "$CFR_GEN" "$CFR_COMMIT" <<'PY'
import sys
src, dst, commit = sys.argv[1:]
text = open(src, encoding="utf-8").read()
for old, new in (("${project.version}", "0.152"),
                 ("${git.commit.id.abbrev}", commit[:8]),
                 ("${git.dirty}", "false")):
    if old not in text:
        raise SystemExit("CFR version template changed; refusing an unreviewed build")
    text = text.replace(old, new)
open(dst, "w", encoding="utf-8").write(text)
PY
  mapfile -d '' CFR_SOURCES < <(find "$GH_TOOLS/cfr-source/src" -type f -name '*.java' -print0 | sort -z)
  CFR_SOURCES+=("$CFR_GEN")
  echo "    compiling ${#CFR_SOURCES[@]} CFR sources with ECJ"
  "$JAVA" -jar "$GH_TOOLS/vendor/ecj.jar" -source 8 -target 8 -encoding UTF-8 -proc:none \
    -nowarn -d "$CFR_CLASSES" "${CFR_SOURCES[@]}"
  python3 - "$CFR_CLASSES" "$GH_TOOLS/cfr-source/LICENSE" "$GH_TOOLS/cfr-0.152.jar" <<'PY'
import os, sys, zipfile
root, license_path, output = sys.argv[1:]
with zipfile.ZipFile(output, "w", zipfile.ZIP_DEFLATED) as jar:
    jar.writestr("META-INF/MANIFEST.MF",
                 "Manifest-Version: 1.0\r\nMain-Class: org.benf.cfr.reader.Main\r\n\r\n")
    jar.write(license_path, "META-INF/licenses/CFR-LICENSE")
    for base, _dirs, files in os.walk(root):
        for name in sorted(files):
            path = os.path.join(base, name)
            jar.write(path, os.path.relpath(path, root))
PY
fi
"$JAVA" -jar "$GH_TOOLS/cfr-0.152.jar" --version 2>&1 | head -1

# ---------------------------------------------------------------------------
say "5/6 Enjarify (dex -> JVM bytecode, the conversion CFR needs)"
if ! clone https://github.com/google/enjarify.git "$GH_TOOLS/enjarify-src"; then
  git clone -q --depth 1 https://github.com/google/enjarify.git "$GH_TOOLS/enjarify-src"
fi
echo "    $(git -C "$GH_TOOLS/enjarify-src" rev-parse --short HEAD)"

# ---------------------------------------------------------------------------
say "6/6 signing key (GhostHand $GH_APP_BRANCH)"
if [ ! -d "$GH_TOOLS/ghosthand-app" ]; then
  git clone -q --depth 1 --branch "$GH_APP_BRANCH" "$GH_REPO" "$GH_TOOLS/ghosthand-app"
fi
cp -f "$GH_TOOLS/ghosthand-app/keystore/damjay_debug.keystore" "$GH_TOOLS/damjay_debug.keystore"
echo "    $(git -C "$GH_TOOLS/ghosthand-app" rev-parse --short HEAD) -> $GH_TOOLS/damjay_debug.keystore"

# ---------------------------------------------------------------------------
say "TOOLCHAIN READY in $GH_TOOLS"
APKTOOL_LINK="$(readlink -f "$GH_TOOLS/bin/apktool.jar")"
cat <<SUMMARY
    java     : $JAVA
    jadx     : $JADX_BIN ($JADX_VERSION)
    apktool  : $APKTOOL_LINK ($("$JAVA" -jar "$APKTOOL_LINK" --version 2>/dev/null || echo '?'))
    cfr      : $GH_TOOLS/cfr-0.152.jar
    aapt2    : $GH_TOOLS/vendor/aapt2
    enjarify : $GH_TOOLS/enjarify-src
    keystore : $GH_TOOLS/damjay_debug.keystore
    platform : $( [ -s "$GH_TOOLS/vendor/android-35.jar" ] && echo "$GH_TOOLS/vendor/android-35.jar" || echo "$GH_TOOLS/vendor/android.jar")
SUMMARY
