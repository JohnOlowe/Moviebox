# Is there a formula? Measured on a complete, playable-at-the-server pair

`Nobody_Wants_This_360P_S01_E03.mp4` (66,347,387 B) is a finished download — the log says
`status = 5, progress:66347387, size:66347387` — and it does not play. Its signed URL still
serves the same title, same length, and that copy is a valid MP4
(`ftyp` + `moov` 921,089 + `free` + `mdat` 65,426,258). Two files, identical length, one
plays and one does not. So the whole question is: what exactly is different?

## What is different

| | |
| --- | --- |
| bytes that differ | **65,295 of 66,347,387** — 0.098 % |
| shape | **247 spans**, mean 264 B, longest 1,867 B, separated by a single unchanged byte |
| where they land | `ftyp` 1 span, `moov` 45 spans, `mdat` 201 spans, the last one ending on the final byte of the file |
| what was written there | high-entropy data: 7.99 bits/byte, 61,667 distinct 16-byte blocks, **zero repeats** |
| distribution of the spans | no period at 256 / 1,024 / 4,096 B; starts are uniform mod 4, mod 16 and mod 64 |
| alignment to the container | 6 of 247 spans begin at a NAL start code; 0 begin at a box boundary |
| relation to the correct bytes | none: no span's replacement appears anywhere in the original, and no keystream block is reused between spans |

That last row is the answer to the question. If the app were applying a fixed transform — an
XOR with a constant, a byte swap, an obfuscating table, a re-ordering — the replacement bytes
would be *related* to the originals, and the relation would repeat. Instead every span is
independent high-entropy data with no block reused anywhere in 65 KB of it. That is what a
per-download enciphered write looks like, and it cannot be inverted without the key the app
holds at runtime.

## The same signature on a different title

The first and last megabyte of One Night Only, from a *different* download, show it too:
16,309 differing bytes in 77 spans, same single-byte separators. So this is a property of the
app's writer, not of one broken file. (That copy was still downloading when it was sliced, so
its 1.56 % is this transform *plus* unfinished ranges — which is why the rate is higher than
the 0.098 % measured on a completed file.)

## Where the damage sits: the first and last 3 MiB, exactly

Grouping the 247 spans by proximity gives **two clusters, and nothing else**:

| cluster | bytes | damaged inside |
| --- | --- | --- |
| `0 – 3,145,727` | exactly 3 MiB | 32,629 B |
| `63,201,659 – 66,347,386` | exactly 3 MiB (the file ends at 66,347,387) | 32,666 B |

Both windows are 3,145,728 bytes — 3 MiB to the byte — and the middle 63 MB of the file is
**completely untouched**. That is the closest thing to a formula the writer has: it damages a
3 MiB buffer at each end and leaves everything between alone.

Which changes the economics completely. You do not need the other copy of the file; you need
**6 MiB of it**:

```bash
python3 toolchain/rewrite_download.py repair <file> '<url>' --edges 3145728
```

Measured on this title: 1.9 s, 6 MiB of traffic, and the result is byte-identical to the
object we downloaded in full (`cmp` clean). The same command on a 1 GB title costs 6 MiB, not
1 GB.

And you can tell it worked without downloading the rest: `table_sanity()` in
`rewrite_download.py` reads the repaired moov and checks that its sample tables can describe
the file. Broken: `no ftyp - header still damaged`. Repaired: `31,870 samples, 31,869 chunk
offsets, highest offset 66,347,129 -> inside the file (66,347,387 B)`.

## What that means in practice

There is no formula to reverse, but there is a **shape to exploit**: the damage is 0.098 % of
the file, in 247 known spans. Fixing a file therefore costs a 67 KB patch or a 66 MB
re-download — not a decoder, not a key, not a rewrite of the player.

Demonstrated end to end:

1. compare the unplayable file with the served object → 247 spans, 65,295 bytes;
2. write those spans back → `sha256 0b04ade9…` becomes **`656b7f9b…`**, byte-identical to the
   object the CDN serves;
3. the box chain parses again: `ftyp@0  moov@32  free@921,121  mdat@921,129`.

`toolchain/rewrite_download.py repair <file> '<url>'` does that against the network
(6.7 s for this title). `toolchain/apply_repair_patch.py <file> <patch.repair>` does it with
no network at all, given a patch that was built once.

## The honest limits

* The 3 MiB rule is measured, not guaranteed. If a file's damage sits somewhere else, the
  middle can be checked for 16 MiB with `verify --sample 16`, which samples windows evenly
  across the whole file.
* A patch is specific to one file, byte for byte. Change one byte and the length check or the
  sha256 will tell you, and the patch must be rebuilt against the CDN.
* The 65 KB of "correct" bytes can only come from the CDN. They are not derivable from the
  damaged file — that is the whole finding.
* If a future build changes the writer, re-measure before assuming the same shape: one
  `rewrite_download.py verify` pass prints the span count and rate in seconds.
