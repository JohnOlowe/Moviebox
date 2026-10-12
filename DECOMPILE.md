# MovieBox - decompiled

`MovieBox_signed2.apk` in this repository, taken apart with the reverse-engineering
toolchain from **GhostHand** (`arena/01a0d3a8-ghosthand`, commit `6301473`, "Add
ephemeral JADX, Apktool, and CFR workflow"). That branch's `REVERSE-TOOLS.md` is the
source of every version pin used below.

The decompiled trees are **not committed** - see "Why the output is not in Git".

| | |
|---|---|
| APK | `MovieBox_signed2.apk`, 59,235,513 bytes |
| SHA-256 | `2896927664834c947b7973966eda65d310829aecfb72df4c4f9148f3f1b3c0cb` |
| Package | `com.community.oneroon` |
| Version | versionCode `50020121`, versionName `4.0.20.0813.05` |
| SDK | minSdk 23, targetSdk 35, compileSdk 35 |
| Bytecode | 10 dex files (`classes.dex` .. `classes10.dex`), dex format `035`, **62,068 classes** |

## What is in each folder

| Folder | Tool | What it holds |
|---|---|---|
| `decompiled/jadx` | **JADX 1.1.0** | Java/Kotlin sources for the first-party packages, plus the decoded `AndroidManifest.xml` and `res/` (XML/text resources only) |
| `decompiled/cfr` | **CFR 0.152** | Java sources for the same first-party packages, decompiled from JVM bytecode produced by Enjarify |
| `decompiled/apktool` | **Apktool 3.0.3** | 14,486 `.smali` files - the editable form of the same first-party classes - plus the decoded manifest and text resources |

Only the apktool tree rebuilds into a working APK; that is what
`tools/repack-debug.sh` uses. The JADX and CFR trees are for reading.

## Tools, and where each came from

Every tool was fetched or built into a throwaway directory outside this repository
(`/tmp/gh-tools`), following GhostHand's `toolchain/setup.sh` and
`toolchain/reverse-tools.sh`, so nothing here is vendored or committed.

| Tool | Version | Origin |
|---|---|---|
| Java runtime | Temurin JRE 25.0.2 | PyPI `jdk4py`, via `toolchain/setup.sh` |
| ECJ (javac stand-in) | 3.45.0 | npm `@vscjava/java-language-server`, via `setup.sh` |
| aapt2 | 2.19-7832930 | PyPI `aapt2`, via `setup.sh` (`dump badging` for the app metadata above) |
| **Apktool** | **3.0.3** | `JohnOlowe/BuildTools` (`apktool_3.0.3.jar`); ships its own aapt2 |
| **android.jar** | **API 35** | `JohnOlowe/BuildTools` (`android-35.jar`) - Apktool's framework, so `android:*` resolves |
| **JADX** | **1.5.6** | `JohnOlowe/BuildTools` (`jadx-1.5.6.zip`); the tree above is still 1.1.0 output - see the note below |
| **apksigner** | 0.9 | bundled by `toolchain/setup.sh` |
| JADX (fallback) | 1.1.0 | npm `@mishguru/jadx-node` 3.1.0 tarball, SHA-512 `sha512-Q3/hsNEE…` verified |
| Apktool (fallback) | 2.4.1 | npm `apktool-jar`, SHA-512 verified by `setup.sh` |
| CFR | 0.152 | upstream tag `0.152`, commit `68477be3`, compiled from source with ECJ |
| Enjarify | master | `github.com/google/enjarify` - the DEX→JVM-bytecode conversion CFR requires |

Apktool 3.0.3 is the difference between a readable decode and a rebuildable one:
2.4.1 bundles a 2019 aapt that cannot link an API-35 app, and without a platform
framework its decode replaces every unresolvable value with an `APKTOOL_DUMMY`
placeholder. With 3.0.3 plus `android-35.jar` installed as the framework, both
problems go away - see [Can it be put back together?](#can-it-be-put-back-together).

Fallbacks are kept so `bootstrap-tools.sh` still works on a machine that cannot
reach `BuildTools`: it prefers those jars and silently falls back to the pinned
npm tarballs otherwise.

## The pipeline

```
MovieBox_signed2.apk
  ├── JADX 1.1.0 ─────────────────────────────► decompiled/jadx
  │     (ran over the whole APK, then pruned to first-party packages)
  ├── Enjarify (dex → .class, 62,068 classes, 0 errors)
  │     └── jar filtered to first-party packages (14,486 classes)
  │           └── CFR 0.152, with the full jar + android.jar on the
  │               classpath for type resolution ──► decompiled/cfr
  └── Apktool 3.0.3, framework = android-35.jar ──► decompiled/apktool
        (62,068 classes of smali; no APKTOOL_DUMMY placeholders)
              │
              └── edit .smali ──► apktool b ──► apkpack.py ──► apksigner
                                  (aapt2 links    (sizes filled   (GhostHand's
                                  19,040 ids)     in, aligned)    stable key)
                                        └────────────────► MovieBox-debug.apk
```

The two upper branches are for reading the app; the Apktool branch is the one you
can change and put back.

CFR reads JVM bytecode, not Dalvik: `REVERSE-TOOLS.md` says exactly that, and
prescribes "a separate DEX-to-JVM-bytecode conversion" first. Enjarify is that
conversion here (no dex2jar package is reachable from this sandbox - it is not on
npm or PyPI, and building it needs Maven).

Reproduce it (this is exactly what `tools/decompile.sh` does):

```bash
bash tools/bootstrap-tools.sh            # toolchain into /tmp/gh-tools
bash tools/decompile.sh MovieBox_signed2.apk decompiled
```

or, spelled out:

```bash
# 1. toolchain (GhostHand @ arena/01a0d3a8-ghosthand)
bash toolchain/setup.sh --vendor /tmp/gh-tools/vendor
curl -o jadx-node.tgz https://registry.npmjs.org/@mishguru/jadx-node/-/jadx-node-3.1.0.tgz
tar xzf jadx-node.tgz --strip-components=2 package/resources/jadx-1.1.0
git clone --depth 1 --branch 0.152 https://github.com/leibnitz27/cfr.git   # then build with ECJ
git clone --depth 1 https://github.com/google/enjarify.git

# 2. JADX over the whole APK, then keep the first-party packages
JADX_OPTS="-Xmx1800m" jadx -j 2 -d /tmp/jadx-full MovieBox_signed2.apk
cp -a /tmp/jadx-full/sources/com/transsion  decompiled/jadx/sources/com/
cp -a /tmp/jadx-full/sources/com/transsnet  decompiled/jadx/sources/com/
cp -a /tmp/jadx-full/sources/X              decompiled/jadx/sources/

# 3. dex -> class -> CFR
python3 -O -m enjarify.main MovieBox_signed2.apk -o full.jar -f
# filter full.jar to com/transsion/, com/transsnet/, com/community/oneroon/, X/
java -jar cfr-0.152.jar app-only.jar --outputdir decompiled/cfr \
      --extraclasspath "full.jar:android.jar"
```

## What "first-party" means here

Decompiling produces code for the app *and* for every SDK bundled into it. The APK
carries ~62k classes; roughly a quarter is MovieBox itself. These packages were kept:

| Package | Classes | What it is |
|---|---:|---|
| `com.transsion.*` | 12,720 | the app: `home`, `moviedetail`, `videodetail`, `postdetail`, `member`, `room`, `publish`, `baselib`, … |
| `com.transsnet.*` | 1,658 | `downloader` and friends - Transsnet is Transsion's internet arm |
| `com.community.oneroon.*` | 1 | the application id's own `R` class |
| `X.*` | 108 | obfuscated, but it is the only code that calls this APK's `com.GETMODPC` native bridge (`libGETMODPC.so`) - first-party to *this* build |

Everything else was decompiled and then dropped: `androidx`, `com.google`, `kotlin`,
`kotlinx`, `com.bytedance`, `com.mbridge`, `com.vungle`, `com.amazonaws`, `com.aliyun`,
`okhttp3`, `retrofit2`, `org.mvel2`, and so on - plus the obfuscated single- and
double-letter packages (`y1`, `i10`, `z4`, `h10`, `g10`, `com.tn`, `com.bykv`, …),
which are obfuscated SDK code rather than app code. Say the word if you want any of
them back: re-running JADX over the whole APK takes about three minutes.

## The output *is* in Git

All three trees are committed to this branch - ~196 MB across ~29k files. That is a lot
for a repository, and it is deliberate: the sandbox this was produced in is
expendable, so anything worth keeping has to be pushed rather than left on disk. It
is also cheap to redo from the scripts when you would rather not carry it.

What the repository stores is therefore:

| Committed | Why |
|---|---|
| `decompiled/jadx`, `decompiled/cfr` | the decompiled source itself |
| `decompiled/apktool` | the smali - the only one of the three you can edit and put back |
| `tools/bootstrap-tools.sh` | rebuilds the toolchain on an empty machine |
| `tools/decompile.sh` | regenerates both Java trees from the APK in one command |
| `tools/apktool-decode.sh` | regenerates the smali tree |
| `tools/apktool-slice.sh` | turns that tree into the readable, package-keyed slice above |
| `tools/smali-to-dex.sh`, `tools/SmaliToDex.java` | assembles edited smali back into dex (dex only) |
| `tools/repack-debug.sh` | the whole rebuild: decode, debuggable, build, align, sign |
| `tools/apkpack.py` | rewrites the built container so apksigner accepts it, 4-byte aligned |
| `tools/verify-apk.sh` | proves the rebuild is the same app: dex, resource ids, container, signature |
| `tools/publish-apk.sh` | publishes the debug APK to the single-commit `apk` branch |
| `tools/dexscan.py` | decides what counts as first-party in a new APK |
| `tools/keystore/damjay_debug.keystore` | the signing key, so publishing never needs the network |
| `DECOMPILE.md` | this file: versions, provenance, caveats |

Nothing binary from the toolchain is committed - no JRE, no jars, no npm tarballs.
Timing from an empty machine: ~5 min to bootstrap, ~3 min for JADX, ~15 min for
Enjarify + CFR, ~2.5 min to decode + rebuild + sign the APK.

## Caveats worth knowing

* **JADX 1.1.0 is from 2020.** GhostHand's `REVERSE-TOOLS.md` is explicit that the
  npm-pinned build is old and that the current upstream release cannot be fetched
  here. It handled this APK's dex `035` fine and produced clean, readable Kotlin/Java,
  but the full run logged 125 code-generation errors, nearly all inside obfuscated
  `kotlinx.coroutines` bytecode. Those classes are in excluded packages anyway.
* **JADX 1.5.6 cannot finish this APK in a 4 GB sandbox.** Three attempts, all on
  the same box: `-j 2 -Xmx1800m` stopped early at 60%; `-j 1 -Xmx2400m` crawled (six
  classes in three minutes at 190% CPU - GC thrash) and was stopped at 75%;
  `-j 1 -Xmx3000m --no-res` was OOM-killed at 79% (`exit 137`). JADX 1.1.0
  completes the same APK in about three minutes, which is why the committed tree is
  its output - and why that tree still reports ~125 codegen errors where 1.5.6
  reports 16. On a machine with more RAM:
  `bash tools/decompile.sh MovieBox_signed2.apk decompiled --jadx-only`
  (it picks 1.5.6 up automatically). The smali tree is the one to read a class
  against anyway, since it is exactly what the app runs.
* **CFR does not read dex.** Its view of the code is whatever Enjarify produced.
  Framework classes are not inside the APK, so `android.jar` (API 34) and the
  unfiltered jar were both put on CFR's classpath - with those, the final run reports
  no unresolved types at all.
* **Neither tool recovers the original source.** Names, comments, formatting and
  Kotlin structure are reconstructions. Anything you plan to act on should be read
  against `decompiled/apktool`, which is the exact code the app runs.

## Can it be put back together?

Yes - and it has been, end to end. `tools/repack-debug.sh` decodes, sets
`android:debuggable="true"`, rebuilds, realigns and signs MovieBox in about two
minutes, and `tools/verify-apk.sh` then checks the result against the original.

**Code.** Apktool's assembler turns all 62,068 decoded classes back into ten dex
files. Compared with the original, every class set and every method count matches
exactly - 62,068 classes, 383,946 methods - and the rebuilt dexes are *smaller*
(smali 3.0.9 packs better; `classes7.dex` 13.78 MB → 10.33 MB), not lossy.

**Resources.** They relink, which is the thing Apktool 2.4.1 could not do. With
3.0.3 and `android-35.jar` installed as the framework, `aapt2` resolves `lStar`,
Material 3's dynamic colour palette and the private `android:color/*` references,
and the decode contains no `APKTOOL_DUMMY` placeholders at all. The rebuilt
`resources.arsc` holds the same **19,040** resource entries with the **same
numeric id for every single one** - which matters, because the code refers to
resources by id, not by name.

**The container.** Apktool streams its zip entries with data descriptors and no
alignment; `apksigner` rejects that outright ("Malformed ZIP entry").
`tools/apkpack.py` rewrites the container with the sizes filled in and every
stored entry on a 4-byte boundary - 1,997 of them, the same alignment discipline
the original APK has.

**The signature.** apksigner 0.9, with GhostHand's stable key
(`O=Photo Triage, CN=Photo Triage Stable Key`), v1 **and** v2 - v1 is not optional
at minSdk 23, because API 23 has never heard of a v2 signature block. Verified with
`apksigner verify`.

**And the point of all of it.** Editing smali and rebuilding works. One class was
changed - `com.transsion.api.gateway.receiver.a`, a `BroadcastReceiver`, from
`android.net.conn.CONNECTIVITY_CHANGE` to `android.intent.action.SCREEN_ON` - the
APK was rebuilt and signed, and decoding that APK again shows exactly the edited
instruction and nothing else in the class:

```
29c29
<     const-string p2, "android.net.conn.CONNECTIVITY_CHANGE"
---
>     const-string p2, "android.intent.action.SCREEN_ON"
```

A receiver that no longer fires on connectivity changes is a behaviour change you
can see from outside the app. `tools/verify-apk.sh` reports every other check
untouched.

### Reproducing it

```bash
bash tools/bootstrap-tools.sh                                   # toolchain
bash tools/repack-debug.sh MovieBox_signed2.apk MovieBox-debug.apk
bash tools/verify-apk.sh  MovieBox_signed2.apk MovieBox-debug.apk
```

To change behaviour first, keep the decoded tree around and edit it:

```bash
bash tools/apktool-decode.sh MovieBox_signed2.apk tree     # once
$EDITOR tree/smali*/com/transsion/.../Something.smali
bash tools/repack-debug.sh MovieBox_signed2.apk out.apk --tree tree
```

The scripts use Apktool 3 when `bootstrap-tools.sh` could fetch it and fall back
to the pinned 2.4.1 otherwise; only the 3.x path can rebuild resources.

## Where the APK lives

The debug APK is published to its **own branch, `apk`** - never to this one. The
build is ~58 MB and changes on every build, and binary blobs do not delta-compress
the way source does: committing it here would add a new blob to history per build,
so every clone would drag along every APK ever made.

So `tools/publish-apk.sh` writes the branch with git plumbing and no checkout -
`hash-object -w` for the APK and README, `mktree` for the tree, `commit-tree`
**with no parent**, then `push --force`:

```
apk:                 *            <- always exactly one commit, one APK
arena/...-moviebox:  *---*---*---*  <- source history, never a binary
```

Every publish replaces the previous commit, so the branch is always exactly one
commit deep and holds one file. To install:

```bash
git fetch origin apk
git show FETCH_HEAD:MovieBox-debug.apk > MovieBox-debug.apk
adb install -r MovieBox-debug.apk
```

**About the APK you were given.** `MovieBox_signed2.apk` is signed with the generic
Android **debug** key (`EMAILADDRESS=android@android.com, CN=Android, O=Android`,
SHA-1 `61:ED:37:7E…`) - so it is not a vendor release but a re-signed build, which is
also why it is already `android:debuggable`. The published APK uses GhostHand's key
instead, so Android treats it as a different app identity: installing over the
original needs `adb uninstall` first.

**Debug builds only.** The script refuses to publish anything whose manifest does
not say `android:debuggable="true"`, or that does not verify - both checked against
a real APK, not assumed. A release APK is never published from here.

## Still to do

* Nothing outstanding. The three trees are committed, the rebuild is scripted and
  verified, and the APK is published to `apk`.
