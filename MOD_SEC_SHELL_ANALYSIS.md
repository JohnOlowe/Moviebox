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

## 6. Environment notes

- All downloads (APK, jadx, apktool) verified against GitHub blob shas — MATCH.
- Scratch lives in `/home/user/modv3-work/` (deleted at turn end); workspace stays < 128 MB.
- No APK is ever committed to GitHub (rule); this report is the committed deliverable.
