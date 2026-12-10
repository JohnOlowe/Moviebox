# Route F handoff - fix11

APK: `/home/user/MovieBox-debug-fix11.apk` - 60,063,402 B,
sha256 `7582ba955f84a25b99d2310c761d2714c9543fcb5214fcb29ba94af79bbfe66b`
Source: `4d961c3` (on `7f80e30`), published as `origin/check` `d6252d2`.
Tests: 220 green.

## The headline: 1080p exists and downloads

`bcdn.hakunaymatata.com/resource/h265/5f786035128b8d99dd81fd616e649013.mp4` answers HTTP 206 with
`content-range: bytes 0-0/1000156881` and
`content-disposition: attachment;filename=San Andreas-1080P.mp4`. That is the exact size the sheet
advertised. The file was always there; we were serving a 480p-limited manifest instead of it.

## Why Land Shark failed in the 10:13 log

Two rows on the sheet, our own `/resource/v2` copy empty, `No DASH play-info`, download dead twice.
The sheet's answer is itself a list answer, so fix11 keeps it (`observe`) and uses it when our own
call comes back empty. An empty answer can no longer overwrite a good one.

## What fix11 changed

- Three query shapes (`all=0/perPage=10`, `all=1/perPage=10`, `all=1/perPage=50`), best row count
  wins, logged once per coordinate as `DashServer routeF list …`.
- `observe()` stores the sheet's rows before rewriting; `merge()` keeps the newest copy.
- Empty answers cached 60 s, never clobbering a good list; `DashServer routeF nothing for <key>`
  when there is nothing at all.

## What the next log should show

- `DashServer routeF list <sid>:<se>:<ep>: all=0/perPage=10 -> N rows, all=1/perPage=10 -> M rows…`
  -> whether `all=1` carries the full ladder.
- `DashServer routeF learned N row(s) from the sheet for <sid>` -> the sheet answered and we kept it.
- `DashServer routeF nothing for <key>` -> nobody had rows; that title needs another approach.
- `DashServer serving <key> from Route F: …` -> the byte path used the row.
- Athena `event:download`: `_eparam.size` versus the finished file's bytes.

Save the dump as `uploads/current_build_logs-8.txt`.
