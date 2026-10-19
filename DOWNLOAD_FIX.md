# Download popup metadata and empty/one-byte transfer fix

## Report

Movie details showed plausible sizes for each quality, but the download popup showed
notice-video values. Starting a download then produced an empty/one-byte result.

This follow-up fixes the detail-to-download handoff and the actual byte transport;
it retains the previous play-info recursion guard.

## Confirmed code defects

1. `AppPatch` replaced resource URLs without repairing the popup's `size` or
   `collectionResolutions[].averageSize`. It also skipped items whose quality was
   specified only on the parent response/request. The native `DownloadItem` reads
   `resourceLink`, `resolution`, and `size`; the popup reads `collectionResolutions`.
2. A detector's default URL was rewritten using the **last** quality in its list,
   rather than the entry matching the detector's resource ID.
3. Both local transfer paths treated `GET Range: bytes=0-` as a size probe. They
   advertised the entire MP4 length but returned an empty body. A regular downloader
   or player is entitled to read that whole response.
4. The native file-info task used that same open-ended GET and obtained the size
   from `ResponseBody.contentLength()`. A partial probe's byte count must not be
   mistaken for the full object's size.
5. Quality/episode fallbacks could substitute a nearby rendition, movie, pilot, or
   other season after the selected source failed.

## Changes

* A bounded, expiring metadata cache carries exact per-file catalog sizes from
  subject details to the resource popup. Resource identities and episode coordinates
  remain intact; a unique resource ID can supply a missing quality. Ambiguous
  identities and series aggregate/average sizes are not invented as episode sizes.
* Known notice responses, one-byte sizes, and drastic size collapses against the
  selected catalog file are repaired using that file's metadata. Movie popup quality
  summaries are repaired too. Already-opened DASH files supply their exact remuxed
  transport length. Missing evidence stays unknown rather than certifying a notice.
* A valid catalog origin is retained when available. Nested loopback URLs are
  unwrapped so they cannot become their own fallback origin.
* The history observer receives the **repaired** resource response, not the stale
  notice response. Existing files/tasks and manual choices are not reset or removed.
* The native file-info request is explicitly `HEAD`. The downloader normalizes the
  complete `Content-Length` for its native consumer. If an origin cannot answer HEAD,
  a `bytes=0-0` probe uses the **total in Content-Range**, never its one-byte body length.
  Invalid/missing totals fail instead of becoming successful one-byte movies.
* Real GETs always serve their bodies, including `bytes=0-`. Full, bounded, suffix,
  resumed, and unsatisfiable ranges agree between the direct interceptor and socket
  server. Fallback origins must match the requested range and advertised length.
* DASH selection checks the requested rendition (including cropped/padded rasters),
  not merely the nearest smaller track. Known movie duration can reject a short notice
  even when its URL is opaque. Episode requests no longer switch coordinates on failure.
* Absolute segment/init URLs, `$Time$` templates, and bounded `r=-1` timelines work.
  Unsupported/unbounded presentations fail rather than silently downloading one part.

## Tests and reproduction

`bash build.sh test` passes **93 tests**:

| Suite | Tests |
|---|---:|
| Existing Java regressions | 46 |
| Play-info interceptor regressions | 10 |
| Popup metadata + complete download transport | 22 |
| Actual native probe DEX patch | 3 |
| SQLite history contracts | 6 |
| Git publication workflow | 6 |

Selected new regressions were also run against separately compiled pre-fix classes.
They reproduced the wrong detector quality, missing inherited popup quality, and
`Content-Length (88989) and stream length (0) disagree` on an open-ended GET.

The new integration fixture is approximately 480 KiB of **synthetic** video/audio,
not a movie or user backup. The production MPD parser, fragment sizing, MP4 assembly,
API interception, and download handlers process it with real host HTTP/JSON/XML code.
All CDN/API bytes are served by deterministic in-memory transports; socket tests also
read the complete local HTTP response. Android logging/XML entry points use test-only
bridges. None of the host dependencies, bridges, tests, or fixture media enter the APK.

The downloaded outputs were additionally decoded with FFmpeg, including audio:

| Selected quality | Downloaded bytes | Decoded video |
|---|---:|---|
| 1080p | 246,080 | H.264 1920 × 1080 |
| 720p | 136,790 | H.264 1280 × 720 |
| 480p | 88,989 | H.264 854 × 480 |

## Device acceptance

Install the signed debug APK over the existing installation. Do **not** uninstall or
clear app data. Repeat normal search → movie details → a chosen quality → download
popup → download. Check that the quality and size are no longer notice values, the
file grows, and pause/resume still works. Then test a specifically selected episode.

Existing failed one-byte files/entries are deliberately not deleted. If one is shown
as completed, remove **only that failed item** through the app and retry it; preserve
all real downloads and history.

There is no Android device/emulator or live catalog access in this workspace. These
are real byte-transfer/decode regressions, not a claim of on-device or live-backend
validation. Backend unavailability should now remain a failure, not a fake successful
movie download.
