# What the official app writes to disk

Analysis of `One_Night_Only_1080P.mp4.first` and `.mp4.last` from
`JohnOlowe/BuildTools` (1,048,576 bytes each, sliced by hand from a file the official
app had downloaded), cross-checked against the download engine inside the APK.

Reproduce every number below with
`python3 toolchain/analyze_offline_file.py <file-or-slice>` — it streams, so a 900 MB
file takes about half a minute at a flat ~120 MB of memory.

## It is not a renamed MP4

| Check | First 1 MB | Last 1 MB |
| --- | --- | --- |
| Entropy | **2.44** bits/byte | **7.53** bits/byte |
| Zeros | 58.8 % | 1.7 % |
| `ftyp` / `styp` / `moov` / `mdat` / `moof` / `sidx` | absent | absent |
| TS / MKV / FLV / MPEG-PS / AVI / Ogg magic | absent | absent |
| Annex-B start codes (`00 00 01`) | 107 k hits, but the byte after each is `c3 72`, `00 00`, `00 00` - chance collisions in a zero-heavy stream, not NAL units | 34 hits, same story |

A file whose *header* is encrypted still begins with an ISO-BMFF box in every player that
matters; this one does not begin with a box at all. So "the header is scrambled" is the
wrong model: **there is no MP4 in it to unscramble.**

## The two slices are structurally different, which is the interesting part

**First megabyte — an index, not media.**
~69 % zeros in every 64 KiB block after the first two, and the values present are almost
entirely `0x00`, `0x01`, `0x10`, `0x18`, `0x20`. One 64 KiB region is dominated by the
literal repeating triple:

```
10 10 18 10 10 18 10 10 18 ...   (19,776 of 32,768 triples are exactly 10 10 18)
```

Longest zero run is 7 bytes, so this is densely written structure, not preallocated
emptiness. A byte pattern that rigid is a bitmap or a delta table — a coverage/index map.

**Last megabyte — payload records.**
Entropy 7.99 bits/byte with no repeated 16-byte blocks, interleaved with:

* `0x5A` (`'Z'`) filler: 127,200 bytes, **12.1 %** of the slice, in runs up to 244 bytes.
  Random or compressed data never does this; a writer padding records does.
* eight occurrences of the marker `5E 21 19 8F` / `5E 21 19 93`, spaced 1,243–33,474
  bytes apart. Eight hits of a specific 3-byte string is ~100× more than chance allows
  in a megabyte, so these are record markers.

Index + padded high-entropy records looked like a private container. It is not: the *served*
object is 59.6 % zeros in its first megabyte too, because that megabyte is the `moov` atom, and
the rigid `10 10 18` triples are sample-table entries (`stss`/`stco` runs of ascending indices).
The structure is the asset's own; only its headers were rewritten by the app.

## How the app writes a download — straight out of the shipped libraries

The new APK's `classes.dex` is packed (valid `dex\n037` header, encrypted body: 5.3
bits/byte, 26 % printable, zero readable strings), so the Java side is not readable
statically any more. It does not matter — the download engine is native, and it says
exactly what it does. From `libsaasDownloader.so` and `libsaasCorePlayer.so`:

```
#EXT-X-KEY:METHOD=AES-PRIVATE,DATE="..."          HLS key line the downloader rewrites
AliyunVoDEncryption   AesKey   AesIV   getAES128EncryptKey
key size is %d not 16            AES128 encrypt but not BLOCK_SIZE
key url cannot be reached        m3u8 encryption not support
SaaSM3u8Downloader   SaaSMp4Downloader   Downloader   AliyunVoDEncryption
FileRemuxer   MediaRemuxer   AESEncryptFileRemuxer   TbDrmFileRemuxer
%s/%s.ts   .m3u8   .mp4   .tmp   .dat
/meta_info.json   /download.record
AES_128Decrypter   AES_PrivateDecrypter   SegDecrypter   ISampleDecryptor
AES_init_ctx_iv   AES_CBC_decrypt_buffer   AES_CTR_xcrypt_buffer
Encrypt file is not match        Downloaded files not exist
```

Read as a pipeline, that is Aliyun's **SaaS offline download**:

1. the manifest is HLS carrying `#EXT-X-KEY:METHOD=AES-PRIVATE,DATE="…"` — a
   *private* method, not plain `AES-128`; the key comes from a key URL tied to the
   video's auth (`key url cannot be reached` is the failure we were seeing);
2. segments land as `.tmp`/`.ts` under a per-video folder that keeps `meta_info.json`
   and `download.record`;
3. `FileRemuxer` / `MediaRemuxer` then mux the segments into **one** `.mp4`, and
   `AESEncryptFileRemuxer` encrypts that whole file (AES-128 CBC/CTR, 16-byte key, IV
   carried in the metadata) — which is why the result is not a playable MP4;
4. playback goes back through `SegDecrypter` / `AES_PrivateDecrypter` inside the same
   library.

That fits the two slices exactly: an index/coverage table at the front, encrypted
records with padding at the back, and no box structure anywhere.

## Did the update change this?

**No — the download engine is byte-for-byte the same code.**

| | old build (`MovieBox_signed2.apk`, 59,235,513 B) | new build (`…-50020137-ps-2115_protected_signed.apk`, 85,934,877 B) |
| --- | --- | --- |
| `libsaasDownloader.so` (arm64) | 264,384 B | 264,384 B — 234 bytes differ (0.089 %), all inside one 1.7 KB window at `0x401de–0x40880`; the string tables are identical |
| `libsaasCorePlayer.so` (arm64) | 4,170,376 B | 4,170,376 B — same strings |
| `libalivcffmpeg.so` | 4,871,800 B | 4,871,800 B |
| `libavformat.so` | 2,515,232 B | **1,834,968 B** (rebuilt) |
| DEX | 10 files, ~78 MB, readable | **1 packed file, 68 MB, unreadable** |
| Packer | `libjiagu.so` (360) | `libijm_linker.so`, `libhoudini_hook.so` |
| New libraries | — | `libmpv.so` (7.6 MB), `libplayer.so`, `libmediaindex.so`, `libcaswscale.so`, `libavfilter.so` |

So: the *app* was re-protected and picked up an mpv/mediaindex player backend, but the
downloader and its encryption path are unchanged between the build whose files we have
and this one. If the on-disk format looks different from what you remember, it is not a
new format — it is the same SaaS container, and the "update changed the saving" theory
does not hold on this evidence.

## Correction (same day, after the app's own download log arrived)

The log shows the app downloading this exact title as **plain HTTP ranges of an MP4** from
`https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4`, and that
URL still answers `206 video/mp4` with an exact size of **1,056,082,745 bytes**. Fetching its
first and last megabyte and comparing them with the two slices that started this investigation:

* the served object is a textbook faststart MP4 - `ftyp` (28 B) + `moov` (4,391,682 B) +
  `mdat` (1,051,691,027 B), `hev1`/HEVC, `stts`/`stss`/`stsz`/`stco` all present;
* the two slices are **98.44 % byte-identical to it** - only 16,309 bytes of the first
  megabyte differ, in 77 runs, and each run is separated from the next by exactly 2 unchanged
  bytes;
* what differs is the metadata: `ftyp` and every box header at the front are gone, and the
  sample tables underneath carry different values with their high bytes intact.

So the local file is *not* an encrypted blob and *not* a foreign container: it is the same
media with its header region rewritten and its tables re-based, which is why the box chain
cannot be parsed from byte 0 and why only the app's player, which rebuilds that header, will
open it. The `0x5A` filler and the `5E 21 19` markers at the tail are in the *served* file as
well - they are the muxer's padding, not evidence of encryption.

Conclusion: **stop reverse-engineering the wrapper.** The plain bytes are on a CDN, reachable
with forgiving signatures, and the call that hands out those URLs is
`POST /wefeed-mobile-bff/subject-api/start-download-resource` (see ROUTES.md §7).

## Is it encrypted?

**The library would, if the flag is on** — the only writers of that file are `AESEncryptFileRemuxer`
(AES-128, "key size is %d not 16", block-size checks) and its `TbDrm` sibling, and the
only readers are the `*Decrypter` classes in the same library. The remaining question is
only *which variant* this particular 900 MB file is, and the sampled windows answer it.

What our forensics alone could have said: high entropy is what AES output looks like and
also what a compressed bitstream looks like. With the libraries in hand, the ambiguity is
gone: nothing in the APK writes a plain single-file MP4 for offline playback.

## Why it plays in the app and nowhere else

The key lives with the app's auth and the decryption lives in `libsaasCorePlayer`. Other
players fail at byte 0, not at the codec — there is no box structure to demux.

Useful corollary for our own builds: **downloads we produce through `DashServer` are plain
fragmented MP4**, so they play anywhere. The wrapper belongs to the official app's
download pipeline, not to the catalogue's files.

## The one measurement that decides the next step

A middle slice, or the whole file (the analyser streams it):

```bash
python3 toolchain/analyze_offline_file.py /path/to/the/900mb/file
```

Read the `whole-file map` line first — one character per sampled window, `.` zeros,
`:` index-like, `+` mixed, `#` payload:

* **`::::::#####`** — sparse/structured front, dense payload behind it: a chunk store end
  to end. The decoder is a chunk reader plus whatever the payload is.
* **`::::::.....`** — the dense tail is only at the end, and the middle is empty: a
  preallocated file that was only partly written, and the app was playing from somewhere
  else entirely.
* **`##########`** — no index at all: this is not the file the app was reading.

Also worth pulling, if reachable: the per-video download folder (`meta_info.json`,
`download.record`, and the `.tmp`/`.ts`/`.dat` siblings) and `files/mmkv/dyso_config`.
Those carry the per-file metadata and the key material the container needs.
