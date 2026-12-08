# AGENTS.md — MovieBox Decompilation, Build & Publish Guide

> **Read [`FINDINGS.md`](FINDINGS.md) first.** It is the evidence ledger: what has been
> measured, what was ruled out and why, the device-DB cheat-sheet, the log vocabulary, the
> live-API client, and the build/publish traps. This file is the rulebook; that one is the map.

## Overview

This repository contains the decompiled source code, resources, manifest, SDK-less
build pipeline, unit tests, signing keystore, and replaceable-tip APK publisher for
**MovieBox** (`com.community.oneroon`, v4.0.20.0813.05, `versionCode=50020121`),
built using the toolchain from [`JohnOlowe/GhostHand`](https://github.com/JohnOlowe/GhostHand).

## Key Directories & Files

- `app/src/main/java/` — Recompilable application source and the `hx` integration
  helpers. The original modules and subsequent patches compile through `ecj.jar`
  and `d8.jar` against the original APK's API definitions.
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
- `publish-apk.sh` — By default preserves source history on the current branch and adds
  `MovieBox-debug.apk` plus a generated `README.md` in one replaceable `[apk-publish]`
  tip commit. The script keeps the local branch at its pure-source commit. A legacy
  explicit orphan mode also exists; it is not the default workflow.

## Standing Rules

0. **Branch, push and artifact rules (set by the user 2026-12-06):**
   - Work on **`box`**. Do **not** write to `dev` any more.
   - **No force-push.** Plain fast-forward pushes only.
   - **Never push the APK.** Build it to `output/MovieBox-debug.apk` in the workspace
     (`/home/user/output/`) and stop there. Do not run `publish-apk.sh`, do not create
     `[apk-publish]` tips, do not commit `*.apk`.
   - The earlier `publish-apk.sh` workflow described below is **historical**; it applies only to
     branches already published that way.


1. **Keep vendor caches in `/tmp`:** Never vendor the ~120 MB JRE/JAR toolchain inside
   the repository working tree; `build.sh` uses `/tmp/ghosthand-tools/vendor` and
   `/tmp/moviebox-build`.
2. **Always commit and push completed work:** Commit source changes to the session's
   working branch and push that same branch to GitHub. Do not finish with source changes
   only saved in the workspace. Never switch to or publish another branch in a branch-fixed session.
3. **Source has history; built APKs do not:** Keep `*.apk` out of source commits. Use the
   default `publish-apk.sh` workflow on the current branch: the built debug APK and its
   generated README live only in the replaceable `[apk-publish]` tip. Do not commit new
   source work on top of that synthetic tip; use its source parent. Never publish a release APK.
   "Historyless APK" refers to Git artifact history, not the app's download-history feature.
4. **Safe publication:** Commit before building/publishing. The publisher rejects dirty
   source, retained built-APK ancestry, and unrelated remote changes; tip replacement uses
   an explicit force-with-lease. Verify the remote parent is the intended source commit and
   only the latest `MovieBox-debug.apk` appears in that branch's artifact history.
5. **Keep diagnostics intact:** Rewriting an obsolete synthetic artifact commit must not
   discard source or backup changes. The original upstream branches must not be changed.
6. **Act on new issue uploads:** When the user points to new GitHub pushes containing
   crash logs, screenshots, reports, or other diagnostic material, pull and inspect them,
   then fix the indicated actionable problems without asking for a separate confirmation.
   Preserve the original uploads, add regression coverage, test, commit, push, and publish
   the repaired APK using this workflow. Ask only when the intended change is genuinely
   ambiguous; do not make unrelated changes. This is not a background GitHub watcher.
7. **Test download bytes, not only labels:** For playback/download changes, run the
   real HTTP/MP4 fixture suite as well as existing tests. Check parent/query quality
   inheritance, per-file sizes, complete GET bodies, explicit HEAD probes, and resume
   ranges. A one-byte partial probe is never evidence of a one-byte movie. Never
   silently substitute another episode or a lower-quality notice clip.
8. **Reuse matcher evidence without guessing:** Keep displayed catalog quality choices
   as structured data and reuse them for selection. Do not infer historical qualities
   from a grouped file count or total size. Bound/cache/coalesce foreground catalog work,
   cancel stale searches, and keep image work off the save queue. A fast suggestion cache
   is not exhaustive unique-exact-match proof.

10. **Never leave a zero unexplained:** when a size, duration or count cannot be learned,
    record *why* in one field-log line and keep the identity you do have. A file the catalog
    named with an unknown byte count is not the same as a missing file — see the `size: 0`
    vs. no-`size`-key rule in `FINDINGS.md` §5.2. Do not certify an unsized file as complete.
11. **Budget probes by work, not by a flat ceiling:** remote size probes run through a bounded
    pool; the deadline is `ceil(items/pool) × timeout`, retried once. A flat deadline starves the
    tail of a long list. This is a robustness rule, **not** a diagnosis: the flat deadline was
    never proven to be the cause of a given "0.0B" row, and it cannot matter on the
    `path=placeholder` branch where the whole list resolves in ~200 ms. Log `path=` and `cause=`
    and let the field log decide.

9. **Bound memory work at the real native entry points:** Do not fan out full Downloads
   reloads through both event buses and repeated reflective fragment/ViewModel calls.
   Preserve the completion-based list-load gates and the shared DASH prefetch budget.
   Run the constrained-heap tests and packaged-DEX checks for refresh/transfer changes.
   Keep symbolic native rewrites after fixed-offset patches, preserve unrelated native
   instructions, and never replace memory limits with larger heaps or swallowed OOMs.
