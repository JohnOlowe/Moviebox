# Reverse-Engineering & Recompilation Toolkit (`MovieBox`)

This document describes the SDK-less Android reverse-engineering and recompilation
toolkit ported from [`JohnOlowe/GhostHand`](https://github.com/JohnOlowe/GhostHand/tree/arena/01a0d3a8-ghosthand)
and used to decompile, recompile, test, and repackage `MovieBox_signed2.apk`
(`com.community.oneroon` v4.0.20.0813.05, versionCode `50020121`, API 23–35).

## 1. Installed & Bootstrapped Tools

Running `bash toolchain/setup.sh --vendor /tmp/ghosthand-tools/vendor` (automatic
on `./build.sh`) installs the self-contained toolchain outside the git tree:

| Tool | Version / Artifact | Role |
|---|---|---|
| **OpenJDK JRE** | `21.0.10` (`$VENDOR/jre`) | Runs `ecj`, `d8`, `apktool`, `apksigner`, `jadx`, and JUnit |
| **JADX** | `1.1.0` (`@mishguru/jadx-node@3.1.0`) | DEX-to-Java decompiler (`jadx -d <out> <dex-or-apk>`) |
| **Apktool** | `2.4.1` (`$VENDOR/apktool.jar`) | Resource (`resources.arsc`, binary XML) & smali decoder/builder |
| **aapt2** | `build-tools 34.0.0` (`$VENDOR/aapt2`) | Android resource compiler, linker, and `dump badging`/`xmltree` |
| **ECJ** | `3.33.0` (`$VENDOR/ecj.jar`) | Eclipse Compiler for Java (compiles decompiled `.java` -> `.class`) |
| **D8 / R8** | `build-tools 34.0.0` (`$VENDOR/d8.jar`) | Compiles `.class` files back into Dalvik bytecode (`classes.dex`, `classes10.dex`) |
| **apksigner** | `0.9` (`$VENDOR/apksigner.jar`) | Signs APKs (v1/v2/v3) with `keystore/damjay_debug.keystore` and verifies certs |
| **CFR** | `0.152` (`org.benf:cfr`) | Secondary Java bytecode decompiler for cross-checking complex control flow |
| **make_dex_stubs.py** | `toolchain/make_dex_stubs.py` | Extracts all 62,053 classes from `classes2.dex`..`classes9.dex` into a JVM classpath stub JAR (`app-classpath.jar`) with generic `Signature`, `AnnotationDefault`, and executable `Code` attributes in ~5.5 seconds |
| **patch_framework.py** | `toolchain/patch_framework.py` | Strips `RES_TABLE_STAGED_ALIAS_TYPE` (`0x0206`) from API 34 `android.jar` so Apktool 2.4.1 can decode and rebuild API 31–35 resources cleanly |
| **verify_apk.py** | `toolchain/verify_apk.py` | Static verifier for DEX self-containment, manifest components, minSdk multidex floor, and vector drawables |

---

## 2. Architecture of `MovieBox_signed2.apk`

`MovieBox_signed2.apk` (59.2 MB) is a multi-DEX Android application (`com.community.oneroon`):

- **`classes.dex` (`app/src/main/smali/`, 12 classes)**: Primary DEX containing the
  12 customized/override classes for ad execution (`MintegralBanner`,
  `MintegralInterstitial`, `MintegralNative`, `MintegralSplash`, `MintegralVideo`),
  membership/VIP unlocking (`MemberProvider`, `PremiumProvider`, `MemberInfo`),
  update check suppression (`RemoteVersionInfo`), launcher (`SplashActivity`),
  download access check (`DownloadReDetectorGroupMainFragment$initView$4$2`), and
  ad helper (`hi.e`).
- **`classes10.dex` (`app/src/main/smali_classes10/`, 3 classes)**: Dex2C native
  bridge (`Activity0.com.get.MainActivity` loading `libActivity.so`,
  `Activity0.hidden.Hidden0`, and `androidx.fragment.app.FragmentActivity`).
- **`classes2.dex`..`classes9.dex` (62,053 classes)**: Base application modules
  (including `com.transsion.subroom.*`, decompiled and cleaned in
  `app/src/main/java/com/transsion/subroom/`) and third-party SDKs.
- **Resources (`app/src/main/res/`, 6,045 files)** and **`app/src/main/AndroidManifest.xml`**:
  Decoded against the patched API-34 framework so all Material 3 dynamic color
  references (`@android:color/system_neutral*`) and API 31–34 attributes compile
  and link cleanly.

---

## 3. Rebuilding & Publishing Commands

```bash
# Compile all 109 decompiled Java sources, run 8 JUnit tests, rebuild resources & DEX,
# align, sign with keystore/damjay_debug.keystore, and run verify_apk.py:
./build.sh

# Run only Java compilation + JUnit 4 unit tests (~3s):
./build.sh test

# After committing source changes, publish the signed debug APK on the current branch.
# Source history is preserved; only the replaceable [apk-publish] tip contains the built APK.
./publish-apk.sh

# Verify the Git publishing contracts (no Android runtime required):
python3 toolchain/test_publish_apk.py
```


## Native memory-safety overlay

`toolchain/setup_native_dex.sh` extracts the full dexlib2 writer from the immutable,
SHA-256-checked JADX 1.5.6 BuildTools archive into `/tmp/ghosthand-tools/vendor`.
`PatchNativeListLoads.java` runs **after** `patch_dex.py`, so it cannot invalidate
fixed-offset edits that still need to run. Only three native list entry points are
wrapped; their original coroutine construction/scope is retained in Job-returning
native launchers. All unrelated native instructions are compared in regression tests.
The signed APK verifier also checks the actual wrapper/Job-completion call sites.

The new constrained-heap tests run with `-Xmx64m`, including 64 large simultaneous
DASH ranges and 1,000 coalesced list reload requests. See `MEMORY_FIX.md` for the
reported crash evidence, failing previous-code reproducer and byte-transfer checks.
This tooling is host-only and is never included in the APK.
