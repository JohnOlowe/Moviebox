#!/usr/bin/env bash
# build.sh -- Decompiled source compilation, JUnit testing, Apktool resource
#             rebuilding, alignment, signing, and verification for MovieBox.
#
# Usage:
#   ./build.sh [debug|all] [--no-test]
#   ./build.sh test
#   ./build.sh clean

set -euo pipefail

ROOT="$(cd "$(dirname "$0")" && pwd)"
VENDOR="${ANDROID_VENDOR:-/tmp/ghosthand-tools/vendor}"
WORK="${MOVIEBOX_BUILD_DIR:-/tmp/moviebox-build}"
BASE_APK="$ROOT/MovieBox_signed2.apk"
OUT_DEBUG="$ROOT/app/build/outputs/apk/debug/app-debug.apk"

MODE="debug"
RUN_TESTS=1
PUBLISH=0
for arg in "$@"; do
    case "$arg" in
        debug|all) MODE="debug" ;;
        test)      MODE="test" ;;
        clean)     MODE="clean" ;;
        --no-test) RUN_TESTS=0 ;;
        --publish) PUBLISH=1 ;;
        *) echo "Unknown argument: $arg" >&2; exit 2 ;;
    esac
done

if [ "$MODE" = "clean" ]; then
    rm -rf "$ROOT/app/build" "$WORK"
    echo "==> Cleaned app/build and $WORK"
    exit 0
fi

# 1. Ensure SDK-less toolchain is bootstrapped in $VENDOR
if [ ! -x "$VENDOR/jre/bin/java" ] || [ ! -f "$VENDOR/ecj.jar" ]; then
    echo "==> Bootstrapping SDK-less Android toolchain into $VENDOR ..."
    bash "$ROOT/toolchain/setup.sh" --vendor "$VENDOR"
fi

JAVA="$VENDOR/jre/bin/java"
# The dex writers are the heaviest step. 768m is what a normal host needs; a constrained
# builder can lower it (MOVIEBOX_NATIVE_HEAP=448m) without touching the script.
NATIVE_PATCH_HEAP="${MOVIEBOX_NATIVE_HEAP:-768m}"
chmod +x "$VENDOR/jre/lib/jspawnhelper" 2>/dev/null || true
ECJ="$VENDOR/ecj.jar"
D8="$VENDOR/d8.jar"
APKSIGNER="$VENDOR/apksigner.jar"
APKTOOL="$VENDOR/apktool.jar"
AAPT2="$VENDOR/aapt2"
ANDROID_JAR="$VENDOR/android.jar"
LAMBDA_STUBS="$VENDOR/core-lambda-stubs.jar"

mkdir -p "$WORK"

if [ ! -f "$BASE_APK" ]; then
    BASE_APK="$WORK/MovieBox_signed2.apk"
    if [ ! -f "$BASE_APK" ]; then
        echo "==> Restoring base APK from git object 4e1afe106398acdf2941f5a9755c6dc383c84f6a:MovieBox_signed2.apk ..."
        git -C "$ROOT" show 4e1afe106398acdf2941f5a9755c6dc383c84f6a:MovieBox_signed2.apk > "$BASE_APK"
    fi
fi

# 2. Build DEX classpath stub JAR (classes2.dex..classes9.dex) if not cached
CLASSPATH_JAR="$WORK/app-classpath.jar"
if [ ! -f "$CLASSPATH_JAR" ] || [ "$ROOT/toolchain/make_dex_stubs.py" -nt "$CLASSPATH_JAR" ]; then
    echo "==> Generating JVM classpath stubs from $BASE_APK ..."
    python3 "$ROOT/toolchain/make_dex_stubs.py" "$BASE_APK" "$CLASSPATH_JAR"
fi

# Full dexlib2 (host-only) wraps three native list launchers without replacing their workers.
bash "$ROOT/toolchain/setup_native_dex.sh" "$VENDOR"
NATIVE_DEX_JAR="$VENDOR/native-dex-tools.jar"
NATIVE_PATCH_CLASSES="$WORK/native-dex-tools"
mkdir -p "$NATIVE_PATCH_CLASSES"
"$JAVA" -jar "$ECJ" -source 8 -target 8 -proc:none -nowarn \
    -bootclasspath "$ANDROID_JAR:$LAMBDA_STUBS" -classpath "$NATIVE_DEX_JAR" \
    -d "$NATIVE_PATCH_CLASSES" "$ROOT/toolchain/PatchNativeListLoads.java" \
    "$ROOT/toolchain/PatchDownloadTargets.java" \
    "$ROOT/toolchain/PatchWatchHistoryScroll.java"

# 3. Compile all decompiled Java sources in app/src/main/java/
MAIN_CLASSES="$WORK/classes/main"
rm -rf "$MAIN_CLASSES"
mkdir -p "$MAIN_CLASSES"

JAVA_SOURCES=()
while IFS= read -r -d '' f; do
    JAVA_SOURCES+=("$f")
done < <(find "$ROOT/app/src/main/java" -name '*.java' -print0 | sort -z)

echo "==> Compiling ${#JAVA_SOURCES[@]} decompiled Java sources with ECJ ..."
"$JAVA" -jar "$ECJ" \
    -source 8 -target 8 -encoding UTF-8 -proc:none -nowarn \
    -bootclasspath "$ANDROID_JAR:$LAMBDA_STUBS" \
    -classpath "$CLASSPATH_JAR" \
    -d "$MAIN_CLASSES" \
    "${JAVA_SOURCES[@]}"

CLASS_COUNT="$(find "$MAIN_CLASSES" -name '*.class' | wc -l)"
echo "    ok  Compiled ${#JAVA_SOURCES[@]} .java files -> $CLASS_COUNT .class files"

# 4. Compile and run JUnit 4 tests
if [ "$RUN_TESTS" -eq 1 ]; then
    TEST_CLASSES="$WORK/classes/test"
    rm -rf "$TEST_CLASSES"
    mkdir -p "$TEST_CLASSES"

    TEST_SOURCES=()
    while IFS= read -r -d '' f; do
        TEST_SOURCES+=("$f")
    done < <(find "$ROOT/app/src/test/java" -name '*.java' -print0 | sort -z)

    if [ "${#TEST_SOURCES[@]}" -gt 0 ]; then
        echo "==> Compiling and running ${#TEST_SOURCES[@]} JUnit test file(s) ..."
        bash "$ROOT/toolchain/setup_test_json.sh" "$VENDOR"
        bash "$ROOT/toolchain/setup_test_http.sh" "$VENDOR"
        TEST_HTTP_JAR="$VENDOR/test-okhttp-3.14.9-okio-1.17.2.jar"
        "$JAVA" -jar "$ECJ" \
            -source 8 -target 8 -encoding UTF-8 -proc:none -nowarn \
            -bootclasspath "$ANDROID_JAR:$LAMBDA_STUBS" \
            -classpath "$MAIN_CLASSES:$TEST_HTTP_JAR:$VENDOR/junit.jar:$VENDOR/hamcrest.jar:$CLASSPATH_JAR" \
            -d "$TEST_CLASSES" \
            "${TEST_SOURCES[@]}"

        "$JAVA" -cp "$TEST_CLASSES:$MAIN_CLASSES:$VENDOR/test-json-20250517.jar:$CLASSPATH_JAR:$VENDOR/kotlin-stdlib.jar:$VENDOR/junit.jar:$VENDOR/hamcrest.jar:$ANDROID_JAR" \
            org.junit.runner.JUnitCore com.community.oneroon.MovieBoxDecompileTest hx.HistoryRecoveryTest
        # Separate JVM: real HTTP/JSON classes, no Android or DEX-generated API stubs.
        "$JAVA" -cp "$TEST_CLASSES:$MAIN_CLASSES:$TEST_HTTP_JAR:$VENDOR/test-json-20250517.jar:$VENDOR/junit.jar:$VENDOR/hamcrest.jar" \
            org.junit.runner.JUnitCore hx.PlayInfoInterceptorTest
        bash "$ROOT/toolchain/setup_test_xml.sh" "$VENDOR"
        TEST_XML_JAR="$VENDOR/test-kxml2-8ab5962-xmlpull-0856763.jar"
        TEST_BRIDGES="$WORK/classes/test-android-bridges"
        rm -rf "$TEST_BRIDGES" && mkdir -p "$TEST_BRIDGES"
        "$JAVA" -jar "$ECJ" -source 8 -target 8 -proc:none -nowarn \
            -classpath "$ANDROID_JAR:$TEST_XML_JAR" -d "$TEST_BRIDGES" \
            "$ROOT/toolchain/test_support/android/util/Log.java" "$ROOT/toolchain/test_support/android/util/Xml.java"
        # Real HTTP, JSON, XML and fragmented-MP4 data; only Android logging/XML entry points are bridged.
        "$JAVA" -cp "$TEST_BRIDGES:$TEST_CLASSES:$MAIN_CLASSES:$TEST_HTTP_JAR:$VENDOR/test-json-20250517.jar:$TEST_XML_JAR:$CLASSPATH_JAR:$VENDOR/kotlin-stdlib.jar:$VENDOR/junit.jar:$VENDOR/hamcrest.jar:$ANDROID_JAR" \
            org.junit.runner.JUnitCore hx.DownloadResourceMetadataTest hx.DownloadTransportTest hx.DownloadResourceDoorTest hx.HistoryMatcherTest hx.HistoryNativeSearchTest hx.HistoryStartupTest hx.HistoryMatcherNavigationTest hx.AlternateSubjectLinkerTest hx.LearnedLinksTest hx.CaptureTest hx.VipStateTest hx.DeviceIdentityTest hx.DownloadPinsTest hx.DashRangeIntegrityTest
        # Constrained-heap concurrency/range regression: do not hide a 512 MiB phone OOM behind a large host heap.
        "$JAVA" -Xmx64m -cp "$TEST_BRIDGES:$TEST_CLASSES:$MAIN_CLASSES:$TEST_HTTP_JAR:$VENDOR/test-json-20250517.jar:$TEST_XML_JAR:$CLASSPATH_JAR:$VENDOR/kotlin-stdlib.jar:$VENDOR/junit.jar:$VENDOR/hamcrest.jar:$ANDROID_JAR" \
            org.junit.runner.JUnitCore hx.NativeListLoadSchedulerTest hx.DashReadMemoryTest
        "$JAVA" -jar "$ECJ" -source 8 -target 8 -proc:none -nowarn \
            -bootclasspath "$ANDROID_JAR:$LAMBDA_STUBS" -classpath "$NATIVE_PATCH_CLASSES:$NATIVE_DEX_JAR:$VENDOR/junit.jar" \
            -d "$NATIVE_PATCH_CLASSES" "$ROOT/toolchain/TestNativeListLoads.java"
        PYTHONDONTWRITEBYTECODE=1 python3 - "$BASE_APK" "$WORK/native-list-input.dex" "$ROOT" <<'PY_NATIVE'
from pathlib import Path
from zipfile import ZipFile
import sys
sys.path.insert(0, sys.argv[3] + '/toolchain')
from patch_dex import patch_classes8
with ZipFile(sys.argv[1]) as apk:
    Path(sys.argv[2]).write_bytes(apk.read('classes8.dex'))
patch_classes8(sys.argv[2])
PY_NATIVE
        "$JAVA" -Xmx448m -Dmoviebox.native.input="$WORK/native-list-input.dex" \
            -cp "$NATIVE_PATCH_CLASSES:$NATIVE_DEX_JAR:$VENDOR/junit.jar:$VENDOR/hamcrest.jar" \
            org.junit.runner.JUnitCore TestNativeListLoads
        PYTHONDONTWRITEBYTECODE=1 python3 "$ROOT/toolchain/test_download_probe_dex.py" "$BASE_APK"
        PYTHONDONTWRITEBYTECODE=1 python3 "$ROOT/toolchain/test_matcher_native_dex.py" "$BASE_APK"
        python3 "$ROOT/toolchain/test_history_sql.py" "$JAVA" \
            "$TEST_CLASSES:$MAIN_CLASSES:$VENDOR/test-json-20250517.jar:$CLASSPATH_JAR:$VENDOR/kotlin-stdlib.jar:$ANDROID_JAR"
        python3 "$ROOT/toolchain/test_publish_apk.py"
        python3 "$ROOT/toolchain/test_repair_app_movies.py"
    fi
fi

if [ "$MODE" = "test" ]; then
    exit 0
fi

# 5. Dex compiled classes into classes.dex (12 primary classes) and classes10.dex (3 bridge classes)
echo "==> Running D8 DEX compiler on compiled classes ..."
DEX1_DIR="$WORK/dex1"
DEX10_DIR="$WORK/dex10"
DEX_SUBROOM_DIR="$WORK/dex-subroom"
rm -rf "$DEX1_DIR" "$DEX10_DIR" "$DEX_SUBROOM_DIR"
mkdir -p "$DEX1_DIR" "$DEX10_DIR" "$DEX_SUBROOM_DIR"

"$JAVA" -cp "$D8" com.android.tools.r8.D8 \
    --min-api 23 \
    --lib "$ANDROID_JAR" \
    --classpath "$MAIN_CLASSES" \
    --classpath "$CLASSPATH_JAR" \
    --output "$DEX1_DIR" \
    "$MAIN_CLASSES"/com/hisavana/mintegral/executer/*.class \
    "$MAIN_CLASSES"/com/transsion/member/MemberProvider.class \
    "$MAIN_CLASSES"/com/transsion/member/premium/PremiumProvider.class \
    "$MAIN_CLASSES"/com/transsion/memberapi/MemberInfo.class \
    "$MAIN_CLASSES"/com/transsion/subroom/activity/SplashActivity.class \
    "$MAIN_CLASSES"/com/transsion/version/update/RemoteVersionInfo.class \
    "$MAIN_CLASSES"/com/transsnet/downloader/fragment/DownloadReDetectorGroupMainFragment\$initView\$4\$2.class \
    "$MAIN_CLASSES"/hi/e.class \
    "$MAIN_CLASSES"/hx/*.class

"$JAVA" -cp "$D8" com.android.tools.r8.D8 \
    --min-api 23 \
    --lib "$ANDROID_JAR" \
    --classpath "$MAIN_CLASSES" \
    --classpath "$CLASSPATH_JAR" \
    --output "$DEX10_DIR" \
    "$MAIN_CLASSES"/Activity0/com/get/MainActivity.class \
    "$MAIN_CLASSES"/Activity0/hidden/Hidden0.class \
    "$MAIN_CLASSES"/androidx/fragment/app/FragmentActivity.class

SUBROOM_CLASSES=()
while IFS= read -r -d '' f; do
    SUBROOM_CLASSES+=("$f")
done < <(find "$MAIN_CLASSES/com/transsion/subroom" -name '*.class' -print0 | sort -z)

"$JAVA" -cp "$D8" com.android.tools.r8.D8 \
    --min-api 23 \
    --lib "$ANDROID_JAR" \
    --classpath "$MAIN_CLASSES" \
    --classpath "$CLASSPATH_JAR" \
    --output "$DEX_SUBROOM_DIR" \
    "${SUBROOM_CLASSES[@]}"

echo "    ok  classes.dex ($(stat -c%s "$DEX1_DIR/classes.dex") bytes), classes10.dex ($(stat -c%s "$DEX10_DIR/classes.dex") bytes)"

# 6. Install patched API-34 framework for Apktool if not cached
FW_DIR="$WORK/fw-34"
if [ ! -f "$FW_DIR/1.apk" ]; then
    echo "==> Preparing API-34 Apktool framework ..."
    mkdir -p "$FW_DIR"
    CLEAN_JAR="$WORK/android-34-clean.jar"
    python3 "$ROOT/toolchain/patch_framework.py" "$ANDROID_JAR" "$CLEAN_JAR"
    "$JAVA" -jar "$APKTOOL" if -p "$FW_DIR" "$CLEAN_JAR" >/dev/null
fi

# 7. Stage Apktool build directory from app/src/main + base APK assets/libs/classes2..9.dex
echo "==> Building APK resources and packaging with Apktool + aapt2 ..."
STAGE="$WORK/apktool-stage"
rm -rf "$STAGE"
"$JAVA" -jar "$APKTOOL" d -s -f -p "$FW_DIR" "$BASE_APK" -o "$STAGE" >/dev/null

cp "$ROOT/app/src/main/AndroidManifest.xml" "$STAGE/AndroidManifest.xml"
cp "$ROOT/app/src/main/apktool.yml" "$STAGE/apktool.yml"
cp -r "$ROOT/app/src/main/res/." "$STAGE/res/"
if [ -d "$ROOT/app/src/main/assets" ]; then
    cp -r "$ROOT/app/src/main/assets/." "$STAGE/assets/"
fi
cp "$DEX1_DIR/classes.dex" "$STAGE/classes.dex"
cp "$DEX10_DIR/classes.dex" "$STAGE/classes10.dex"
python3 "$ROOT/toolchain/patch_dex.py" "$STAGE"
# Fixed-offset patches must precede these symbolic rewrites; DEX IDs/offsets are rebuilt safely.
"$JAVA" -Xmx"$NATIVE_PATCH_HEAP" -cp "$NATIVE_PATCH_CLASSES:$NATIVE_DEX_JAR" PatchDownloadTargets \
    "$STAGE/classes2.dex" "$WORK/download-targets.dex"
cp "$WORK/download-targets.dex" "$STAGE/classes2.dex"
"$JAVA" -Xmx"$NATIVE_PATCH_HEAP" -cp "$NATIVE_PATCH_CLASSES:$NATIVE_DEX_JAR" PatchNativeListLoads \
    "$STAGE/classes8.dex" "$WORK/native-lists.dex"
"$JAVA" -Xmx"$NATIVE_PATCH_HEAP" -cp "$NATIVE_PATCH_CLASSES:$NATIVE_DEX_JAR" PatchWatchHistoryScroll \
    "$WORK/native-lists.dex" "$WORK/watch-history-scroll.dex"
cp "$WORK/watch-history-scroll.dex" "$STAGE/classes8.dex"

UNSIGNED_APK="$WORK/unsigned.apk"
rm -f "$UNSIGNED_APK"
"$JAVA" -jar "$APKTOOL" b -p "$FW_DIR" "$STAGE" -o "$UNSIGNED_APK"
rm -rf "$STAGE"

# 8. Zipalign (4-byte alignment for uncompressed entries) and sign with keystore/damjay_debug.keystore
echo "==> Aligning and signing debug APK with keystore/damjay_debug.keystore ..."
ALIGNED_APK="$WORK/aligned.apk"
python3 - "$UNSIGNED_APK" "$ALIGNED_APK" <<'PY'
import sys, zipfile

in_apk, out_apk = sys.argv[1], sys.argv[2]
with zipfile.ZipFile(in_apk, "r") as zin, open(out_apk, "wb") as fout:
    with zipfile.ZipFile(fout, "w") as zout:
        for info in zin.infolist():
            data = zin.read(info.filename)
            new_info = zipfile.ZipInfo(info.filename, date_time=info.date_time)
            new_info.external_attr = info.external_attr
            new_info.compress_type = info.compress_type
            new_info.extra = b""
            if new_info.compress_type == zipfile.ZIP_STORED:
                align = 4096 if info.filename.endswith(".so") else 4
                header_len = 30 + len(new_info.filename.encode("utf-8"))
                data_start = fout.tell() + header_len
                pad = (align - (data_start % align)) % align
                if pad:
                    new_info.extra = b"\x00" * pad
            zout.writestr(new_info, data)
PY
rm -f "$UNSIGNED_APK"

prop() {
    grep -E "^$1=" "$ROOT/gradle.properties" | head -n1 | cut -d= -f2-
}

KS_FILE="$ROOT/$(prop GHOSTHAND_STORE_FILE)"
KS_PASS="$(prop GHOSTHAND_STORE_PASSWORD)"
KEY_ALIAS="$(prop GHOSTHAND_KEY_ALIAS)"
KEY_PASS="$(prop GHOSTHAND_KEY_PASSWORD)"
if [ "${#KEY_PASS}" -lt "${#KS_PASS}" ]; then
    KEY_PASS="$KS_PASS"
fi

mkdir -p "$(dirname "$OUT_DEBUG")"
rm -f "$OUT_DEBUG" "$OUT_DEBUG.idsig"

"$JAVA" --enable-native-access=ALL-UNNAMED -jar "$APKSIGNER" sign \
    --ks "$KS_FILE" \
    --ks-pass "pass:$KS_PASS" \
    --ks-key-alias "$KEY_ALIAS" \
    --key-pass "pass:$KEY_PASS" \
    --v1-signing-enabled true \
    --v2-signing-enabled true \
    --out "$OUT_DEBUG" \
    "$ALIGNED_APK"
rm -f "$ALIGNED_APK" "$OUT_DEBUG.idsig"

# 9. Verify the signed APK
echo "==> Verifying signed debug APK ..."
"$JAVA" --enable-native-access=ALL-UNNAMED -jar "$APKSIGNER" verify --verbose "$OUT_DEBUG" | head -n 10
AAPT2="$AAPT2" python3 "$ROOT/toolchain/verify_apk.py" "$OUT_DEBUG" \
    --manifest "$ROOT/app/src/main/AndroidManifest.xml" \
    --allowlist "$ROOT/app/packaging-allowlist.txt" \
    --baseline "$ROOT/toolchain/androidx-known-dangling.txt" \
    --kind debug

# The source tree also contains decompiled classes retained in native DEX. Verify the
# actual overlay call sites, not merely that those Java files compiled successfully.
PACKAGING_CHECK="$WORK/verify-history"
mkdir -p "$PACKAGING_CHECK"
"$JAVA" -jar "$ECJ" -source 8 -target 8 -proc:none -nowarn \
    -bootclasspath "$ANDROID_JAR:$LAMBDA_STUBS" -classpath "$APKTOOL" \
    -d "$PACKAGING_CHECK" "$ROOT/toolchain/VerifyHistoryPackaging.java"
"$JAVA" -Xmx512m -cp "$PACKAGING_CHECK:$APKTOOL" VerifyHistoryPackaging \
    "$OUT_DEBUG" "$ROOT/app/src/main/assets/download_history.json"

echo "==> Build succeeded: $OUT_DEBUG ($(du -h "$OUT_DEBUG" | cut -f1))"

if [ "$PUBLISH" -eq 1 ]; then
    bash "$ROOT/publish-apk.sh"
fi
