# LIVE_API_NOTES.md — exercising the live API from a workstation

Superseded by [`FINDINGS.md`](FINDINGS.md) §2 for current state. This file keeps the request
contract and the tool that implements it, because both are still correct for the endpoints they
target — but read the status line first.

> **Status 2026-12-08:** every `/wefeed-mobile-bff/*` route is `403` from this sandbox on every
> mobile host, with signed and unsigned requests alike and with any `X-Forwarded-For`. The
> contract below describes a gateway that no longer accepts this egress. The *web* stack
> (`h5.aoneroom.com` + `h5-api.aoneroom.com`) is open and is documented in `FINDINGS.md` §2.2–2.3;
> it is also where the session identity is now issued (an `x-user` header carrying a
> `userType:0` JWT).

---

## 1. The tool

`toolchain/live/live_client.py` — stdlib only, committed.

```bash
python3 toolchain/live/live_client.py detail  5209002732488643616
python3 toolchain/live/live_client.py resource 5209002732488643616 --se 1 --ep 1
python3 toolchain/live/live_client.py season  5209002732488643616
python3 toolchain/live/live_client.py search  "big little lies"
python3 toolchain/live/live_client.py raw     /wefeed-mobile-bff/subject-api/get?subjectId=…
python3 toolchain/live/check_catalog.py       # exit 0 ok · 1 drift/notice · 2 error
```

`MOVIEBOX_GEO_IP` and `MOVIEBOX_SIGNING_KEY` override the defaults.

## 2. The contract it implements

| Piece | Value |
|---|---|
| Signature | `x-tr-signature: <ts>\|2\|<b64 HMAC-MD5(canonical)>` |
| Key | base64 `76iRl07s0xSN9jqmEWAt79EBJZulIQIsV64FZr2O` (the app's fallback key; present in the DEX string pool at `0x110ebb8`) |
| Canonical | `METHOD\napplication/json\nCC\nbodyLen\nts\nmd5(body)\npath?sortedQuery` (query values percent-decoded, sorted by key) |
| Device token | `x-client-token: <ts>,<md5(reverse(ts))>` |
| Device id | inside the **`x-client-info` JSON** as `device_id` — not a header, not the body |
| Auth | `Authorization: Bearer <JWT>` |
| Visitor identity | `POST …/user-api/visitor-login` with body `{}` on the old gateway; **today** the `h5-api` edge issues it automatically as a `token` cookie + `x-user` header |

The device-id location is the one that cost the most time: `{"deviceId": …}` in the body and
`X-Device-Id` / `X-Udid` / six other header names all return `400 "DeviceId is required"`.

## 3. What the old gateway returned, and why it mattered

As a visitor, every catalog route returned the **notice**: ten items sharing one `resourceLink`
and one `size` (824,720 B, 23 s), all under `/other/`, with ten different `duration` values.
Quality, season, `perPage`, client version and egress IP changed nothing. `hasResource` stayed
`true` and `seasons` still declared 360–2160p, so the metadata was intact and only the files were
withheld.

That observation produced three things that are still in the tree:

1. `hx.NoticeSignature` — structural detection (one link + one size across ≥ 3 items), with the
   live payloads as fixtures in `NoticeSignatureTest`.
2. The `resource shape …` trace line — query keys, response keys and per-item field names only,
   never titles, URLs or CDN paths.
3. `toolchain/live/check_catalog.py` — asserts "resource list ≠ one-link-one-size" without
   credentials, so the same drift would be caught the day it happens.

## 4. The part that changed the conclusion

The same probe run against a **movie** returned the same notice. That retired the idea that
series alone were affected. What replaced it is in `FINDINGS.md` §2.3: the play route returns a
valid-but-empty payload for *any* id, including ids that do not exist, so the client is not being
told "this title has no files" — it is being told nothing at all.

And what the user's own device log shows is different again: an `svip` session in which
`DashServer` opened real `sacdn.hakunaymatata.com` / `sbcdn7.hakunaymatata.com` manifests. Those
CDNs are reachable from here and still demand a signed URL (`MissingKey Key-Pair-Id` on
CloudFront, `ACCESS DENIED` on Akamai). Without a play response carrying `dash[].prePlayApi`
there is nothing to sign with.

## 5. Testing coverage that came out of this

Current suite: **134 Java checks + Python**, `build.sh test`, all green. The live-contract column
of that table is `toolchain/live/live_client.py`; it is a tool, not a CI test, because it needs a
gateway that accepts it.

What local testing cannot reach:

- **Real DASH assembly against a real episode.** The synthetic fixture
  (`app/src/test/resources/dash/`, ~455 KB, three renditions, decoded with FFmpeg) covers the
  parser and transport; it does not cover a signed CDN object.
- **An entitled session.** Every probe here is `userType:0`.
- **On-device behaviour** — Fix Match, resume, storage paths, and the interceptor inside the real
  process.
