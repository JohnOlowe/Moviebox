# Play-info interceptor recursion fix

## Report and cause

The user-supplied `moviebox_log2.txt` records four native SIGSEGV crashes on
DefaultDispatcher threads (fatal markers at lines 126, 662, 1511, and 11433).
Each recorded backtrace reaches the 512-frame capture limit and repeatedly contains:

```text
AppPatch.intercept
  → AppPatch.rewritePlayInfo
    → CloudFrontPlayInfoClient.fetchRawV2 / fetchRawV2Once
      → CloudFrontPlayInfoClient.executeGet
        → AppPatch.intercept …
```

`AppPatch.install` deliberately gives `CloudFrontPlayInfoClient` the patched HTTP
client. When the outer play-info response is empty or contains an Edge-Cache cookie,
`rewritePlayInfo` fetches a V2 replacement. Previously the internal response was
intercepted and rewritten again, recursively fetching yet another replacement.
A raw response could also be rewritten before being cached or parsed by the helper.

## Fix

* Internal V1/V2 GETs receive a private, in-process **raw-request tag after signing**,
  so a signer that replaces the request cannot discard the marker. URLs, signatures,
  cookies, and downstream authentication/header interceptors are not bypassed.
* `AppPatch.intercept` passes these internal calls through without consuming or
  rewriting their response bodies. Ordinary app requests still get normal rewriting.
* A nested **thread-local scope** protects synchronous internal calls even if another
  interceptor drops the tag. It is restored in `finally`, including errors, and cannot
  suppress unrelated requests on other threads.
* Existing response closure, fallback behavior, and raw-response caching are retained.
  History resource reconciliation and native-quality lookup are unchanged.

The original crash log is preserved byte-for-byte. No app-data import or reset is part
of this fix.

## Regression evidence

`bash build.sh test` now runs ten new tests against genuine OkHttp interceptor chains
and the production `AppPatch` / `CloudFrontPlayInfoClient` classes. The transport is
in-memory; a URL handler prevents accidental access to real fallback hosts.

The tests cover Edge-Cache responses, native empty-response recovery, raw V1/V2 calls,
empty/malformed payloads, caching, error-body closure, connection failures, replacing
signers, dropped request tags, nested scopes, and concurrent native requests.

The same reproducer was run against separately compiled pre-fix classes:

* **Before:** the normal Edge-cookie / empty-response cases exceeded the 12-request
  safety cap (14 attempted calls instead of 2), and raw bodies were rewritten.
* **After:** internal raw retrieval takes one call; the native rewrite case takes its
  original call plus one internal replacement. All ten tests pass, including cleanup
  and concurrency checks. No real API requests are made by these tests.

Together with the existing suites, **68 automated tests pass**: 46 existing Java,
10 interceptor, 6 SQLite, and 6 Git-publication tests.

The separate host JVM uses compatible Java OkHttp 3.14.9 and Okio 1.17.2, compiled from
pinned upstream source with archive checksums. Optional provider/annotation compile
stubs are excluded from the host jar. These dependencies live under `/tmp`, are not
included in the APK, and do not replace the app's bundled OkHttp implementation.
Production compilation still checks against the original APK's API definitions.

## On-device validation

Install the new signed debug APK over the existing app without uninstalling or
clearing data. Repeat the operation that produced the log—opening a stream preview,
playback, or re-download—then try another movie and a selected series episode.
Check that ordinary playback still resolves, and that a failed/offline request shows
normal unavailable/network behavior rather than crashing the app.

This workspace has no Android device/emulator or access to the live catalog endpoints.
The exact failing request cycle is covered by host regression tests; Android playback
and native crash disappearance still require confirmation on the user's device.
