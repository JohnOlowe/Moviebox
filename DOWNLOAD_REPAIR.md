# Making the download you already have playable

Short version: the file on your phone is **98.4 % identical** to the copy the CDN still
serves, so it does not need to be rebuilt or decrypted — it needs the ~1.5 % of bytes that
differ replaced. `toolchain/rewrite_download.py` does exactly that.

Get the signed URL for the title from the app's own log first (one `url = https://bcdn…` line
per download). For One Night Only it is:

```
https://bcdn.hakunaymatata.com/resource/h265/5522655757a105ff61e5c630a9e46c92.mp4?sign=cf7379ac0fe1951b99893da625ae1d7f&t=1796818464
```

It still answers `206 video/mp4`, size **1,056,082,745 bytes**, MD5
`5aca8814de745b1d296e8ac98821e2e6` (straight out of the OSS ETag, so the result is
checkable).

## Three commands, cheapest first

```bash
# 1. triage - 16 MB of traffic, tells you whether the damage is header-only or everywhere
python3 toolchain/rewrite_download.py verify One_Night_Only_1080P.mp4 '<url>' --sample 16

# 2a. if the sample says the damage is localised (or you just want to try the cheap fix):
python3 toolchain/rewrite_download.py repair One_Night_Only_1080P.mp4 '<url>' --header-only 10485760
#     then try playing it. The moov for this title is 4,391,682 bytes, so 10 MiB covers
#     ftyp + moov + slack.

# 2b. if the sample says the damage is spread over the whole file (it was in both the first
#     and the last megabyte of yours), one full pass fixes everything:
python3 toolchain/rewrite_download.py repair One_Night_Only_1080P.mp4 '<url>'
```

Or, if you would rather not trust the existing file at all:

```bash
python3 toolchain/rewrite_download.py fetch One_Night_Only_1080P.mp4 '<url>'
```

`fetch` writes `<file>.part`, resumes from a journal if interrupted, and only renames it
over the target once the MD5 matches the ETag.

## What `repair` will and will not do

* It never writes a byte it has not just read from the server, and it writes *only* the
  blocks that differ.
* `verify` then `repair` costs one download in total, not two: the journal remembers which
  blocks were compared and which were damaged, so the repair pass fetches only the damaged
  ones.
* A short file is reported, not silently extended. Add `--extend` if the download really did
  stop early — that grows it to the object's length and fetches the missing tail.
* When the ETag is a plain MD5 it hash-checks the finished file and tells you whether it is
  `== the server copy`.

## What we already know about your file

Repairing your first-megabyte slice with this tool, against the live CDN:

| | |
| --- | --- |
| bytes that differed | 16,309 of 1,048,576 (1.56 %) |
| shape of the damage | 77 runs, each separated from the next by exactly 2 unchanged bytes |
| after repair | sha256 `df4f688f…`, identical to the server's first megabyte |
| structure | parses again as `ftyp@0  moov@28` |

The last megabyte shows the same picture (16,323 bytes differ, 63 runs, same 2-byte gaps), so
expect a full pass to be what actually fixes it — but run the sample step first and let the
tool tell you, rather than taking my word for it.

Two caveats worth stating plainly:

1. **You need the URL.** Without the signed URL there is nothing to compare against, and the
   bytes cannot be reconstructed from the file itself.
2. **Repair assumes the media bytes are worth keeping.** They are 98 % intact by measurement,
   but if the resulting file still stutters in one spot, that spot was damaged in a way the
   comparison cannot see (a *wrong* byte that happens to be the same as the server's is
   impossible, so this is really about the file's length and container flags, not the media).
