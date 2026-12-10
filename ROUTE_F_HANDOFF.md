# Route F handoff - fix15

APK: `/home/user/MovieBox-debug-fix15.apk` - 60,067,498 B,
sha256 `88ae006b084d977bf4a1bd51ecdc68a2074a18cc3744ae947aa1ca7d89f36231`
Source: `9fe7b37` (on `0088c05`), published as `origin/check` `13b6cae`.
Tests: 232 green.

## The answer was in the official app's own log

`github.com/JohnOlowe/BuildTools` holds the official APK **and** `2026-12-09.log` - the log of the
run that downloaded San Andreas at 1080p and LandShark. The San Andreas part reads:

```
16:37:01  resource/v2?subjectId=8897005422016611368&page=1&perPage=20&all=0&startPosition=1
                    &endPosition=1&pagerMode=0&resolution=0&se=1&epFrom=1&epTo=1&isVip=true
16:37:04  MB_download: subjectId = 8897005422016611368, resourceId = 3343204751356970288,
                      name = 1080P San Andreas
16:37:05  DownloadTask fetching bcdn.hakunaymatata.com/resource/h265/5f786035128b8d99dd81fd616e649013.mp4
```

`3343204751356970288` is the 1080p row, and that URL is the 1,000,156,881-byte file verified by hand.
**The only parameter this build differed on was `se`**: we sent `se=0&epFrom=0&epTo=0` for a movie
because a movie has no season; the app sends `se=1&epFrom=1&epTo=1` for everything, and gets the
full ladder. Same host, same path, same `all`/`pagerMode`/`resolution`/`isVip`.

## fix15

- `resourceQuery()` clamps a movie to `se=1, epFrom=epTo=1`, and accepts `pagerMode`/`endPosition`.
- Shape 1 is the app's exact call; shape 2 is the series episode window (`pagerMode=1`,
  `endPosition=<ep>`) that the log shows for episode 12 at 720p; shape 3 is `all=1&perPage=50`.
- Two tests pin both query strings to the log.
- User CAs are trusted in the base config now, so mitmproxy works regardless of the debuggable flag.

## What the next log should show

- `DashServer routeF list <sid>:0:0: all=0/perPage=20 -> 5 rows` (instead of 2), and the
  `routeF rows …` line naming 1080p with its size.
- `DashServer serving <key> from Route F: 1080p 1000156881B …`.
- For Land Shark: either rows at last, or the same verdict line.

Save the dump as `uploads/current_build_logs-11.txt`.
