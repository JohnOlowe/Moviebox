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
| `decompiled/apktool` | **Apktool 2.4.1** | 14,486 `.smali` files - the editable form of the same first-party classes - plus the decoded manifest and text resources |

## Tools, and where each came from

Every tool was fetched or built into a throwaway directory outside this repository
(`/tmp/gh-tools`), following GhostHand's `toolchain/setup.sh` and
`toolchain/reverse-tools.sh`, so nothing here is vendored or committed.

| Tool | Version | Origin |
|---|---|---|
| Java runtime | Temurin JRE 25.0.2 | PyPI `jdk4py`, via `toolchain/setup.sh` |
| ECJ (javac stand-in) | 3.45.0 | npm `@vscjava/java-language-server`, via `setup.sh` |
| aapt2 | 2.19-7832930 | PyPI `aapt2`, via `setup.sh` (`dump badging` for the app metadata above) |
| Apktool | 2.4.1 | npm `apktool-jar`, SHA-512 verified by `setup.sh` |
| JADX | 1.1.0 | npm `@mishguru/jadx-node` 3.1.0 tarball, SHA-512 `sha512-Q3/hsNEE…` verified |
| CFR | 0.152 | upstream tag `0.152`, commit `68477be3`, compiled from source with ECJ |
| Enjarify | master | `github.com/google/enjarify` - the DEX→JVM-bytecode conversion CFR requires |

## The pipeline

```
MovieBox_signed2.apk
  ├── JADX 1.1.0 ─────────────────────────────► decompiled/jadx
  │     (ran over the whole APK, then pruned to first-party packages)
  └── Enjarify (dex → .class, 62,068 classes, 0 errors)
        └── jar filtered to first-party packages (14,486 classes)
              └── CFR 0.152, with the full jar + android.jar on the
                  classpath for type resolution ──► decompiled/cfr
```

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

Both trees are committed to this branch - ~196 MB across ~29k files. That is a lot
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
| `tools/smali-to-dex.sh`, `tools/SmaliToDex.java` | assembles edited smali back into dex |
| `tools/dexscan.py` | decides what counts as first-party in a new APK |
| `tools/keystore/damjay_debug.keystore` | the signing key, so publishing never needs the network |
| `DECOMPILE.md` | this file: versions, provenance, caveats |

Nothing binary from the toolchain is committed - no JRE, no jars, no npm tarballs.
Timing from an empty machine: ~5 min to bootstrap, ~3 min for JADX, ~15 min for
Enjarify + CFR.

## Caveats worth knowing

* **JADX 1.1.0 is from 2020.** GhostHand's `REVERSE-TOOLS.md` is explicit that the
  npm-pinned build is old and that the current upstream release cannot be fetched
  here. It handled this APK's dex `035` fine and produced clean, readable Kotlin/Java,
  but the full run logged 125 code-generation errors, nearly all inside obfuscated
  `kotlinx.coroutines` bytecode. Those classes are in excluded packages anyway.
* **CFR does not read dex.** Its view of the code is whatever Enjarify produced.
  Framework classes are not inside the APK, so `android.jar` (API 34) and the
  unfiltered jar were both put on CFR's classpath - with those, the final run reports
  no unresolved types at all.
* **Neither tool recovers the original source.** Names, comments, formatting and
  Kotlin structure are reconstructions. Anything you plan to act on should be read
  against the smali, which is the step still to come.

## Can it be put back together?

Yes for the code, no for the resources - and it is worth being precise, because the
reason you decompile is to change behaviour.

**Code: proven.** `tools/smali-to-dex.sh` assembles the decoded smali back into all
ten dex files in under two minutes, using Apktool's own assembler
(`brut.androlib.src.SmaliBuilder`). Rebuilt from an *unmodified* decode, every dex
comes back with the same class set and the same method count as the original -
`classes2.dex`, for instance, 1,766 classes and 19,842 methods on both sides - and
at api level 23 the assembler writes dex `035`, the version the APK shipped with.
So the loop is: edit a `.smali`, reassemble, and the change is in the app.

| dex | original | reassembled |
|---|---:|---:|
| classes.dex | 68,720 | 68,724 |
| classes2.dex | 3,937,752 | 4,029,352 |
| classes3.dex | 11,911,348 | 11,912,020 |
| classes4.dex | 13,065,584 | 13,065,996 |
| classes5.dex | 12,487,700 | 12,488,348 |
| classes6.dex | 12,135,560 | 12,136,268 |
| classes7.dex | 13,782,528 | 13,782,620 |
| classes8.dex | 12,390,096 | 12,390,328 |
| classes9.dex | 2,381,312 | 2,428,488 |
| classes10.dex | 5,032 | 4,868 |

**Resources: not with these tools.** Apktool 2.4.1 rebuilds with the aapt that
shipped in 2019, and it cannot link this app: `lStar` (API 31) does not exist in the
framework it carries, and Material 3's dynamic-colour files come back as references
to private framework colours. Worse, the decode itself is lossy for API-35
resources - `res/values-anydpi-v26/mipmaps.xml` is full of `APKTOOL_DUMMY` entries
with the value `false`. Building with `aapt2` instead fails for a related reason
(private/missing `android:color/*` in those reconstructed `values-v31` files), and
even a successful relink would risk shifting resource ids, which the code refers to
by number. Fixing this properly needs a current Apktool plus a real `framework-res.apk`
for the app's API level; neither is reachable from this sandbox.

**So the repack keeps the resources byte-identical** and replaces only the code and
the manifest: reassembled dex + a patched binary `AndroidManifest.xml`
(`android:debuggable="true"`) + the original `resources.arsc`, `res/`, assets and
libs, zipaligned and signed. Every resource id stays where the code expects it, and
behaviour changes - the point of the exercise - work.

## Still to do

* Repack MovieBox as a debug APK: reassemble dex, patch the manifest to
  `android:debuggable="true"`, zipalign, sign with GhostHand's
  `keystore/damjay_debug.keystore` (`arena/01a0d380-ghosthand`), verify.
* Publish it to a single-commit, parentless `apk` branch - no history, debug only,
  no release - the way GhostHand's `publish-apk.sh` does it.
