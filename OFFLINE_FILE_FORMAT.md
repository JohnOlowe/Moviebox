# What the official app writes to disk

Analysis of `One_Night_Only_1080P.mp4.first` and `.mp4.last` from
`JohnOlowe/BuildTools` (1,048,576 bytes each, sliced by hand from a file the official
app had downloaded). Reproduce with `python3 toolchain/analyze_offline_file.py <slices>`.

## It is not a renamed MP4

| Check | First 1 MB | Last 1 MB |
| --- | --- | --- |
| Entropy | **2.44** bits/byte | **7.53** bits/byte |
| Zeros | 58.8 % | 1.7 % |
| `ftyp` / `styp` / `moov` / `mdat` / `moof` / `sidx` | absent | absent |
| TS / MKV / FLV / MPEG-PS / AVI / Ogg magic | absent | absent |
| Annex-B start codes (`00 00 01`, `00 00 00 01`) | 107 k hits, but the byte after each is `c3 72`, `00 00`, `00 00` - chance collisions in a zero-heavy stream, not NAL units | 34 hits, same story |

A file whose header is encrypted still begins with an ISO-BMFF box in every player that
matters; this one does not begin with a box at all. So "the header is scrambled" is the
wrong model: **there is no MP4 in it to unscramble.**

## The two slices are structurally different, which is the interesting part

**First megabyte - an index, not media.**
69 % zeros in every 64 KiB block after the first two, and the values present are almost
entirely `0x00`, `0x01`, `0x10`, `0x18`, `0x20`. One 64 KiB region is dominated by the
literal repeating triple:

```
10 10 18 10 10 18 10 10 18 ...   (19,776 of 32,768 triples are exactly 10 10 18)
```

Longest zero run is 7 bytes, so this is densely written structure, not preallocated
emptiness. A byte pattern that rigid is a bitmap or a delta table - a coverage/index map.

**Last megabyte - payload records.**
Entropy 7.99 bits/byte with no 16-byte block repetition, interleaved with:

* `0x5A` (`'Z'`) filler: 127,200 bytes, **12.1 %** of the slice, in runs up to 244 bytes.
  Random or compressed data never does this; a writer padding records does.
* eight occurrences of the marker `5E 21 19 8F` / `5E 21 19 93`, spaced 1,243-33,474
  bytes apart. Eight hits of a specific 3-byte string is ~100x more than chance allows
  in a megabyte, so these are record markers.

Index + padded high-entropy records = a private container, not a media file.

## Is it encrypted?

**Probably, but these two slices cannot prove it, and I am not going to pretend they do.**
High entropy is what AES output looks like *and* what a compressed video bitstream looks
like. What tips it:

* the APK carries `javax/crypto` throughout: `AES/CTR`, `AES/CBC`, `RC4` (76 references),
  `SecretKeySpec`, `IvParameterSpec`, `doFinal`;
* the player stack is Aliyun's (`AliFrameWork`, `AliyunCorePlayer`, `alivcffmpeg`,
  `alivc_data.txt`), and Aliyun's offline cache stores encrypted local copies keyed by the
  video's `vid`/auth, which only its SDK can read;
* the runtime log even complains `license is invalid!!!` while playing.

That is consistent with an encrypted offline cache. It is not proof: a middle slice is
what settles it.

## Why it plays in the app and nowhere else

Because the only reader that knows this container is the app's own player. Other players
fail at byte 0, not at the codec - there is no box structure to demux.

Useful corollary for our own builds: **downloads we produce through `DashServer` are plain
fragmented MP4**, so they play anywhere. The DRM wrapper is a property of the *official
app's download pipeline*, not of the catalogue's files.

## The one measurement that decides the next step

Grab a middle slice and re-run the analyser:

```bash
adb shell 'ls -l /sdcard/Android/data/com.community.oneroom/files/...'   # real size + path
adb pull <path> /tmp/one_night.mp4
python3 toolchain/analyze_offline_file.py /tmp/one_night.mp4
```

* If the middle looks like the **last** slice (`0x5A` padding + `5E 21 19` markers + high
  entropy) the file is a chunk store end to end, and the decoder is a chunk reader plus
  whatever the payload turns out to be.
* If the middle is *also* zero-heavy like the **first** slice, we have a preallocated file
  that was only partly written, and the app is playing from somewhere else entirely - which
  would explain a lot.

Also worth pulling, if reachable: `files/mmkv/dyso_config` and any `alivc_data.txt`
alongside the media. Those are where an offline cache keeps its per-file metadata.
