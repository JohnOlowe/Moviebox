#!/usr/bin/env bash
# Real XML APIs/parser for host-only DASH tests. These classes never enter the APK/D8 path.
set -euo pipefail
VENDOR="${1:-/tmp/ghosthand-tools/vendor}"
OUT="$VENDOR/test-kxml2-8ab5962-xmlpull-0856763.jar"
if [ -s "$OUT" ]; then exit 0; fi
WORK="$(mktemp -d /tmp/moviebox-test-xml.XXXXXX)"
trap 'rm -rf "$WORK"' EXIT
mkdir -p "$WORK/kxml" "$WORK/xmlpull" "$WORK/classes"
curl -fsSL --retry 3 --max-time 120 \
  https://codeload.github.com/kobjects/kxml2/tar.gz/8ab596248a9c70c8cafe286efb013642cc821d11 -o "$WORK/kxml.tar.gz"
curl -fsSL --retry 3 --max-time 120 \
  https://codeload.github.com/xmlpull-xpp3/xmlpull-xpp3/tar.gz/085676375026139e2f6defc63f212177c0e2281b -o "$WORK/xmlpull.tar.gz"
printf '%s  %s\n' \
  800ca3e54e188dc6f0923deb9d6b8e2cfa68eb2b4ec46a0d43c14111d0935199 "$WORK/kxml.tar.gz" \
  ffe85d357a3c840b3bf21a45449519c6587ce1ee3ada2bba7631997d14c59ce6 "$WORK/xmlpull.tar.gz" | sha256sum -c -
tar -xzf "$WORK/kxml.tar.gz" -C "$WORK/kxml" --strip-components=1
tar -xzf "$WORK/xmlpull.tar.gz" -C "$WORK/xmlpull" --strip-components=1
find "$WORK/kxml/src/main/java/org" "$WORK/xmlpull/xmlpull/src/main/java/org" -name '*.java' > "$WORK/sources.txt"
"$VENDOR/jre/bin/java" -jar "$VENDOR/ecj.jar" -source 8 -target 8 -proc:none -nowarn \
  -d "$WORK/classes" @"$WORK/sources.txt"
python3 - "$WORK" <<'PY'
from pathlib import Path
from zipfile import ZipFile, ZIP_DEFLATED
import sys
work=Path(sys.argv[1])
with ZipFile(work/'test-xml.jar','w',ZIP_DEFLATED) as out:
    for p in sorted((work/'classes').rglob('*.class')): out.write(p,p.relative_to(work/'classes').as_posix())
    out.write(work/'kxml/license.txt','META-INF/kxml2-LICENSE.txt')
    out.write(work/'xmlpull/xmlpull/LICENSE.txt','META-INF/xmlpull-LICENSE.txt')
PY
mv "$WORK/test-xml.jar" "$OUT"
