# Route F handoff - fix13

APK: `/home/user/MovieBox-debug-fix13.apk` - 60,063,399 B,
sha256 `108d6e5a76c9668d8fe55edd1ac269b44dbb3bdd12c164ef0b0e79171765e5d0`
Source: `1736f58` (on `0a181f1`), published as `origin/check` `83e6d32`.
Tests: 227 green.

## Where fix12 left us

Chips are back (`routeF keeps 3 chip(s) the list omits for 8897005422016611368: 720p, 1080p,
2160p`) but a 1080p request still ended as `serving … from Route F: 480p 254468988B (asked 1080p)`,
because the list for that subject carries two rows and the high chips have no link of their own.
Land Shark: `routeF nothing … (no row in the list, no detector, no twin)`.

## What the official app gives us

1. **Its query.** `fetchForHeight` now asks the list with `resolution=<chip>`, the shape the app
   uses per chip, once per coordinate+height. Every intercepted resource call logs the app's own
   parameters: `resource list <sid> [resolution=1080 all=0 perPage=10 se=1 ep=1] : routed N items`.
2. **Its stored answers.** `LearnedLinks` reads the app's own files (OkHttp cache, downloader
   database, prefs) once, on a daemon thread, and keeps signed mp4 links with the height they name
   and the subjectId found beside them. Last door in the byte path:
   `DashServer serving <key> from storage: … the app received earlier`.
3. **Its accounting.** Quality comes from the same bytes as the URL (`"resolution":1080`,
   `-1080P.mp4`); a blob naming several qualities tags nothing instead of guessing.

Installing this build over the official app keeps the official app's data, so its whole history of
received links is available to the harvester.

## What the next log should show

- `DashServer learned links: N link(s) in M file(s)` - how much the app's own storage held.
- `DashServer routeF list <sid>:<se>:<ep>: resolution=1080 -> N rows` - whether asking per height
  changes the answer.
- `resource list <sid> [resolution=… …]` - what the app asks when a chip is chosen.
- `DashServer serving <key> from storage: …` or `from Route F: 1080p …`.
- For Land Shark either `serving <key> from twin/storage` or the verdict line.

Save the dump as `uploads/current_build_logs-10.txt`.
