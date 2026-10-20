#!/usr/bin/env bash
# Full dexlib2 writer for narrowly scoped native method wrappers. Nothing here enters the APK.
set -euo pipefail
VENDOR="${1:-/tmp/ghosthand-tools/vendor}"
OUTPUT="$VENDOR/native-dex-tools.jar"
[ -s "$OUTPUT" ] && exit 0
TMP="$(mktemp -d /tmp/moviebox-native-dex.XXXXXX)"
trap 'rm -rf "$TMP"' EXIT
# Public, immutable BuildTools blob containing JADX 1.5.6 (the minimized Apktool jar lacks DexPool).
if [ -n "${MOVIEBOX_JADX_ARCHIVE:-}" ]; then
  cp "$MOVIEBOX_JADX_ARCHIVE" "$TMP/jadx.zip"
else
curl -fsSL --retry 3 --max-time 600 -H 'Accept: application/vnd.github.raw' \
  https://api.github.com/repos/JohnOlowe/BuildTools/git/blobs/ae477849587cb08f1f95b284b7ffd7d4e0d33d14 \
  -o "$TMP/jadx.zip"
fi
echo "545ea2be9c242511bc145755cf4bda2485ade42966e096f8b4d3da2a230e8974  $TMP/jadx.zip" | sha256sum -c -
python3 - "$TMP/jadx.zip" "$OUTPUT" <<'PY'
import hashlib, io, sys, zipfile
from pathlib import Path
with zipfile.ZipFile(sys.argv[1]) as archive:
    jar = archive.read('lib/jadx-1.5.6-all.jar')
assert hashlib.sha256(jar).hexdigest() == 'fe3e12c45acf75f92369685fd02d1d7a7323385dc725680a9b98a0dac0ea554b'
Path(sys.argv[2]).parent.mkdir(parents=True, exist_ok=True)
# Keep only the writer and its utility/annotation dependencies, not the decompiler/UI/plugins.
prefixes = ('com/android/tools/smali/', 'com/google/common/', 'javax/annotation/', 'org/checkerframework/')
with zipfile.ZipFile(io.BytesIO(jar)) as source, zipfile.ZipFile(sys.argv[2], 'w', zipfile.ZIP_DEFLATED) as out:
    for name in sorted(source.namelist()):
        if name.endswith('.class') and name.startswith(prefixes):
            info = zipfile.ZipInfo(name, (2000, 1, 1, 0, 0, 0))
            info.compress_type = zipfile.ZIP_DEFLATED
            out.writestr(info, source.read(name))
print('Native DEX writer ready:', sys.argv[2])
PY
