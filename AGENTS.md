# AGENTS.md — MovieBox Decompilation, Build & Publish Guide

## Overview

This repository contains the decompiled source code, resources, manifest, SDK-less
build pipeline, unit tests, signing keystore, and orphan-branch publisher for
**MovieBox** (`com.community.oneroon`, v4.0.20.0813.05, `versionCode=50020121`),
built using the toolchain from [`JohnOlowe/GhostHand`](https://github.com/JohnOlowe/GhostHand).

## Key Directories & Files

- `app/src/main/java/` — **109 decompiled & cleaned Java source files** (all 12 classes
  from `classes.dex`, all 3 classes from `classes10.dex`, and all 94 classes of the
  `com.transsion.subroom` application module). Every file compiles with `0` errors
  via `ecj.jar` and `d8.jar`.
- `app/src/main/smali/` & `app/src/main/smali_classes10/` — Disassembled Smali
  sources for `classes.dex` and `classes10.dex`.
- `app/src/main/res/` & `app/src/main/AndroidManifest.xml` — Full decoded Android
  resources (6,045 files) and manifest.
- `app/src/test/java/com/community/oneroon/MovieBoxDecompileTest.java` — JUnit 4
  test suite exercising the recompiled MovieBox classes.
- `keystore/damjay_debug.keystore` & `gradle.properties` — Stable signing key
  (`O=Photo Triage, CN=Photo Triage Stable Key`, alias `photo-triage`).
- `toolchain/` — SDK-less Android toolchain bootstrap (`setup.sh`), DEX-to-JVM
  classpath stub generator (`make_dex_stubs.py`), API-34 Apktool framework patcher
  (`patch_framework.py`), and static APK verifier (`verify_apk.py`).
- `build.sh` — End-to-end build script (`./build.sh`, `./build.sh test`, `./build.sh clean`).
- `publish-apk.sh` — Publishes **only the debug APK** (`MovieBox-debug.apk`) and
  `README.md` to the single-commit orphan `apk` branch via `git hash-object`,
  `git mktree`, and `git commit-tree`.

## Standing Rules

1. **Keep vendor caches in `/tmp`:** Never vendor the ~120 MB JRE/JAR toolchain inside
   the repository working tree; `build.sh` uses `/tmp/ghosthand-tools/vendor` and
   `/tmp/moviebox-build`.
2. **Debug APK only on the `apk` branch:** `publish-apk.sh` publishes only the signed
   debug APK (`MovieBox-debug.apk`) and `README.md` as a single parentless commit on
   the `apk` branch — never include a release APK.
