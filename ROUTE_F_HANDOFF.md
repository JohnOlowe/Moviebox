# Route F handoff - fix10

APK: `/home/user/MovieBox-debug-fix10.apk` - 60,059,305 B,
sha256 `70d6431351f5f97c71ff5036d4a8a1058ff9265448be7f1ad8c81261f8018bcc`
Source: `35554cf` (on `f1766ee`), published as `origin/check` `dbe4d0e`.
Tests: 218 green. ART verifier clean.

## What fix9 established, and what it exposed

fix9 made route F a byte source: the downloader's ranges for `8897005422016611368:0:0` came from
the row URL and moved 16 MB, then 84 MB. The log also showed the three things still wrong:

1. `res=1080&size=1000156881` delivered 227,102,823 B (the 360p row) into a file named
   `San_Andreas_2015_1080P.mp4` - the DASH path had substituted and the label kept the lie.
2. `res=720&size=0` for The Secret Circle - the sheet printed `0B` because nothing knew a length.
3. A 1x12 probe answered `episode:101`: a series list is one row per episode, and the pick
   ignored the episode.

## What fix10 changes

- `pick` filters by `(se, ep)`; a row for another episode is never used. No match means no row.
- `knownLength` / `probeExactLength` fall back to the list, so the printed size is the served
  row's size, and a series episode prints a number instead of `0B`.
- `serveRouteFWhenTaller` prefers the list's row whenever the manifest served less than was asked
  for and the list has the requested height - decided once per coordinate.
- `pruneUnservable` stops offering qualities the list does not carry.

## What the next log should show

`adb logcat -s MovieBox:*` (or the whole dump) with:

- `DashServer routeF rows …` - every quality and size for the coordinate. This is the line that
  answers "which ones are reported": if 1080p appears with `1000156881B`, the 1080p download is
  now those bytes; if it does not appear, the 1080p chip is gone from the sheet.
- `DashServer routeF row …` - the chosen row (unchanged from fix9).
- `DashServer serving …` - which source answered each range.
- the Athena `event:download` JSON - `_eparam.size` versus the bytes reported at the end.

Save the new dump as `uploads/current_build_logs-7.txt`.
