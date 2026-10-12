# MovieBox - build artifact (generated, do not edit)

This branch exists only to hand out one APK. It is **replaced on every publish**, so
it always has exactly **one commit** and exactly **one file**. That is deliberate:
build output must not accumulate in the source history, or every clone would drag
along every APK ever built.

| File | Size | Package | versionCode | SHA-256 |
|---|---|---|---|---|
| `MovieBox-debug.apk` | 58M | `com.community.oneroon` | `50020121` (`4.0.20.0813.05`) | `b0aaab5b1020b2b009ee9ee212ffa963fdc2ef478a10f2040ee20d0642c31448` |

**This is a debug build.** `android:debuggable="true"`. The rebuild renames nothing and
removes nothing, so a stack trace names the classes the app actually ships with - which
are obfuscated by their authors, because that is how the original arrives here.

Signed with GhostHand's stable key (`keystore/damjay_debug.keystore`,
`O=Photo Triage, CN=Photo Triage Stable Key`), so a new build **installs straight over
the previous one** - no uninstalling, no lost settings.

It will \*not\* install over a copy of `MovieBox_signed2.apk`, and that is worth knowing
before you try: the APK you were given is signed with the generic Android **debug** key
(`EMAILADDRESS=android@android.com, CN=Android, O=Android`, SHA-1
`61:ED:37:7E…`), i.e. it is itself a re-signed build, not a vendor release. Different
signature, so Android will demand `adb uninstall` first. Your save data is then gone
unless the app keeps it in shared storage.

## Install

```bash
git fetch origin apk
git show FETCH_HEAD:MovieBox-debug.apk > MovieBox-debug.apk
adb install -r MovieBox-debug.apk
```

Signed with the same stable key as every other build here (GhostHand's
`keystore/damjay_debug.keystore`), so a new build **installs straight over the
previous one** - no uninstalling, no lost settings. It will \*not\* install over a copy
of the original `MovieBox_signed2.apk`, which carries a different signature.

## What it is

MovieBox (`com.community.oneroon`) decoded with Apktool 3.0.3 and rebuilt from its
own smali. The code and the resource table are rebuilt from the decode; every
resource keeps its original numeric id, so nothing that depends on a resource
lookup shifts underneath the app. It declares Android 23+ (targets 35).

Rebuild it yourself:

```bash
bash tools/bootstrap-tools.sh
bash tools/repack-debug.sh MovieBox_signed2.apk MovieBox-debug.apk
bash tools/verify-apk.sh  MovieBox_signed2.apk MovieBox-debug.apk
```

To change behaviour, decode once, edit smali, and build from that tree:

```bash
bash tools/apktool-decode.sh MovieBox_signed2.apk tree
$EDITOR tree/smali_classes*/com/transsion/.../Something.smali
bash tools/repack-debug.sh MovieBox_signed2.apk MovieBox-debug.apk --tree tree
```

| | |
|---|---|
| Built | 2026-10-12 12:51 UTC |
| Source | `7279ab43a` on `arena/50a03ac3-moviebox` - Publish the APK, and record what the box cannot do |
| Size | 58M (60434573 bytes) |
| Signer | O=Photo Triage, CN=Photo Triage Stable Key |
| Cert SHA-256 | `805895fcaf1b3b3a20cd9d249e90a6331425e0e98c2d4a1683a0bbd06188cfc2` |
