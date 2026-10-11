# damjay_debug.keystore

Copied from GhostHand, branch `arena/01a0d380-ghosthand` (commit `b1511d9`), path
`keystore/damjay_debug.keystore`. GhostHand commits the same file to its source
branch, and its `apk` branch README states the rule this key exists to satisfy:

> Every build is signed with the same key (`keystore/damjay_debug.keystore`), so a
> new APK installs straight over the previous one - no uninstalling, no lost settings.

Signer: `O=Photo Triage, CN=Photo Triage Stable Key`.

It is used here for the same reason - so that successive debug builds of MovieBox
install over each other. Note the consequence: an APK signed with this key is a
*different* signature from the one `MovieBox_signed2.apk` already carries, so it
will not install over a copy of the original app. It installs over earlier builds
published from here.

`tools/bootstrap-tools.sh` re-fetches this file from GhostHand if the scratch
directory is gone; the copy here just means the signing step never depends on the
network.
