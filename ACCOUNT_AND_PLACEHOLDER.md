# ACCOUNT_AND_PLACEHOLDER.md — what I measured on 2026-12-06, and what it rules out

Written after the user pushed back with two claims: **"I never had to log in; the app contains
code that patches the placeholder stuff"** and **"there's an issue about there being an account,
and there not being an account."** Both are worth checking properly, and the check produced a
sharper answer than `FINDINGS.md` §1 had.

All experiments below were run through the app's own live client
(`toolchain/live/live_client.py`), which performs the same anonymous visitor login, the same
device-id derivation (`md5("hx-mb-clean-dev-v2:" + raw)`) and the same request signing as the
patch.

## 1. What the device database says the boundary is

Decoding `download_table` (real rows only, `resourceId not like 'ported_%'`, `createAt > 0`):

| | last successful download | subject |
|---|---|---|
| **Movies** | **2026-12-01 13:48** | Sidelined 3: End Game, 338,907,504 B |
| **Series** | **2026-11-09 17:42** | Love & Death ep7, 699,086,118 B |

Both came through `pageFrom = subjectdetail`. So the split is **not** "series never worked": series
worked up to 2026-11-09 and movies kept working for three more weeks. Whatever changed, changed
for series first.

## 2. The account did not change

| evidence | working log (`moviebox_log2.txt`, 2026-10-19) | failing log (`current_moviebox_logs.txt`, 2026-12-05) |
|---|---|---|
| `_membership_status` | `svip` ×296 | `svip` ×218 |
| `_is_member` | (present) | `true` |
| `kv_login` | — | 2 key-values, loads fine |

The app is still logged in as the same `svip` without the user ever typing a password. So
"my account got downgraded" is **not** what happened. The user's instinct here is correct.

## 3. The placeholder is not triggered by series-ness, and not by our patch

Scanning the user's own recent downloads (14 subjects) through the live API:

| subject | type | verdict |
|---|---|---|
| Sidelined 3: End Game | movie | **REAL** |
| Vera and the Pleasure of Others | movie | **REAL** |
| Weakness | movie | **REAL** |
| After the Storm | movie | notice |
| We Live in Time | movie | notice |
| Wallbanger | movie | notice |
| Then There Was You | movie | notice |
| Forever My Girl | movie | notice |
| Time Lapse / Time Is Up / Trust | movie | notice |
| Love & Death (both cuts) | series | notice |
| Sorry for Your Loss | series | notice |

The notice is served **per subject**, not per subject type — and it is served for
`We Live in Time`, a movie the user downloaded successfully on 2026-11-13.

Everything the patch controls was then varied **one variable at a time**, and none of it moved
the verdict:

| variable tested | values | notice verdict changed? |
|---|---|---|
| `version_name` | `4.0.03.0922.03` (patch) vs `4.0.20.0813.05` (real app) | no |
| `version_code` | `50020131` (patch) vs `50020121` (real app) | no |
| `x-client-build` | `1790144…632c` (patch) vs `1792414…acc4` (what the real app sent) | no |
| `device_id` / `gaid` | patch-derived vs arbitrary | no |
| login token bound to a different device than the one calling | token A + device B | no |
| resource query params | `isVip`, `resolution`, `epFrom/epTo`, `resultMode` | no |

So the identity patch is **not** what causes the placeholder, and removing or changing its
`version_name` would not fix anything. It is still a real inconsistency worth correcting
(`CLIENT_VERSION_NAME = "4.0.03.0922.03"` / `CLIENT_VERSION_CODE = 50020131` disagree with the
app the user actually installed, `4.0.20.0813.05` / `50020121`, which is three builds newer).
That is a tidy-up, not a fix, and it must not be presented as one.

**Conclusion:** the placeholder is chosen server-side from account/entitlement state that is
keyed on something none of the above headers carry. The app's auto "login" produces the account;
the account buys three real movies and loses every series. No client-side change closes that.

## 4. Search: the failure is server-side, and it is total

The same client, same moment, against a subject it just proved exists:

```
POST /wefeed-mobile-bff/subject-api/search/v2  {"keyword":"big little lies","page":1,"perPage":10}
  -> HTTP 406 {"code":406,"reason":"Not Acceptable","message":"find no content"}

keyword "love" / "the" / "a" / "free guy"  -> HTTP 406 "find no content"
GET /subject-api/search-suggest?keyword=free guy -> HTTP 406 "find no content"
```

This is the same class of failure the phone reports (`searchresult` `is_load_success=false` for
every query), and it is **not** a region gate (that one returns 403 FORBIDDEN) and **not** an empty
catalog (the same client fetches real episode data for the same subject one call earlier).
Search is answering "find no content" for provably present titles. Nothing a client sends changes
that.

## 5. What this means for the next step

The honest position: **both the series placeholder and the dead search are server-side right
now.** The client cannot conjure content, and I will not fake a result.

Two things *did* get fixed or hardened in the app, and they stand on their own merits:

1. Notice tiers are currently all-or-nothing: a series whose `list` is a notice **but whose
   `collectionResolutions` carries real per-quality sizes** (that is exactly what
   `5209002732488643616` returns — 91 MB / 122 MB / 318 MB / 588 MB / 2.1 GB for
   360/480/720/1080/2160) is blanked to `0 B` even though the catalog told us the sizes. In that
   case "unknown" is not required; the declared size is usable evidence.
2. The identity constants should match the installed build, so the client stops advertising a
   three-releases-old version.

Neither is claimed to beat a notice for a series that declares no sizes at all. For those, the
next needed artifact is not code — it is a field log from the current build showing
`catalog is serving one file for every item (notice), subject …` for a series the user is trying
to download, plus whether a second device/network sees the same thing.
