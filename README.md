# MovieBox - debug build artifact & decompiled source

This branch carries the decompiled & recompilable MovieBox source tree alongside the
rebuilt debug APK (`MovieBox-debug.apk`, no release APK).

- **Source & build files** are tracked normally in Git commits.
- **APK files (`*.apk`)** are ignored in `.gitignore` and never tracked in source commits;
  `publish-apk.sh` attaches `MovieBox-debug.apk` only to the replaceable tip publish commit so
  binary APK blobs never accumulate in commit history.

| File | Size | Package | Version | Runs on | What it is | SHA-256 |
|---|---|---|---|---|---|---|
| `MovieBox-debug.apk` | 58M | `com.community.oneroon` | `4.0.20.0813.05` (`50020121`) | Android 23+ | **debug**, rebuilt from decompiled source, 10 dex files | `cc0e405b03eadcce847bdccc44ec86e46938bd7af12098e033bc0de4eb2b2f3c` |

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
| Built | 2026-12-05 20:14 UTC |
| Source | `9a92de3c5` - Recognise the anti-mod notice hash and stop silent 0-byte episode routing |
| Signer | O=Photo Triage, CN=Photo Triage Stable Key |
