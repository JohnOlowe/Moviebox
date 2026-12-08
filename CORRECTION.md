# CORRECTION — two claims in the original diagnosis were wrong

Superseded by [`FINDINGS.md`](FINDINGS.md). Kept as a record of what changed and why, so the
reasoning is not re-litigated. Read that file for current state; this one only says what moved.

## Claim 1 — "The flat 12-second probe deadline is the cause of 0.0B"

**Withdrawn as *the* cause.**

`f990d29` (2026-11-06) added `probeMissingResourceListSizes` with
`TimeUnit.SECONDS.toNanos(12)` as one deadline for the whole batch. Three days later, on
2026-11-09, a full series still downloaded and is in `download_table` with a real size (699 MB).
A 12 s budget that reliably starved an 8-episode list could not have produced that row.

The defect is real — `ceil(n/4) × 12 s` per batch is too flat, and the device measures
1.3–3.5 s per episode — so the arithmetic was fixed in `63b04c9` and stays. It is a
**contributing** defect, never proven to be the cause of a particular row.

What the evidence does support: a `0` needs both (a) no size from the catalog and (b) nothing
else filling it in afterwards. Which of those fired is now logged (`cause=`), not guessed.

## Claim 2 — "The account is not a variable; the app is just an anonymous visitor"

**Withdrawn.** The app runs as a signed-in `svip` session — its own log says so
(`"_membership_status":"svip", "_is_member":true, "_myuserid":"5806919278998214336"`), and in
that same session `DashServer` opened real `sbcdn7.hakunaymatata.com` DASH manifests.

Every API probe in this repository is made as a `userType: 0` anonymous visitor, which the
`h5-api` edge issues automatically in an `x-user` header. Those are different session classes,
and the DEX carries `vip/check-access`, `vip/entitlement-consume` and `vip/member/rights-check`
for the difference. "My account vs yours" is a real difference; what it produces has not been
measured because no entitled session is available here.

## Claim 3 — "The region gate reads `X-Forwarded-For`, not the socket peer"

**Was true when `live_client.py` was written; no longer produces a response.** On 2026-12-08
every `/wefeed-mobile-bff/*` route on every mobile host returns
`403 FORBIDDEN "Service not available in current region"` with no header change affecting the
outcome (23 forwarded addresses, 9 candidate headers). The web stack on `h5.aoneroom.com` is
different: it *does* still gate on `X-Forwarded-For` (`403 "invalid region"` without one,
200 inside one) — but what it returns in-region is the empty husk described in `FINDINGS.md`
§2.3.

## What survives from the original analysis, unchanged

- The trailer-only-twin defect and its fix (`f92e4db`, `02e8b59`) — `1827142679541564408` is a
  real catalog twin with `hasResource:false` and no seasons; three rows are bound to it at size 0.
- `isResolvedWithoutSize()` / `allSized()` — an unknown size is not a missing file.
- The `cause=` vocabulary and the `path=` classifier; `describeProbePath`.
- The five earlier theories that remain dead: `/other/` over-matching, string-typed `size`, the
  router, history size strings, and the stale 2023 rows.
