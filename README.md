# MovieBox - debug build artifact & decompiled source

This branch carries the decompiled & recompilable MovieBox source tree alongside the
rebuilt debug APK (`MovieBox-debug.apk`, no release APK).

- **Source & build files** are tracked normally in Git commits.
- **APK files (`*.apk`)** are ignored in `.gitignore` and never tracked in source commits;
  `publish-apk.sh` attaches `MovieBox-debug.apk` only to the replaceable tip publish commit so
  binary APK blobs never accumulate in commit history.

| File | Size | Package | Version | Runs on | What it is | SHA-256 |
|---|---|---|---|---|---|---|
| `MovieBox-debug.apk` | 58M | `com.community.oneroon` | `4.0.20.0813.05` (`50020121`) | Android 23+ | **debug**, rebuilt from decompiled source, 10 dex files | `4d3008911a8062a76e2f773414f4473ca8f433dbe9815aba2ea88c8e993387fc` |

## Install

```bash
git fetch origin dev
git show FETCH_HEAD:MovieBox-debug.apk > MovieBox-debug.apk

adb install -r MovieBox-debug.apk
```

Every build is signed with the same key (`keystore/damjay_debug.keystore`, SHA-256
`805895fcaf1b3b3a20cd9d249e90a6331425e0e98c2d4a1683a0bbd06188cfc2`), so a new debug APK installs straight over the previous one without
uninstalling or losing app data.

## Build it yourself

```bash
bash build.sh                  # compile source, run tests, and build the signed debug APK
bash build.sh --publish        # build debug APK and publish to this branch
```

| | |
|---|---|
| Built | 2026-12-06 22:01 UTC |
| Source | `7558318` - Cap the size probe at 6s and label notice rows honestly |
| Signer | O=Photo Triage, CN=Photo Triage Stable Key |
