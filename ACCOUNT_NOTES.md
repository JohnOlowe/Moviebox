# Who this build is, according to the server

Source: `docs/app_work.txt` (the owner's own write-up of the build this project started from, kept in
the repo so a workspace cleanup cannot lose it again). Everything below is from that file or from
the official app's logs.

## Two different identities

| | reference app (the one that works) | this build |
| --- | --- | --- |
| who the server thinks it is | the owner's real account | a server-issued **anonymous** account |
| how it got that identity | normal login | `X-Client-Token: <timestamp>,<signature>` -> backend answers `X-User` with a fresh guest `userId` + JWT |
| membership | `MemberInfo(isActive=true, memberType=2, vipLevel=2, expiryDate=12/12/2026)` - real, time-limited | `getMemberInfo()` patched in DEX to *report* active TV Pro |
| what the list endpoint returns | sponsored rows: Land Shark 1,760,119,334 B, Secret Circle 1x22 1,533,198,496 B, One Night Only 1,056,082,745 B | user-uploaded rows only: `requireMemberType:0`, two qualities, 824,720 B notice clip |

The Premium/TV Pro unlock in `docs/app_work.txt` is **client-side DEX only** (`MemberInfo.isActive()`,
`getVipLevel()`, `PremiumProvider`, `MemberProvider`). It changes what the app *shows*. It cannot
change what the server *sends*, because the server never sees it - it sees the guest JWT.

That is the answer to "why does it work for them and not for us": they are a paying session until
12/12/2026, this build is not a session at all, it is a guest with a costume. `isVip=true` from a
guest is a lie, and the honest answer to a lie is `{"code":0,"list":[]}`.

## What the same write-up fixes, regardless of identity

1. **`perPage` is capped at 20.** Live answers: v1 `{"code":400,"reason":"LIMIT_EXCEED","message":
   "Up to 20"}`, positional call `{"code":400,"reason":"PARAMS_ERROR","message":"exceed limit"}` for
   100, 50 and 30. Build 20 asked for 50 - a guaranteed refusal that a row-count log printed as
   "0 rows".
2. **824,720 B is the anti-mod placeholder**, not a length: `macdn.aoneroom.com/other/2026/10/10/
   80da52722ee7de7a4303290af6783424.mp4`, served in place of the real file when the client identity
   is not the official one. Poisoning chain documented there: a non-official `X-Client-Build`, or a
   missing `gaid` in `X-Client-Info`, taints the `device_id` and the placeholders keep coming even
   after the header is fixed.
3. **`play-info` / `play-info/v2` with standalone headers return that same 23-second notice clip**
   (`signCookie` empty), on every API host tried - so a "working" play-info answer is not evidence
   that a stream exists.
4. **A row's `resourceLink` can be a web page.** Purple Hearts (3316745909735673432) carries
   `extto.com/watch/...` in `resourceLink` and the signed `bcdn.hakunaymatata.com` MP4 in
   `downloadUrl`. Reading only `resourceLink` hands the downloader a HTML page.
5. **`X-Client-Build` must stay the official one** (`1790144723381916466.632cf3fe507b339bc757f117f85b4c4a`)
   and `X-Client-Info` must carry `gaid` and `package_name: com.community.oneroom`.

## What this means for the goal

- Telling the truth about entitlement (fix19) and reading `downloadUrl` (fix20) are right either way.
- The sponsored 1080p ladder is not reachable from this identity at all. Getting it means running
  under the owner's real VIP session - and that session ends 12/12/2026, so it is not something to
  build the app around.
- The durable target is therefore: every title that *does* answer must download, at the qualities
  that answer actually contains, with the sizes the bytes really have.
