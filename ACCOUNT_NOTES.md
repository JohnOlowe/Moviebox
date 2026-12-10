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

## "1080p and above after the VIP expires" - what is and is not reachable

Three separate walls, and only one of them is the paywall. They have to be told apart, because two
of them are ours to fix and one is not.

1. **Entitlement (not ours to fix).** The sponsored rows - the ones whose `requireMemberType` is
   above 0 - are the server's to give. `/resource/v2?...&isVip=true` returns them only to a session
   the server itself considers VIP. After 12/12/2026 no client-side change produces them; the check
   is on the JWT, not on a header we can set. Any build that offers them on a free session is
   offering a download that cannot start.
2. **Anti-mod taint (ours to fix, and likely the real problem).** `docs/app_work.txt` records that a
   non-official `X-Client-Build`, or a `X-Client-Info` without `gaid`, taints the `device_id` and the
   backend then answers real rows with the 824,720-byte notice clip - on free rows too. That looks
   identical to a paywall from the outside and is not one. The fix is identity hygiene, and fix21
   prints the identity once per process so the next log can prove which wall was hit.
3. **User-uploaded rows (free, and they do carry 1080p and 2160p).** The catalogue's UGC rows are
   `requireMemberType:0` and their quality is whatever the uploader put up: the 12:43 log has a
   2160p row for Frozen and a 1080p row for Cheaper by the Dozen, and Land Shark's own 1080p row
   sits in a `/Search-Youtube/` folder - a re-upload, not a studio master. So "1080p and above" is
   genuinely obtainable for free wherever an uploader provided it, at whatever bitrate that upload
   happens to be. What is not obtainable that way is the specific sponsored file the reference app
   pulled, at its specific size.

Practical consequence, now implemented: on a free session the door offers the free rows, ranks them
by height, marks `vip<n>` rows it cannot serve, and marks `poisoned` rows whose length is the notice
clip - so the sheet only advertises what a tap can actually deliver.

## 5. Where the session actually lives, and what can be done about it

This is the part that decides everything, and it is one interceptor.

**How the app tells the server who it is.** `com.transsion.baselib.net.i.intercept(Chain)`
(classes2.dex) runs on every BFF call:

```
token = ILoginApi.i().getToken()                     // UserInfo.getToken()
if (token is empty)
    request.header("X-Client-Token", "<timestamp>,<signature>")   // anonymous handshake
    response = chain.proceed(request)
    ILoginApi.h(response)                             // reads header "X-User" -> userId + JWT,
                                                      // stores it in MMKV "login_user"
else
    request.header("Authorization", "Bearer " + token)            // the real session
```

So there are exactly two things the server can see: a **Bearer JWT** (a session), or an
**X-Client-Token handshake** (an anonymous device asking to be given a guest account). Nothing else
in the request - not `isVip`, not `X-PM-Active`, not any MemberInfo the DEX patches fake - is part
of the identity.

**Why this build is a guest.** `toolchain/patch_dex.py` patches `com.transsnet.login.r.a()` to
`return true` (so `isLogin()` is always true) and `Q()`, `L()`, `R()`, `d()`, `f(String)`,
`j(Context)` to `return-void` (so a 401 never logs out and the login screen never opens). The token
path is therefore never exercised: the app always goes through the handshake and always ends up
holding a **guest** JWT. `UserInfo.getNickname()` returning "Beloved" is a label on that guest.

**Where the session is stored:** MMKV key `login_user` (per `docs/app_work.txt`), seeded at startup
through `ILoginApi.c(UserInfo)` in `SplashActivity`, and read back through `ILoginApi.i()`. That is
the single place a real session would have to be written.

**What can be done about it.**

1. *Nothing (current build).* Guest rows only: `requireMemberType:0`, user uploads, sometimes
   1080p/2160p, sometimes the 824,720 notice clip. Honest, and it stops working no better or worse
   after the VIP expires because it never had VIP.
2. *Un-patch the login.* Revert `r.a()` and the six void patches so the sign-in screen works again;
   signing in as the real account makes `getToken()` non-empty and every request carries
   `Authorization: Bearer <your JWT>` - the sponsored 1080p rows come back exactly as they do for the
   reference app, until 12/12/2026. Cost: the protections those patches provide (no forced logouts,
   no login prompts interrupting flows) go away, and the build behaves like a normal app.
3. *Seed the token directly.* Write the real JWT + userId into `login_user` / `ILoginApi.c(UserInfo)`
   from a settings field. Same wire effect as (2), no patch reverted, but it needs the JWT in hand
   (extractable from the official app's storage on a rooted/adb-enabled device) and it dies with the
   token's own expiry.

Whichever is chosen, the wire-level requirement is the same and worth stating plainly: **the server
learns you are logged in only from `Authorization: Bearer <JWT>`**, and that JWT is minted by the
login endpoints, not by anything the app can fabricate.

## 6. Rotating a tainted device

The `device_id` the backend judges is not the phone's: it is `md5(SALT + raw)`, where `raw` is the
app's `apkdeviceid` (or a stored seed) - see `AppPatch.deriveCleanDeviceId`, and `gaid` is derived
from that with `AppPatch.deriveGaid`. Consequences:

- rotation is a constant: `DeviceIdentity.SALT` (`hx-mb-clean-dev-v3:` today). Bumping it presents
  the backend with a device it has never judged, on every install, without touching app data;
- rotation at runtime is `DeviceIdentity.rotateNow()`: picks a fresh seed, persists it in
  `SharedPreferences` (`hx_device_identity/seed`) and counts the rotations. fix22 calls it once per
  process when a title's every row comes back poisoned, and says so in the log;
- the seed is persisted on purpose. A per-process random device id would present a new device on
  every launch, which is indistinguishable from abuse and makes a taint impossible to reason about;
- a new device id may also mean a fresh guest account (the handshake issues one per device), so a
  title poisoned for the old identity can answer properly for the new one.
