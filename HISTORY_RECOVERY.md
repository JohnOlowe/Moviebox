# Native history recovery and exact-match verification

## What was compared

The three `moviebox_data3.tar.gz_part_aa`, `_ab`, and `_ac` pieces were concatenated in order and inspected as one archive. The database/WAL and preferences were used **only as diagnostic reference**. This update does not import that database, ship it as an asset, or overwrite the installed app's preferences from the backup.

The reference contained 592 completed rows: 563 restored-history rows and 29 native rows. Its preferences contained 38 user-confirmed history entries. Only 140 of the 485 historical ranks remained represented by restored rows.

Two important differences explained the symptoms:

* Native quality selection uses `DownloadEsHelper.q(resourceId)`. Matching only `subjectId`, or putting `ported_res_*` in the resource index, does not associate the exact catalog file with its downloaded state. The database primary key is **URL**, not `resourceId`.
* The previous rank-cleanup SQL used `LIKE` with underscores and an unbounded rank prefix. Underscores are wildcards in SQLite; cleanup could remove another rank's restored metadata. Quality-blind episode deduplication also could conflate different downloads.

## Repair behavior

* A versioned, idempotent `seeded_485_v3_native` repair operates on the **currently installed app's own database** and existing match preferences. `Sync 485` can retry it.
* History ownership remains distinguishable after canonicalization through a rank-specific task ID and URL marker. Rank predicates now use literal `GLOB` separators and delimiter-bounded URL markers.
* Verified entries resolve real catalog `resourceId`, `postId`, episode coordinates, resolution, duration, and per-file bytes. The resource-response hook reconciles ordinary search/detail responses before their native UI binds; internally tagged reconciliation requests cannot recursively trigger it.
* Native resource and episode indexes are rebuilt after the database transaction commits. Insert failures roll back rather than leaving deleted rows or publishing uncommitted cache entries.
* Unverified suggestions retain their separate historical identity. A suggested catalog title alone does not claim that catalog resource as downloaded.
* Existing files, native rows, active/paused tasks, partial downloads, and genuine other-quality copies are protected. Metadata can be re-keyed without moving or deleting the physical file. A matching restored file can repair the path of an otherwise missing same-quality native row.
* Manual confirmations, episode selections, historical ordering, the existing output-directory setting, and the signing key are retained. The native completion listener now registers the actual `lj.m0.e(bean, name)` callback through `lj.a`, rather than trying to proxy an abstract class.

### Quality and size rules

For a movie, its recorded quality is used exactly. If the historical record has no quality, the matcher asks which catalog quality was downloaded; it does not silently choose 720p.

For a series, explicitly selected episodes are resolved individually, checking the advertised qualities in descending order and following native positional pagination. Each episode receives its own actual catalog byte size, not the series total divided by its episode count or an `averageSize` summary. Different episodes may legitimately resolve to different maximum qualities.

A default-quality response alone is not proof that it is the highest. Missing quality catalogs, failed higher-quality requests, malformed resources, and incomplete pagination leave the selection pending rather than certifying a lower quality. Existing successfully resolved resources remain available during a failed refresh. New unresolved selected episodes show a resolving state rather than an invented average size.

Title verification is separate from resource synchronization: a bulk-verified series still needs explicit episode selection. Unknown-quality movies still need a quality choice. The selected entry's status reports what remains to be done.

## Matcher controls

Open **Downloads → Match History**:

* **Check exact matches** classifies titles without changing existing confirmations.
* **Unique exact** shows proven single exact-title hits with safe type/year evidence.
* **Not unique exact** is the complement, including ambiguous, unmatched, unchecked, incomplete, or conflicting results.
* **Unverified · needs review** shows unverified entries outside the unique-exact group.
* **Verify unique exact** rechecks unverified entries and verifies only eligible results. Existing user choices and removed-title decisions are not overwritten.

Exact matching normalizes Unicode, case, whitespace, underscores, a leading quality label, and a video-file extension. It does **not** use fuzzy similarity or the total number of suggestions as proof. IDs repeated across groups/pages count once. Same-name remakes remain ambiguous; an explicit year hint must agree. Missing type evidence cannot authorize bulk verification.

A truncated V2 group is not considered exhaustive. The scanner falls back to fully paged V1 results, retains empty terminal pages, and refuses to certify capped, failed, or unknown pagination. Requests are bounded; cancellation takes effect between requests (the current request may take up to 30 seconds). Closing the matcher cancels its scan. Three consecutive failed/no-evidence searches stop a disconnected scan without discarding already saved classifications.

## Build and automated checks

```sh
bash build.sh test
bash build.sh
```

The test command runs:

* **46 JUnit tests**: the 19 existing checks plus 27 recovery regressions covering real JSON parsing, distinct exact hits, pagination uncertainty, mixed episode qualities, actual per-file sizes, cancellation, persistence, unknown movie quality, protected file/task decisions, and hook wiring.
* **6 SQLite tests**, including production-generated rank predicates checked against all 485 ranks, the former `LIKE` collision, canonical-ID ownership, separate native 480p/1080p copies, rollback on failure, and resource-ID/file-existence contracts.
* **10 real-OkHttp interceptor tests**, added for the crash report in `moviebox_log2.txt`; see `CRASH_FIX.md`. They exercise the production play-info code without Android/DEX stubs, with in-memory transport and all external network access blocked.
* **22 popup/transfer tests and 3 native probe bytecode tests**, added for the later empty/one-byte download report; see `DOWNLOAD_FIX.md`. The native history observer now receives repaired quality-specific metadata rather than notice-video sizes.
* **19 matcher regressions** for loaded-quality reuse, explicit movie-quality sync without quality-zero discovery, bounded caching, cancellation, and unchanged exact-match confidence; see `MATCHER_FIX.md`.
* **6 Git publication tests** using isolated local remotes: source preservation, replaceable artifact history, valid local metadata after temporary-file cleanup, dirty-source rejection, inherited APK-history rejection, and protection of unrelated/concurrent remote updates. APK verification is mocked only in these Git-only fixtures; real build/publish validation is unchanged.

Host tests use pinned JSON-java and compatible Java OkHttp/Okio implementations under `/tmp`; they are **not packaged into the APK**. The APK retains its original bundled HTTP implementation. These are logic, source-wiring, and SQLite-contract tests, not Android/Room instrumentation tests.

The APK build also checks signing, DEX self-containment, all 340 manifest components, and minSdk/DEX compatibility. Signing compatibility is checked against the existing `MovieBox-debug.apk` certificate. The built APK is excluded from source commits and published only in the current branch's replaceable `[apk-publish]` tip. Other branches are not changed. This Git-artifact convention does not remove the app's historical download records.

## On-device acceptance checklist

Install the new signed debug APK **over the existing installation**; do not uninstall or clear app data. Keep the existing output directory and its storage permission. Allow the app to connect, tap **Sync 485**, and check a verified entry's sync status in Match History.

1. Search normally for a verified movie, such as **The Internship**, and choose its recorded quality. If that exact local file exists, it should use native local playback. If not, it should use the native **Download again** dialog.
2. Check another quality of the same movie. It must not inherit the restored quality's downloaded identity.
3. For **Big Little Lies S2E4**, check the separately recorded 480p and 1080p copies. A real lower-quality file must survive selection/sync of the higher-quality history entry.
4. Select episodes across multiple seasons. Check each resolved quality and size against the catalog, including an episode whose highest quality is lower than another episode's.
5. Run Sync twice, restart the app, and verify that confirmations, selected episodes, ordering, file paths, and native playback/missing-file handling persist.
6. Pause a genuine download, run Sync, and confirm that its task, progress, and file are retained before resuming it.
7. Run an exact-match check, inspect all three new groups, and try bulk verification. Cancel a scan and retry with the network unavailable; incomplete results must remain unverified.

**Not yet validated on-device:** this workspace has no Android device/emulator, and live catalog endpoints are outside its network allowlist. Actual catalog responses, storage permissions, native UI rendering, playback, and the Download again dialog still require this checklist on the user's installation.
