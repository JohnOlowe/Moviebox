# Route F handoff - fix12

APK: `/home/user/MovieBox-debug-fix12.apk` - 60,063,399 B,
sha256 `73c28c7a71c5da4cee9d425f3da1bba9a4b16b3c0245bf41454ef5ba9f68aaed`
Source: `c75b9d7` (on `4b4bc92`), published as `origin/check` `b890e6e`.
Tests: 222 green.

## Your two reports, answered by your own log

**"San Andreas only offers 360 or 480."** That was fix10 deleting the other chips. The list answer
for that subject carries 2 rows; the sheet routed 8 items; `pruneUnservable` removed every chip the
list did not name. The list is thinner than the catalogue - the 1080p file for the same film was
fetched by hand and answered `206 · bytes 0-0/1000156881 · San Andreas-1080P.mp4`. So pruning is
now log-only: every chip stays, and the log says `routeF keeps N chip(s) the list omits`.

**"Land Shark still fails."** `0 rows` in all three query shapes, and both sheet rows are notice
clips (`/other/…mp4`), so there is no URL to serve and no size to print. The retry also came from
the downloads page, where the alternate-subject route was skipped. fix12 asks the two other doors
for the bytes - the subject's own `resourceDetectors`, then a same-title subject that owns files -
and runs that route on a downloads-page refresh too.

## Also fixed: why the sheet's 720p/1080p links were ignored

`routeF learned` never appeared for an 8-item sheet. A download row is often a *container*: the
per-quality children sit in `resolutions` / `resolutionList` with their own links and sizes.
`observe()` now walks that nesting, skips cover jpgs, and logs what it kept:
`routeF learned 8 row(s) from the sheet for <sid>: 480p …, 720p …, 1080p …`.

## What the next log should show

- `DashServer routeF learned … row(s) from the sheet … 1080p <size>B` - the sheet had the chip.
- `DashServer routeF keeps … chip(s) the list omits …` - chips restored, with the list's opinion.
- `DashServer serving <key> from Route F: 1080p <size>B` - real 1080p bytes.
- For Land Shark: `serving <key> from twin: …` (found elsewhere) or the verdict line
  `routeF nothing for <key> (no row in the list, no detector, no twin …)`.
- Athena `event:download`: `_eparam.size` versus the finished file's bytes.

Save the dump as `uploads/current_build_logs-9.txt`.
