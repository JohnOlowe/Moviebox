# AGENTS.md — MovieBox Decompilation, Build & Publish Guide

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

1. **Keep vendor caches in `/tmp`:** Never vendor the ~120 MB JRE/JAR toolchain inside
   the repository working tree; `build.sh` uses `/tmp/ghosthand-tools/vendor` and
   `/tmp/moviebox-build`.
2. **Always commit and push completed work:** Commit source changes to the session's
   working branch and push that same branch to GitHub. Do not finish with source changes
   only saved in the workspace. Never switch to or publish another branch in a branch-fixed session.
   **The working branch is `check`, and `main` is off limits by the user's own instruction
   (14 Dec 2026): never merge into `main`, never push to `main`, never open a pull request
   into it - "no matter what". Deliverables go on `check`.**
3. **Never publish an APK to GitHub.** Built APKs stay in the session workspace and are
   handed to the user from there (e.g. `/home/user/MovieBox-debug-fixN.apk`); `.gitignore`
   keeps `*.apk` out of the index. `publish-apk.sh` is retired for this project - do not run
   it, and do not add a new `[apk-publish]` tip. The one artifact commit already in history
   stays where it is, because removing it would require a force push, which rule 4 forbids.
4. **Never force push.** Only fast-forward pushes to the working branch. If the remote has
   moved (for example the user pushed new logs), rebase or merge locally first and push the
   result normally. A rejected push is a signal to reconcile, not to override.
   Followed from that: the source of truth for history is whatever is already on the remote.
5. **Stay inside the 128 MB snapshot budget.** The persisted workspace is capped at ~128 MB.
   Keep the clone, build outputs, vendor caches and old log dumps out of it: build in
   `/tmp/moviebox-build`, run `turn-clean.sh --hard` at the end of a turn, keep at most the
   current APK plus the newest user upload, and delete superseded artifacts.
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

9. **Bound memory work at the real native entry points:** Do not fan out full Downloads
   reloads through both event buses and repeated reflective fragment/ViewModel calls.
   Preserve the completion-based list-load gates and the shared DASH prefetch budget.
   Run the constrained-heap tests and packaged-DEX checks for refresh/transfer changes.
   Keep symbolic native rewrites after fixed-offset patches, preserve unrelated native
   instructions, and never replace memory limits with larger heaps or swallowed OOMs.
