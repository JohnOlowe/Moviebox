# Mod build decompile/decrypt report — `MovieBox_v4.0.04.1127.03_main_HD_Playback_Region_Fixed_v3.apk`

Date: 2026-12-15 · Source: `JohnOlowe/BuildTools` (blob sha1 verified against GitHub: MATCH) ·
Size 86,507,955 B · Working branch: `check`.

## 1. What the APK is

| Property | Value |
|---|---|
| Entries | 6,520 |
| DEX | single `classes.dex`, **81,251,736 B**, magic `dex\n037\0` |
| Front-dex content | **shell only**: `com.SecShell.SecShell.*` + androidx/kotlin/com.alibaba/com.google — 1,197 classes, 12,608 strings, 11,534 methods. **No application classes.** |
| Real app class | `com.coocoo.CooCooAppShell` (from `H.APPNAME`), package `com.community.oneroom` |
| Application / factory | `com.SecShell.SecShell.AW` / `com.SecShell.SecShell.AP` (manifest) |
| Native | 74 `.so` incl. `libSecShell.so` (1,204,237 B arm64) + `libSecShell-x86.so` |
| Packer | **SecShell — Bangcle/SecNeo 2nd generation** (confirmed by class names, JNI layout, `assets/meta-data/manifest.mf`, and public packer analyses) |

## 2. Protection components found

1. **`classes.dex` tail = `dexdata0` container.** The dex header declares `data_size=1,559,528`
   (data section ends at file offset 1,867,128), so **79,384,608 B of trailing payload** sits after
   the legitimate dex content. It starts with a 24-byte container header:
   `u32 1 | u32 0x04bb5014 | u32 8 | "dexdata0" | u32 0x04bb5000 | …`
   (the two sizes ≈ 79,386,624 B ≈ size of a full fat dex).
2. **`assets/meta-data/manifest.mf`** — 127,355-char single line of Base64 with `=`/`==` used as
   segment delimiters (the documented SecShell payload/manifest carrier). First segment decodes to
   a record containing `…AndroidManifest.xml`.
3. **`assets/meta-data/rsa.pub`** — RSA 1024-bit modulus (`N=C4129A95…DC81DF`, `E=010001`);
   **`assets/meta-data/rsa.sig`** — 256-byte signature as hex ASCII.
4. **Three encrypted assets** (entropy 8.00, no recognizable magic):
   `assets/Mrqg2Xo` 96,752 B · `assets/MsczWrw` 282,384 B · `assets/WjGv5P1Vp` 202,960 B.
   Plus `assets/dic` (4,016 B, entropy 5.46, charset-like table).
5. **`libSecShell.so`** — native decryptor/unpacker:
   - JNI symbols obfuscated as MD5-hex names: `p9F269E983138D1C2D1D81D08575C3A31(Art50DexFile*,…)`,
     `p7C9D381A…`, `p2B987800…` (in-memory dex installers).
   - Key-ish strings: `string_key`, `mthfilekey`, `mthkey.sig`, `nthfilekey`, `nthkey.sig`,
     `g_rkeyumFile0001`, `assetsCacheDir`, `multidex_jar_allpath_art`, `find_dexfile`.
   - Public analyses (awakewiki, Fortinet Rootnik write-up, APKiD rules) describe SecShell as:
     aPLib-compressed self-packed native code, **dual RC4/SM4** payload cipher, key derived from
     runtime data (cert/package) via JNI, control-flow-flattened key derivation; standard
     extraction = Frida memory dump (or DT_INIT emulation of the .so).

## 3. The `dexdata0` tail — structure (this is the payload that matters)

Not wholesale ciphertext: overall entropy **6.29**, ~20 % zero bytes, index-of-coincidence above
uniform. Regions identified:

- **Plaintext dex string data** — standard `uleb128 length + mutf8 + NUL`, sorted as in a dex
  string table. Verified samples are the *real application's* log/exception strings, e.g.
  `--> checkMemberRights() ---> getOrElse() --> it = `, `--> download() --> downloadInfo = `,
  `getLotteryUserInfoEntity()`, okhttp `(duplex request body omitted)`, kotlin
  `(Kotlin reflection is not available)`, androidx `new app locale =`.
- **u32 offset tables** (e.g. at tail+16 MiB: values 0x003c0000–0x003e0000 range, pairs of
  offset-like and small values) — consistent with dex id tables of a ~79 MB fat dex.
- **Low-entropy clusters** (min entropy 2.2–2.5) repeating roughly every 9.2–10.4 MB —
  chunk/table structure, with a distinctive byte alphabet {0f,1e,2d,3c,4b,5a…} (nibbles summing
  to 15) and repeated records like `00 01 02 00 00 0e 3c 0f 0f`.
- False positives ruled out: embedded zip/gzip/png/elf/second-dex magic hits are string-table
  content (`OggSeeker`, `APPLICATION_CEA708`, `Landroidx/sqlite/…`) or chance — no real embedded
  archives, no CAFEBABE, no ustar tar, no second dex.

**Working hypothesis:** the tail is the original fat dex's data (strings/code/tables) — plaintext
or only lightly transformed — with its header/id section displaced, under a `dexdata0` SecShell
container. Reassembling a valid dex from it would yield the full application.

## 4. What was decompiled

- **jadx 1.5.6 → 532 Java files (7.7 MB)** in scratch (`jadx-out/`): the whole shell
  (`AW` Application, `AP` AppComponentFactory, `H` config + natives, `a` dexElements reflection,
  `b/c` classloader delegation) — scratch deleted at turn end; key excerpts preserved below.
- **apktool 3.0.3 → full manifest + resources** (scratch `apktool-out/`). Manifest confirms
  `android:name="com.SecShell.SecShell.AW"`, `appComponentFactory="com.SecShell.SecShell.AP"`,
  Tinker/Hisavana/Transsion components, meta-data `tran_athena_version 3.1.1.4` etc.

### Key shell excerpts

```java
// H.java — configuration
public static String ACFNAME = "androidx.core.app.CoreComponentFactory";
public static String APPNAME = "com.coocoo.CooCooAppShell";
public static String PKGNAME = "com.community.oneroom";
public static native void attach(Application, Context);   // + b, bb, c, d, e, … natives → libSecShell.so

// AW.java — entry
protected void attachBaseContext(Context context) {
    System.loadLibrary(H.is_x86_byso() ? "SecShell-x86" : "SecShell");
    if (!"".equals(H.APPNAME) && (H.q() == 0 || H.mu() == 0))
        a = (Application) getClassLoader().loadClass(H.APPNAME).newInstance();
    H.attach(a, context);
}
```

## 5. Open path to full decryption

1. Parse `assets/meta-data/manifest.mf` segments (Base64, `=`-delimited) — digests of protected
   entries + payload records.
2. Reconstruct the fat dex from the `dexdata0` tail: locate the string-data chain, recover the
   id tables (u32 regions), rebuild header + `map_list`, verify with dex checksum, feed to jadx.
3. If a region is genuinely RC4/SM4-encrypted: derive the key per the public write-ups
   (cert/package material; `string_key`/`mthfilekey` in the .so) or emulate DT_INIT of
   `libSecShell.so` (aPLib + 4-byte-chunk XOR are documented as offline-defeatable; the DEX key
   derivation is the flattened part).
4. Runtime fallback (needs device/emulator): Frida dexdump / heap scan for dex magic after
   `Application.onCreate`.

## 6. Deep payload analysis — second pass (results)

### 6.1 String data recovered in full
- Contiguous dex string-data chain at **tail+815,537 … 1,685,991** (870,454 B):
  **32,698 records**, 803,123 UTF-16 units. Record length = uleb128 **UTF-16 units**
  (parser gotcha: multi-byte UTF-8 text makes byte-length ≠ unit-length).
- Content: sorted MUTF-8, incl. **6,478 type descriptors** (`L…;`), **273 URL-ish** strings,
  real app log/exception text (`checkMemberRights`, okhttp/kotlin messages, fullwidth CJK).
- **Deliverable:** `/home/user/output/modv3_payload_strings.txt` (all32,698, idx+length+text).

### 6.2 `string_ids` table located; prefix is stream-encrypted
- Gap-sequence match placed the table; **base = tail_pos − orig_off = 4,120**
  (table at orig 1,112 → tail+5,232 … 136,024; string data orig 811,417 → tail 815,537 ✓).
- **Entries 32,490–32,696 (207) are plaintext** at their exact slots (values = R[i]−4,120).
- **Entries 0–32,489 (129,960 B) are transformed**; their plaintext values appear **nowhere**
  in the tail. Known-plaintext keystream test: XOR and ADD keys fully non-constant, byte-level
  uniform, no period ≤128 (max match rate 0.004) → **proper stream/block cipher**
  (consistent with documented SecShell dual RC4/SM4), key not derivable from static data alone.
- **No `dex\n` magic anywhere in the tail** — original header (orig 0…~1,111) is absent from
  its expected slot (tail+4,120 holds unstructured bytes) → header encrypted or stored elsewhere.
- Protection is therefore **partial**: string data + table suffix plaintext; id-table prefix
  (+ likely header/code regions) encrypted.

### 6.3 Low-entropy clusters — open question
- 64 KB window at cluster center (tail+8,203,572): **88 % of bytes are multiples of 15**
  ({0,15,30,45,60} ≈ 97 % of histogram), rest mostly {1,2,3,4,14}; only 15 distinct values.
- Inverse ×239 (mod 256) yields a structured small-integer stream containing `ef`/`ef bc`
  byte runs; raw stream has repeating uleb-like motifs `00 01 02 00 00 0e 3c 0f 0f`.
  Transform **not identified** — candidates: custom compact encoding of class_data/debug/
  annotation data, or a nibble algebra of the repacker. Not XOR/add/periodic.
- Region at tail+276 K (between table end and string data) = **id/code tables**
  (u16 class/proto + u32 name-index shaped records), not strings — an earlier scanner's
  positions there were buggy and are superseded.

### 6.4 What full decryption still needs
1. Cipher key for the `string_ids` prefix (candidates: `assets/meta-data/manifest.mf`
   segments, `string_key`/`mthfilekey` blobs in `libSecShell.so`, cert/package derivation).
2. Location/transformation of the original dex header (no magic in tail).
3. Cluster transform (6.3) and any section-permutation map (footer `1c 00 fdex` unread).
4. Runtime fallback: Frida dexdump after `Application.onCreate` (documented SecShell path).

## 7. On-phone extraction build — `modv3-gadget.apk` (2026-12-15)

Static crypto stalled at an unknown RC4/SM4-class key; Android 14 keeps the decrypted dex
memory-only, so the app itself must dump it. Delivered **`/home/user/output/modv3-gadget.apk`**
(71,816,593 B, v2+v3 signed with a fresh key) + **`MODGADGET_RUNBOOK.md`** (Termux flow):

1. **Surgical dex patch:** the single string record `\x08SecShell\x00` @ dex offset 489,184
   (string idx 5,959) → `\x06modump\x00\x00\x00` (length-preserving); adler32 + SHA-1
   recomputed over the full 81,251,736 B (order: SHA-1 first, then adler). Code-site audit:
   exactly one real `const-string` reference (dex 1,414,688, `AW.attachBaseContext` ternary,
   followed4 bytes later by `invoke-static System.loadLibrary`) — matches the decompiled source.
2. **`lib/arm64-v8a/libmodump.so` (8,184 B)** — NDK r27c clang18, `aarch64-linux-android21`:
   `DT_NEEDED libSecShell.so` (forced via stub-link `-Wl,--no-as-needed`) + `libc.so`,
   constructor → detached thread → polls `/proc/self/maps` (skips .apk/.so/.art/.vdex file-backed;
   requires dex magic + header_size 0x70 + sane file_size ≠ front-dex size) → streams the payload
   to `127.0.0.1:31337` where Termux `nc -l` receives it. No root, no Frida, no PC.
3. **Packaging:** armeabi-v7a stripped (−14.6 MB; identical basename set as arm64; arm64 phones
   never use it), zipalign `-f -p 4`, apksigner v2+v3. Verified:6,484 entries, patched record
   present, both checksums valid, `dexdata0` tail byte-identical, `manifest.mf` untouched,
   `unzip -t` clean, `apksigner verify` → v2+v3 true.
4. **Risks / fallbacks:** if the packer verifies the front-dex digest (from `manifest.mf`) or
   binds keys to the signing cert, startup fails → runbook captures logcat; fallbacks =
   Frida Gadget script mode (confirmed `extractNativeLibs=true`: all libs DEFLATE → config/script
   siblings extract fine), or root/frida-server, or an emulator.

### 7.1 v1 crash → v2 fix (2026-12-16)

v1 died at install/runtime: `Failure to verify dex file: Non-zero padding1 before section of
type4097 (type_list) at offset0x96f31` → shell classes unfindable → `ClassNotFoundException`.
Root cause (confirmed against AOSP `dex_file_verifier.cc` + replication): ART walks the
`string_data` section **purely sequentially for exactly `string_ids_size` items** (no string_ids
seeks). The length-preserving patch `\x06modump\0\0\0` left **2 pad bytes that parsed as an extra
empty string** (`00 00`) → item count shifted by one → the real last string (`"\x7f"`) was never
parsed → verifier `ptr_` stopped at618,289 instead of618,292 (type_list start) → flagged bytes
`01 7f 00`. Replication: original walk ends618,292 ✓, v1 ends618,289 ✗ (matches error byte 0x01
at0x96f31 exactly).

**v2 fix:** replacement must be exactly **8 chars** (record = `08` +8 chars + NUL =10 bytes, one
walk item, zero padding): **`"SecShell"` → `"SecDump1"`**, chosen inside the required sort window
(`SearchView_voiceIcon` < X ≤ `SecShell-x86`); full12,608-string UTF-16-order sort verified on
both original and patched dex. v2 re-verified end-to-end: walk ends618,292, checksums, `dexdata0`
tail intact, `apksigner verify` v2+v3, `unzip -t` clean. Same filename/flow as runbook.

### 7.2 v2 runtime failure → v3: smali double-load + damjay signing (2026-12-16)

v2 passed the ART verifier (device log reaches `AW.attachBaseContext`) but crashed with
`UnsatisfiedLinkError: dlopen failed: library "libSecDump1.so" not found` — the dex string had
been renamed to `SecDump1` while the shipped library stayed `libmodump.so`. Second defect: v1/v2
were signed with *different* throwaway keystores (the v2 build regenerated `sign.p12`), so
installing v2 over v1 failed with a signature mismatch. User directive: sign with the project
keystore from now on.

**Architecture finding (drives the fix):** `libSecShell.so` is packed (dynsym hidden in the
file), but `strings` shows `JNI_OnLoad` and **no `Java_*` exports** → the shell's natives
(`H.q`, `H.mu`, `H.attach`, …) are registered inside `JNI_OnLoad`, which ART calls only for the
library passed to `System.loadLibrary`. Loading SecShell merely as a *dependency* of our lib
would skip `JNI_OnLoad` → crash at `H.q()`. So the shell must stay the **top-level** load —
v1/v2's redirect design was architecturally wrong (the dex padding bug just happened to fire
first).

**v3 build — full smali round trip, no byte hacks:**
1. Split front dex (through `map_list` end = 1,867,128) from the `dexdata0` tail
   (79,384,608 B); baksmali 2.5.2 (Maven Central `org.smali`) → edit `AW.attachBaseContext`:
   revert `"SecDump1"` → `"SecShell"`, then inject `const-string "modump"` +
   `invoke-static System.loadLibrary` immediately after the first call (`v0` is dead there) →
   smali assemble.
2. Reassemble entry: `front[:map_end] + tail`; relabel magic `035`→`037` (smali's default);
   `file_size` spans the whole entry incl. tail (original contract); SHA-1 then adler32 over the
   full file. Growth +28 B → 81,251,764.
3. Verification with an ART-faithful `CheckIntraStringDataItem` replication (rejects `10xx`/
   `1111` leads and overlongs, exactly like `dex_file_verifier.cc`): checksums ✓; 12,609 strings
   UTF-16-sorted, 0 violations; sequential walk of all 12,609 `string_data` items ends exactly
   at `type_list` @ 618,304 ✓; tail header `dexdata0` at the new `map_end` ✓.
   (Traps hit en route: map entries are 12 B `<HHII>`; `STRING_DATA_ITEM = 0x2002` — `0x2001`
   is `CODE_ITEM`.)
4. Rezip (6,481 entries; old `M.SF`/`M.RSA`/`MANIFEST.MF` stripped; `libmodump.so` and
   `libSecShell.so` kept), `zipalign -f -p 4`, signed with
   **`keystore/damjay_debug.keystore`** alias `photo-triage` (PKCS12 → key password = store
   password; gradle's separate `GHOSTHAND_KEY_PASSWORD` is ignored for PKCS12). Verified:
   signer cert SHA-256 `805895fcaf1b3b3a20cd9d249e90a6331425e0e98c2d4a1683a0bbd06188cfc2`
   (= README pin), v2+v3 true, `zipalign -c -p 4` ✓, `unzip -t` ✓, final dex re-checked
   in-place (sha256 `812599c9…f6e96d`).

Delivered **`output/modv3-gadget-v3-damjay.apk`** (71,816,607 B, sha256
`1b03facfaaba63f54f7ce906f7df7a0fba49c5dcb8981398a1e020048a6c01a0`); the v2 file was removed to
prevent key/size mix-ups. Remaining probe risks: packer-enforced `manifest.mf` entry digests,
and tail location after the +28 B growth (tail header carries self-describing sizes — no
absolute offsets — so a map parse or magic scan both survive; only a fixed stored offset would
break). Next: device run per `MODGADGET_RUNBOOK.md`.

### 7.3 v3 crash root-caused → v4: footer `map_end` contract (2026-12-16)

v3 died with `SIGSEGV @ libSecShell.so+0x73510` inside `JNI_OnLoad` (logcat
`uploads/app_logs-2.log`). Ground truth = the original mod APK, fetched per user:
`raw.githubusercontent.com/JohnOlowe/BuildTools/main/MovieBox_v4.0.04.1127.03_main_HD_Playback_Region_Fixed_v3.apk`
(86,507,955 B, sha256 `143417ba…0bf6`, cached `/tmp/orig.apk`). Findings:

1. **The two probe risks in §7.2 are RESOLVED — neither was the cause as stated:**
   - `assets/meta-data/manifest.mf` digests: all five SHA-1s match **0 of 6,520**
     original APK entries → the packer never verifies final-APK entry hashes
     (the original mod itself would fail) → not enforced at runtime.
   - The tail header carries self-describing sizes, but the **tail FOOTER at
     file end stores the original front layout**: last 8 bytes =
     `[u64][u32 = 1,867,128]["fdex"]`, where `1,867,128` = the ORIGINAL
     `map_end` (= front dex end = tail start). This is the binding v3 broke:
     +28 B growth → my `map_end` = 1,867,156 ≠ footer → crash *after* the
     tail was located correctly (registers prove the map path worked:
     x5 = `(my map_off << 32) | 1` = last map-list entry, x4 = `"dexdata0"`).
2. **Second contract: `string_ids` count must stay 12,608.** dexlib2's smali
   round-trip drops the unreferenced string `"ex1"` (count → 12,607, shifting
   every later string index). Restored by a dead `const-string v0, "ex1"` in
   `AW.attachBaseContext`.
3. No plaintext front-dex sizes/hashes exist in `libSecShell.so` (packed file;
   searches for `map_end`/`map_off`/`file_size`/sha1(front) = 0 hits) or in
   `manifest.mf`. Mid-tail u32 clusters that look like front offsets are the
   payload dex's own structure (its indexes exceed every front id count).
   ART's `CheckIntraStringDataItem` (cached `dex_file_verifier.cc` L1840) was
   re-read: `case 0x00` errors only on `byte == 0` — the shell dex's binary
   strings are legal (v2 empirically passed this device's verifier).

**v4 fix (all verified offline before signing):**
- Rebuild the front dex from the ORIGINAL front (`od[:1,867,128]`), not from v3.
- Inject only: a second `invoke-static loadLibrary` using the EXISTING string
  `"SecShell-x86"` (no new string) + dead `const-string "ex1"`.
- Assemble with `baksmali --debug-info=false` (F = 1,613,664) and **zero-pad
  253,464 B before `map_list`** → `map_end` lands exactly on 1,867,128 =
  footer; `map_off`/`file_size`/id-table offsets (`type@50,544`,
  `proto@59,768`, `data_off@307,600`, …) all equal the original; padding is
  zeros → ART `CheckPadding`-legal; navigation is map-based (proven by
  x5/x4), so the gap is invisible to the runtime.
- Tail appended byte-identical; checksums recomputed (sha1 over `[32:fs]`,
  adler over `[12:fs]`); magic `037`.
- APK: rezip from v3's entry set → replace `classes.dex`, **replace
  `lib/arm64-v8a/libSecShell-x86.so` with the dumper** (dead on arm64 —
  `is_x86_byso()` is false), remove `libmodump.so` (now unreferenced), strip
  old sigs (`PHOTO-TR.SF/RSA`, `MANIFEST.MF`), `zipalign -f -p 4`, damjay sign
  (store pass = key pass; gradle `GHOSTHAND_KEY_PASSWORD` fails).
- Battery: all green — footer/`map_end`/tail identity, string count + **full
  string-content sequence identical to the original**, id-table offsets,
  class_data bounds, checksums, `testzip`, cert `805895fc…88cfc2`, v2+v3 true.

Delivered **`output/modv4-gadget-damjay.apk`** (71,165,271 B, sha256
`ff50ab4bd7a9ecacecccac9c4f1d3e81611dba9d383d97b1464a6edf70ff6193`);
v3 removed. Dump behavior unchanged (same `libmodump` code, now loaded as
`SecShell-x86` → Termux `nc -l -p31337` receives the ~79 MB payload dex).

### 7.4 v4 device test → dumper SIGBUS → v5 rewrite (2026-12-16)

**v4 device run** (`uploads/app_logs-3.log`, TECNO KL5, Android 14):

- **Footer fix CONFIRMED working.** `libSecShell.so` → `JNI_OnLoad`
  returns; `libSecShell-x86.so` (our dumper) loads +0.18/+0.23/+0.30 s;
  payload decrypts — **9 `Anonymous-DexFile@….jar` loads**; the real shell
  logs `被修改的CooCooAppShell启动了`; `CooCooAppShell.onCreate` runs
  (MMKV/Tinker/hiddenapi lines). The `map_end` contract from §7.3 is
  solved; every earlier failure mode is gone.

- **New blocker: our dumper crashes the process ~0.2 s after load.**
  `Fatal signal 7 (SIGBUS), code 1 (BUS_ADRALN), fault addr 0xa01` in a
  worker thread; tombstone: `pc=0xa01 sp=0 lr=0 x0=x9=0xa01`,
  `x5=0x66313233` = ASCII `"321f"`, `x6=0x63623631` = ASCII `"16bc"` —
  hex digits from a `/proc/self/maps` line being parsed ⇒ the crashing
  thread **is our worker**; `pc` odd ⇒ instruction-fetch alignment fault
  on a corrupted jump target; unwinder shows `#00 pc 0xa01 <unknown>,
  #01 pc 0 <unknown>` (frame destroyed). nc received nothing (thread dies
  before the payload mapping is found). The `isMainProcess` NPE on the
  main thread is teardown collateral of the same crash.

**Forensics on the shipped binary** (extracted → `v5w/dumper.so`,
capstone): `worker` @ `0x1a84` (836 B), `on_load` @ `0x1a38`;
`fopen("/proc/self/maps")`, `fgets` 512-B line buffer, format
`%lx-%lx %7s %*s %*s %*s %255[^\n]` (bounded — the `%s`-smash theory
was wrong), 7 path skip-needles (`.apk .so .oat .vdex .jar .art /dev/`),
dex magic scan (`dex\n03` + digit + NUL + `header_size==0x70` +
`file_size != 0x04d7cd98`), connect `127.0.0.1:31337` (60×2 s),
`send(MSG_NOSIGNAL)` 256-KB chunks. **Real bugs found:**
1. the region-bound guard compared a **size against an address**
   (`cmp x10,x11` with `x10=size+0x1000`, `x11=addr`) — never effective;
2. the magic page-scan **stops after 64 KB** (`x9` capped at `0xF000`);
3. `file_size` was **never checked against the mapping** — the send loop
   could read past the region (guaranteed fault in the dump phase);
4. no explicit thread stack size.
The exact instruction that jumped to `0xa01` was not pinned down (control
data corrupted); rather than patch blind, the dumper was clean-room
rewritten.

**v5 = same dex, new dumper.** `classes.dex` byte-identical to v4
(sha256 `de337194…` verified equal), only
`lib/arm64-v8a/libSecShell-x86.so` swapped (8,552 B), re-signed.
Source (`v5w/dumper_v5.c`, kept verbatim below), built with NDK r27c:

```
clang --target=aarch64-linux-android21 -O2 -fPIC -shared \
  -fno-stack-protector -o lib/arm64-v8a/libSecShell-x86.so dumper_v5.c \
  -Wl,-z,relro -Wl,-z,now
```

Fixes vs v4: `strtoul` parsing (no scanf internals), **whole-region**
magic scan, `file_size ≤ end − magic` enforced before send, explicit
**1 MB** pthread stack, thread named `modump`, same protocol/ports/tries.

```c
/* modump v5 — see v5w/dumper_v5.c for the full comment header */
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>

#define SKIP_FILE_SIZE 0x04d7cd98u
#define MIN_REGION    (1u << 20)
#define MIN_DEX_SIZE  (16u << 20)
#define MAP_TRIES     240
#define CONN_TRIES    60
#define CHUNK         (256u * 1024u)

static int path_skipped(const char *p) {
    static const char *bad[] = {
        ".apk", ".so", ".oat", ".vdex", ".jar", ".art", "/dev/", NULL
    };
    for (int i = 0; bad[i]; i++)
        if (strstr(p, bad[i])) return 1;
    return 0;
}

static const unsigned char *find_dex(const unsigned char *start,
                                     const unsigned char *end,
                                     unsigned *out_size) {
    for (const unsigned char *p = start; p + 8 <= end; p += 4096) {
        if (p[0]!='d'||p[1]!='e'||p[2]!='x'||p[3]!='\n') continue;
        if (p[4]!='0'||p[5]!='3') continue;
        if (p[6] < '5' || p[6] > '9') continue;
        if (p[7] != 0) continue;
        if (p + 40 > end) continue;
        unsigned hdr = (unsigned)p[36]|((unsigned)p[37]<<8)|
                       ((unsigned)p[38]<<16)|((unsigned)p[39]<<24);
        if (hdr != 0x70) continue;
        unsigned fs = (unsigned)p[32]|((unsigned)p[33]<<8)|
                      ((unsigned)p[34]<<16)|((unsigned)p[35]<<24);
        if (fs == SKIP_FILE_SIZE) continue;
        if (fs < MIN_DEX_SIZE) continue;
        if ((unsigned long long)fs > (unsigned long long)(end - p)) continue;
        *out_size = fs;
        return p;
    }
    return NULL;
}

static int send_all(int fd, const unsigned char *buf, unsigned total) {
    unsigned sent = 0;
    while (sent < total) {
        unsigned want = total - sent;
        if (want > CHUNK) want = CHUNK;
        long n = send(fd, buf + sent, want, MSG_NOSIGNAL);
        if (n <= 0) return -1;
        sent += (unsigned)n;
    }
    return 0;
}

static void *worker(void *arg) {
    (void)arg;
    char line[1024];
    unsigned char *found = NULL;
    unsigned dex_size = 0;
    for (int try = 0; try < MAP_TRIES && !found; try++) {
        FILE *f = fopen("/proc/self/maps", "r");
        if (!f) { usleep(500000); continue; }
        while (fgets(line, sizeof line, f)) {
            char *dash = strchr(line, '-');
            if (!dash) continue;
            unsigned long long start = strtoull(line, NULL, 16);
            unsigned long long end   = strtoull(dash + 1, NULL, 16);
            if (end <= start) continue;
            if (end - start < MIN_REGION) continue;
            char *perms = dash + 1;
            while (*perms && *perms != ' ') perms++;
            while (*perms == ' ') perms++;
            if (perms[0] != 'r') continue;
            char *path = perms;
            for (int fld = 0; fld < 4; fld++) {
                while (*path && *path != ' ') path++;
                while (*path == ' ') path++;
            }
            char *nl = strchr(path, '\n');
            if (nl) *nl = 0;
            if (path[0] && path_skipped(path)) continue;
            const unsigned char *magic =
                find_dex((const unsigned char *)start,
                         (const unsigned char *)end, &dex_size);
            if (magic) { found = (unsigned char *)magic; break; }
        }
        fclose(f);
        if (!found) usleep(500000);
    }
    if (!found) return NULL;
    struct sockaddr_in addr;
    memset(&addr, 0, sizeof addr);
    addr.sin_family = AF_INET;
    addr.sin_port = htons(31337);
    addr.sin_addr.s_addr = htonl(0x7f000001);
    int fd = -1;
    for (int i = 0; i < CONN_TRIES; i++) {
        fd = socket(AF_INET, SOCK_STREAM, 0);
        if (fd < 0) return NULL;
        if (connect(fd, (struct sockaddr *)&addr, sizeof addr) == 0) break;
        close(fd); fd = -1;
        sleep(2);
    }
    if (fd < 0) return NULL;
    send_all(fd, found, dex_size);
    close(fd);
    return NULL;
}

__attribute__((constructor))
static void on_load(void) {
    pthread_attr_t attr;
    pthread_t th;
    pthread_attr_init(&attr);
    pthread_attr_setstacksize(&attr, 1024 * 1024);
    if (pthread_create(&th, &attr, worker, NULL) == 0)
        pthread_setname_np(th, "modump");
    pthread_attr_destroy(&attr);
}
```

Packaged from the v4 APK (dex untouched; sigs stripped; `zipalign -f -p 4`;
damjay sign): **`output/modv5-gadget-damjay.apk`** — 71,165,271 B,
sha256 `97b1574a7f18fadc086895c10c75551f7f7649569b56d59063e5908f17bfba41`,
6,483 entries, v2+v3 verified, cert `805895fc…88cfc2`. v4 superseded.

### 7.5 v5 device test → same SIGBUS → v6: no second lib, no second thread (2026-12-16)

**v5 device run** (`uploads/app_logs-4.log`): **identical crash** —
`SIGBUS BUS_ADRALN pc=0xa01 sp=0 lr=0`, +0.32 s after
`libSecShell-x86.so` loads, crashing tid named `mmunity.oneroom`
(**not** `modump`). Crucially the v5 tombstone is **register-for-register
identical** to v4's (`x0=x9=pc=0xa01`, `x5=0x66313233`="321f",
`x6=0x63623631`="16bc", `x17=0x7e84b56490` — a zygote-fixed address,
same in every run) **even though the v5 worker code is completely
different from v4's**. So the crash was never in our maps-parsing: it is
a deterministic kill triggered by what v4 and v5 *share* — a second
`.so` being loaded, a second thread existing, and/or a thread reading
`/proc/self/maps` — i.e. SecShell anti-dump, whose kill path performs a
corrupted context restore (explains `sp=lr=0`, `pc` odd). The shell
itself is fine: v5 runs reach `CooCooAppShell onCreate: init: end`.

**v6 removes every shared trigger at once:**

- **No second `.so`** — `lib/arm64-v8a/libSecShell-x86.so` is
  **deleted from the APK**; the second `loadLibrary` line is gone (dex
  back to a single `loadLibrary`, original `is_x86_byso()` ternary
  intact).
- **No second thread, no native code** — the dumper is four static
  methods in `AW` (source: `AW_v6.smali` in this repo):
  `dumpPayload()` (orchestrator, `catch Throwable`), `readMaps()`
  (`FileInputStream("/proc/self/maps")` → libcore's raw-syscall path,
  bypassing any libc `fopen` hook), `findDex()` (parse
  `start-end perms …` lines: ≥1 MB, `r`-perms, skip `.apk .so .oat
  .vdex .jar .art /dev/`; then probe up to 16 pages of the region via
  `FileInputStream("/proc/self/mem") + skip()`: magic `dex\n03`+digit
  +NUL, `header_size==0x70`, `fs≥16 MB`, `fs≤region−off`,
  `fs≠0x04d7cd98`), `sendDex()` (connect `127.0.0.1:31337` ×4×500 ms,
  stream `fs` bytes in 64 KB chunks).
- **Correct timing** — the call sits at the *end* of
  `attachBaseContext` (after `loadClass(APPNAME)`, so the decrypted
  payload mapping already exists — v4's polling thread was necessary
  only because it ran too early), with a 5×200 ms poll as belt and
  braces. Worst case (nc not running) blocks ~2.5 s, then the app
  proceeds normally; any exception is swallowed.

**Full dex rebuild** (string/code additions shift every table — the
byte-preservation scheme of v4 is no longer needed since the *only*
front↔tail binding is the footer): smali front = **1,615,264 B**, tail
79,384,608 B byte-identical, footer `map_end` = new front length,
magic `037`, checksums recomputed — battery all PASS (`build_v6.py`).
Packaged from the v5 APK minus the lib (`package_v6.py`), zipalign,
damjay sign.

**First v6 device run** (`uploads/app_logs-5.log`, 16:54): no SIGBUS —
instead a clean `java.lang.VerifyError` at class load: ART rejected
`AW` because three invokes passed **wide (long) arguments with only
the starting register** — smali encodes the list literally:
`sendDex(J)` given `{v2}` (needs 2), `skip(J)` `{v9,v7}` (needs 3),
`skip(J)` `{v0,p0}` (needs 3), plus both `sleep(J)` calls. Fixed by
listing every register (`{v2,v3}`, `{v9,v7,v8}`, `{v0,p0,p1}`,
`{v1,v2}`, `{v3,v4}`); instruction sizes are unchanged (35c is always
6 B), so the front stayed 1,615,264 B and the battery stayed green.
Verified by re-baksmali'ing the packaged dex.

**Second verifier layer** (device runs17:07, after the invoke-count
fix): `VerifyError … findDex: [0x117] wide register v13 has type Long
(Low Half)/PositiveShortConstant`. Two combined mistakes: **wide
values must start on an even register** (I had `int-to-long v13`,
`move-result-wide v5`, `const-wide/16 v3`…) and registers were reused
across int/wide roles (`v13` = read-length int *and* fs long-low *and*
`const-wide/32 v12`'s high half), so the verifier's type merge
conflicted at the wide use. Fix (`fix_wide.py`, auditable): `findDex`
rewritten with a fixed even-pair map — start `v10/v11`, end `v8/v9`,
size `v16/v17`, dexAbs `v6/v7`, fs `v12/v13`, temp `v14/v15` — and
the two odd `sleep` consts moved to `v4/v5`. Extra constraint found
while building: **format12x (`/2addr`, `int-to-long`) is nibble-encoded,
so those ops also need registers ≤ v15** — `fs` therefore lives at
v12/v13, not v16. Three automated audits now run against the
*packaged* dex (re-baksmali'd): wide dests even, nibble ops ≤v15, wide
invoke args even (receiver skipped). All PASS.

**Delivered `output/modv6-gadget-damjay.apk`** — 71,161,097 B, sha256
`d71d361aebc4d956e423ee148518438a9b47911c0353b1eea9a86839c94310f7`,
6,482 entries (no `libSecShell-x86.so`), v2+v3, cert `805895fc…88cfc2`.
v5 superseded. Rebuild recipe: baksmali the v6 dex, apply
`fix_wide.py` (or replace `AW.smali` with `AW_v6.smali`), assemble,
run `build_v6.py` + `package_v6.py`.

## 8. Environment notes

- All downloads (APK, jadx, apktool) verified against GitHub blob shas — MATCH.
- Scratch lives in `/home/user/modv3-work/` (deleted at turn end); workspace stays < 128 MB.
- No APK is ever committed to GitHub (rule); this report is the committed deliverable.
