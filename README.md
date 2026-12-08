# MovieBox — source and signed debug builds

Recompilable Android source for `com.community.oneroon`, version
`4.0.20.0813.05` (`50020121`), with an SDK-less build pipeline and stable signing key.

## Source history, historyless built APK

Source changes are committed normally. The latest `MovieBox-debug.apk` is published
only in a replaceable **`[apk-publish]` tip commit**, whose parent is the latest source
commit. Publishing again replaces that artifact tip instead of chaining APK builds
into source history. The publisher leaves the local working branch at its source commit.

This concerns **Git history for the built APK**. It does not strip MovieBox's
historical download records or remove the history-recovery feature from the app.
The original `MovieBox_signed2.apk` remains available from the immutable initial
import commit as a build input; it is not a history of rebuilt debug APKs.

Always commit completed source changes and push the working branch to GitHub.
Never add APKs to source commits or make source commits on top of an artifact tip.
In a branch-fixed session, publish only to that session's branch.

## Build and publish

```bash
bash build.sh test                 # Java, SQLite, and publication regressions
python3 toolchain/test_publish_apk.py  # isolated Git publication regressions
bash build.sh                      # compile, test, package, sign, verify
bash publish-apk.sh                # publish on the current branch after committing source
```

The publisher requires committed source, rejects old built-APK history and unrelated
remote changes, and uses an explicit force-with-lease to replace only the expected tip.
The remote has one latest built-APK commit and retains the source commits beneath it.

## Download and install

For this session's build:

```bash
git fetch origin arena/5479d2d6-moviebox
git show FETCH_HEAD:MovieBox-debug.apk > MovieBox-debug.apk
adb install -r MovieBox-debug.apk
```

Install over the existing app; do not uninstall or clear data. The signing certificate
is unchanged:

```text
805895fcaf1b3b3a20cd9d249e90a6331425e0e98c2d4a1683a0bbd06188cfc2
```

The generated README at the published tip records the exact APK SHA-256 and source revision.

## History recovery update

**Current diagnosis lives in [`FINDINGS.md`](FINDINGS.md).** It is the evidence ledger: the
measured API surface, what the play/resource routes actually return, the device-DB facts, and
every theory that has been disproved. The per-topic files below are historical records of what
was done at each stage; where they disagree with `FINDINGS.md`, `FINDINGS.md` wins.

See [`HISTORY_RECOVERY.md`](HISTORY_RECOVERY.md) for the history implementation and
on-device acceptance checklist. See [`CRASH_FIX.md`](CRASH_FIX.md) for the play-info
recursion fix from `moviebox_log2.txt`. See [`DOWNLOAD_FIX.md`](DOWNLOAD_FIX.md) for
quality-popup metadata and the empty/one-byte download fix, including decoded MP4
regression outputs. See [`MATCHER_FIX.md`](MATCHER_FIX.md) for faster cached matching
and the loaded 480P/720P chooser fix for Measure of Revenge, plus restored native
search, asynchronous local-history readiness, continuous scrolling, and splash timer
cleanup. Verification in Unverified now immediately refreshes and opens the next
matching unverified row, including while the browser is collapsed. The suite now runs
**134 Java checks** (plus the Python SQL/publish/DEX suites), including constrained-heap
reload/transfer stress, the one-quality
catalog-size regression, and real native-DEX rewrite checks, plus verification
navigation, native search/cancellation/cache behavior, readiness, real HTTP/MP4
transfers, native API/probe bytecode, SQLite, and APK publication. It includes:

- Quality-specific native resource identities for verified history.
- Actual per-episode catalog sizes and highest available series quality.
- Exact-match filters and conservative, cancellable bulk verification.
- Preservation of existing files, active tasks, manual choices, and other qualities.

See [`MEMORY_FIX.md`](MEMORY_FIX.md) for the BuildTools crash-log investigation and
memory repair: completion-based native reload coalescing, weak UI ownership, and a
global DASH prefetch budget. Verify-and-continue remains immediate.

The split backup was diagnostic reference only, not an import into the app.
Android playback and missing-file dialog behavior still need on-device validation.

See [`AGENTS.md`](AGENTS.md) and [`REVERSE-TOOLS.md`](REVERSE-TOOLS.md) for the development workflow.
