# Crash report provenance — 20 October 2026

Source: [JohnOlowe/BuildTools, commit 63c8a2c05d914907b8054b8873952f62a8aec15d](https://github.com/JohnOlowe/BuildTools/blob/63c8a2c05d914907b8054b8873952f62a8aec15d/moviebox_log2.txt).

* Filename: `moviebox_log2.txt`
* Git blob: `8a1653ac7caa60a1fd88f8b2b8a59383970f2114`
* Original size: **2,758,822 bytes**; **15,181 lines** including ANSI color codes.
* The original remains unchanged in BuildTools. A byte-identical working copy was retained outside this repository at `/home/user/moviebox-diagnostics/2026-10-20/moviebox_log2.txt`.
* This repository records only the relevant, non-identifying crash evidence below, rather than duplicating device/account identifiers from the full log. The older root `moviebox_log2.txt` is unchanged.

## Relevant evidence

| Original lines | Timestamp | Evidence |
|---|---|---|
| 134–668, 929–1461 | 19 October, 14:02 / 14:10 | Older SIGSEGV/stack-overflow traces repeating play-info interception. The existing raw-request recursion guard is retained and rechecked. |
| 1465–1478 | 20 October, 01:35:01 | `OutOfMemoryError`, **536,870,912-byte heap limit**; 40-byte allocation fails in `DownloadEsHelper.E`, called by `LocalFileViewModel$getOutsideLocalVideoList$1`. |
| 1602–1617 | 20 October, 15:25:47 | `OutOfMemoryError`, same heap limit; 48-byte allocation fails in `StringBuilder.toString`, called by `DownloadViewModel$getDownloadedList$1`. |
| 4415–5073 | 20 October, 15:28:41–15:29:15 | Heap grows from roughly 53 MB to 510 MB; garbage collections reclaim little live data. |
| 5073–5691 | 20 October, 15:29 | Repeated allocation failures and blocked garbage collection; **73 distinct threads** in this process report allocation waits/failures. |
| End of log | 20 October, 15:29:39 | ART aborts while attempting a diagnostic stack dump after memory exhaustion. |

A separately logged WorkManager initialization warning belongs to a different process and is not the fatal stack shown for the main app. See [MEMORY_FIX.md](../../MEMORY_FIX.md) for the repair and regression evidence.
