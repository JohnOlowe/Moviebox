# Route F handoff - fix16

APK: `/home/user/MovieBox-debug-fix16.apk` - 60,067,499 B,
sha256 `644dd6ec02814b27647f66a6efdff885a0d41bdad6bf735d3e0bafa88305c71b`
Source: `46853b4` (+ this note), published as `origin/check` `088cd52`.
Tests: 233 green.

## Your pushed log answered Land Shark

`2026-12-10.log` (official app, on this branch) shows Land Shark downloading at 1080P with the
**same** call shape as San Andreas:

```
12:00:12  resource/v2?subjectId=6917397835717953296&page=1&perPage=20&all=0&startPosition=1
                    &endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
12:00:13  resourceId = 7631989860693691976, name = 1080P Land Shark
12:00:14  net size = 1760119334, real size = 1760119334
```

`se=1` again. That is fix15's clamp, so both of your titles are covered by it. The size the sheet
advertised was right to the byte.

Also found: that row's URL is `bcdn.hakunaymatata.com/Search-Youtube/de25ffdd….mp4?sign=…`, not
`/resource/h265/…`, and the harvester was rejecting anything outside `/resource/` or `/media/`.
It now accepts any signed mp4 (test added).

## Workspace size

The snapshot had crept to 225 MB against a ~128 MB cap. Old logs, the 23 MB `official_logs.txt`,
build outputs and the 61 MB clone are gone; the repo is re-cloned by `turn-start.sh`. Workspace is
~60 MB, and the only large file kept is this APK.

## What the next log should show

```
DashServer routeF list 8897005422016611368:0:0: all=0/perPage=20 -> 5 rows
DashServer routeF list 6917397835717953296:0:0: all=0/perPage=20 -> N rows
DashServer serving <key> from Route F: 1080p 1000156881B …   (San Andreas)
DashServer serving <key> from Route F: 1080p 1760119334B …   (Land Shark)
```

Save the dump as `uploads/current_build_logs-11.txt`.
