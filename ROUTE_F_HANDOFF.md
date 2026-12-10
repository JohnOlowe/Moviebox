# Route F handoff - fix14

APK: `/home/user/MovieBox-debug-fix14.apk` - 60,067,496 B,
sha256 `f8db8a1f24a38a86b8946d50bfb5bad282873841c24b319e82e5e5da0eeabbbc`
Source: `3316b39` (on `fb9c81f`), published as `origin/check` `bd518ac`.
Tests: 230 green.

## What log10 settled

- `resolution=1080 -> 2 rows` - the per-chip query is **not** a filter; San Andreas still has two
  rows at every height tried (720, 1080, 2160).
- The app's own parameters, now printed: `resource list <sid> [resolution=720 all=0 perPage=20
  page=1 se=0 epFrom=0 epTo=0]` for a movie, `se=1 epFrom=1 epTo=1` for a series.
- `learned links: 0 link(s) in 400 file(s)` - the app's storage holds no plain URLs.
- Land Shark: `routeF nothing … (no row in the list, no detector, no twin)`, still.

## fix14

1. **In-app capture.** `capture path …` for every `/wefeed-mobile-bff/` endpoint the app calls
   (deduplicated, with the meaningful query parameters), and `capture body …` for `/resource`,
   `/play-info`, `/get`, `/season-info` - 3 each, 2400 chars, noise parameters dropped.
2. **Its own call shape.** First query is now exactly the working app's: `all=0&perPage=20`.
3. **Harvester widened** to 1200 files / 32 MB, and it says plainly when it finds nothing.

## Watching traffic from a PC (works without root)

This build is debuggable and its `network_security_config.xml` has
`<debug-overrides><trust-anchors><certificates src="user"/></trust-anchors></debug-overrides>`, so a
user CA is trusted: mitmproxy on a PC, Wi-Fi proxy to it, install its CA from `http://mitm.it` in
Settings → Security → Install a certificate → CA certificate. Full details in `ROUTES.md` §12.

## What the next log should show

- The `capture path` inventory - the complete list of endpoints the app talks to.
- `capture body …` for the download list and play-info - the raw answers, before any rewriting.
- `DashServer routeF list <sid>:<se>:<ep>: all=0/perPage=20 -> N rows`.

Save the dump as `uploads/current_build_logs-11.txt`.
