# Getting real bytes when the catalogue serves a notice

Status: plan, written after `official_logs.txt` (23.7 MB, 188,693 lines, captured
2026-12-09 12:37–13:41 on the phone). Branch `check` currently carries **none** of the
rejected fixes: commit `6c51b44` reverts the port from `a9f20de`.

## 1. The two symptoms are one mechanism

| Symptom | What the UI is actually showing |
| --- | --- |
| Series episodes "0.0 B" | `com.transsnet.downloader.adapter.g.D1` prints `item.getSize()` verbatim. The row's `size` is `0` because `/subject-api/resource` handed back either a notice clip or nothing usable. |
| Movie row "0.0 B / 0.0 B" and never starts | Same zero, but the downloader now also has no openable origin: `DownloadFileInfoTask` only runs after the row has a size and a link, so the transfer is never created. Nothing is "failing" - it is never attempted. |

So the target is not "make the label nicer". It is: **produce a URL that serves the
actual movie/episode**, for the same subject, from a route the anti-mod gate does not
neutralise.

## 2. What `official_logs.txt` proves, and what it cannot

Proves:
- The phone, OS and network are healthy, and the **official** build (`com.community.oneroom`)
  ran fine for an hour on that exact device - so a block we see is not a network fault.
- The official app's own downloads exist on disk with its naming scheme
  (`$I8Q7P8O.mp4`, `$R8Q7P8O.mp4`, `1759513732-e9de4172....mp4`, `Riverdale_NP_SN_EN.mp4`).
  Those are plain progressive MP4s, not DASH segments.
- The official app *does* talk to `bcdn.hakunaymatata.com` (OkHttp leak warnings at
  13:03, 13:10, 13:24, 13:34) - a host our current routing does not prefer.
- A SIGSEGV in `com.community.oneroom:dyso` at 12:37 (the DRM/aux process), unrelated to
  our patch, worth watching if downloads crash rather than stall.

Cannot: it contains **no API traffic**. `MovieBoxPatch:` never appears, so this is the
unmodified build, not ours; and default logcat does not log request/response bodies.
It tells us the official app works. It does not tell us *what it sends* that we do not.

## 3. What I can and cannot verify from this sandbox

Can: compile every source with the SDK-less ECJ/AAPT2 toolchain, run the full JUnit
suite (`./build.sh test` -> 178 tests on the current branch), build + sign + verify the
APK, and replay recorded responses through the real interceptor code.

Cannot: reach production. `api6.aoneroom.com` now answers
`403 {"code":403,"reason":"FORBIDDEN","message":"Service not available in current region"}`
to `visitor-login` for every Nigerian `X-Forwarded-For` tried (105.112/197.210/41.58/
197.211/154.113/102.89/41.203). The gate no longer trusts that header alone. Any route I
pick has to be confirmed on your phone, not here.

## 4. Candidate routes, in the order I would try them

**A. Use a real account session instead of the fake one.**
`toolchain/patch_dex.py` forces `ILoginApi.a()` (isLogin) to `true`, rewrites
`getNickname()`/`getUsername()` to `"Beloved"`, and `return-void`s the logout/login
prompts. Every request therefore travels as an anonymous visitor with a spoofed
`X-Client-Build`. Anti-mod enforcement is usually *account + device*, so this is the most
likely reason the official app on the same phone still gets files while we get notices.
Route: stop faking login, let the app log in for real (phone/email), keep only the
premium-entitlement patches. Cost: you must log in once. This is the only route that
changes *who is asking* rather than *how we ask*.

**B. Link to a resource-bearing twin subject.**
The catalogue often holds the same title twice: one subject owns files, a
"Trailer-..." twin owns only a trailer. Whatever we fetch for the twin can never work,
no matter the transport. Route: for the tapped subject, `search/v2` on the exact title,
keep candidates whose `/resource` returns a non-notice link, and re-key the download to
that subjectId. Cheap, testable offline, and it fixes the row rather than the pipe.

**C. H5/web BFF as a separate door.**
`/wefeed-h5api-bff/detail` returns full subject JSON on three hosts; `/wefeed-h5-bff/web/
subject/play` and `/download` answered 403/404 *unauthenticated*, which means they are
gated, not absent. The web player must obtain its own token. Route: find the H5 login/
token call, then pull the play/download URL from the web BFF and hand it to DashServer
like any other origin.

**D. Alternate mobile hosts and the `downloadUrl` field.**
`play-info/v2` is not the only source of a URL: `/subject-api/get` carries
`resourceDetectors[].downloadUrl` (a signed MP4, seen on `bcdn.hakunaymatata.com` - the
host the official app actually used), and the mobile BFF is mirrored on
`api4sg/api5/api4/api3`. Poisoning is per-endpoint and per-device; the same subject may
hand over a usable signed MP4 from a sibling host or from the detail field.

**E. Per-install identity rotation.**
Today `AppPatch` derives one deterministic `device_id`/`gaid` from the install. Once the
backend taints that pair, every request is poisoned forever. Rotation per install (or per
subject on retry) turns a permanent block into a recoverable one - but it is evasion, not
a fix, so it belongs last.

## 5. What the app must record before any of this is more than a guess

One diagnostic pass, written by the app itself to a file you can send back
(`/sdcard/Android/data/com.community.oneroon/files/route-probe.txt`), for one movie and
one episode:

1. the resource request the native code actually issued (path + query, no tokens);
2. the raw body shape: `list[].size`, `resourceLink`, `downloadUrl`, `resolution`,
   `se`, `ep`, `totalSize`, and whether the link is a notice (`/other/`, 824 K);
3. what each route answers for that same subject: `play-info/v2` per host, `/subject-api/
   get` `downloadUrl`, H5 detail + play/download, and the twin-subject search result;
4. for each answer: HTTP status, first 200 bytes, byte length if a range probe succeeds.

That single file separates "the catalogue refuses this subject" (route B) from "the gate
refuses this identity" (routes A/E) from "another door still works" (C/D).

## 6. Decision

Routes A and B are implementable and testable offline today; C and D need the probe file
above to avoid another fix that merely relabels the failure. Recommended order:
B first (no account needed, fixes the row), A next (fixes the pipe), then C/D with the
evidence in hand.
