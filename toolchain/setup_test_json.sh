#!/usr/bin/env bash
# Real JSON implementation for host JVM tests only. Never packaged in the APK.
set -euo pipefail
VENDOR="${1:-/tmp/ghosthand-tools/vendor}"
OUT="$VENDOR/test-json-20250517.jar"
if [ -s "$OUT" ]; then exit 0; fi
WORK="$(mktemp -d /tmp/moviebox-test-json.XXXXXX)"
trap 'rm -rf "$WORK"' EXIT
# JSON-java 20250517, immutable upstream commit.
curl -fsSL --retry 3 --max-time 120 \
  https://codeload.github.com/stleary/JSON-java/tar.gz/24fafcffebf2f217fe7aa2d60438019893a0a509 \
  -o "$WORK/json.tar.gz"
tar -xzf "$WORK/json.tar.gz" -C "$WORK"
mkdir -p "$WORK/classes"
find "$WORK" -path '*/src/main/java/*.java' > "$WORK/sources.txt"
"$VENDOR/jre/bin/java" -jar "$VENDOR/ecj.jar" -8 -proc:none -nowarn \
  -d "$WORK/classes" @"$WORK/sources.txt"
python3 - "$WORK/classes" "$OUT" <<'PY'
import pathlib, sys, zipfile
root = pathlib.Path(sys.argv[1])
with zipfile.ZipFile(sys.argv[2], 'w', zipfile.ZIP_DEFLATED) as jar:
    for p in root.rglob('*.class'):
        jar.write(p, p.relative_to(root))
PY
