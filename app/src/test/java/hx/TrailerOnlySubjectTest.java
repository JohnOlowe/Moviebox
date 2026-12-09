package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * The user's "every episode shows 0 B and the download fails" report.
 *
 * Evidence (data/oneroom-db + current_moviebox_logs.txt, 2026-12-05): rank 2 of "Big Little Lies"
 * was linked to subjectId 1827142679541564408. The catalog lists that subject as type 2 with
 * hasResource:false, postTitle "Trailer-Big Little Lies" and seasons: []; every /resource call
 * answers successfully with no files, so "resource list ...: routed 0 items" and all three
 * episodes stay at size 0. The same user's real downloads for the same show used
 * 5209002732488643616 ("Big Little Lies S1-S2", hasResource:true, 2 seasons). The two subjects
 * have identical titles, years and posters, so title/year scoring alone cannot separate them.
 */
public class TrailerOnlySubjectTest {

    private static final String TRAILER_ONLY = "1827142679541564408";
    private static final String REAL = "5209002732488643616";

    /** Shape of the real /subject-api/get response for a trailer-only twin. */
    private static String trailerOnlyDetail() {
        try {
            return new JSONObject().put("code", 0).put("message", "ok").put("data", new JSONObject()
                    .put("subject", new JSONObject()
                            .put("subjectId", TRAILER_ONLY)
                            .put("subjectType", 2)
                            .put("title", "Big Little Lies")
                            .put("postTitle", "Trailer-Big Little Lies")
                            .put("releaseDate", "2017-02-19")
                            .put("hasResource", false))
                    .put("resource", new JSONObject().put("seasons", new JSONArray())
                            .put("source", "").put("uploadBy", ""))).toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static String realDetail() {
        try {
            return new JSONObject().put("code", 0).put("data", new JSONObject()
                    .put("subject", new JSONObject()
                            .put("subjectId", REAL)
                            .put("subjectType", 2)
                            .put("title", "Big Little Lies S1-S2")
                            .put("postTitle", "Amazing show about women")
                            .put("releaseDate", "2017-02-19")
                            .put("hasResource", true))
                    .put("resource", new JSONObject().put("seasons", new JSONArray()
                            .put(new JSONObject().put("se", 1).put("maxEp", 7)
                                    .put("resolutions", new JSONArray()
                                            .put(new JSONObject().put("resolution", 360).put("epNum", 7))))))).toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    /** The exact response the phone received: a success envelope with an empty resource list. */
    private static String emptyResourceList() {
        try {
            return new JSONObject().put("code", 0).put("data", new JSONObject()
                    .put("subjectId", TRAILER_ONLY).put("subjectType", 2)
                    .put("list", new JSONArray())
                    .put("collectionResolutions", new JSONArray())).toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static DownloadHistoryManager.CandidateSubject candidate(
            String sid, String title, int type, int capability) {
        DownloadHistoryManager.CandidateSubject c = new DownloadHistoryManager.CandidateSubject();
        c.subjectId = sid;
        c.title = title;
        c.subjectType = type;
        c.subjectTypeKnown = true;
        c.releaseDate = "2017-02-19";
        c.catalogCapability = capability;
        return c;
    }

    private static DownloadHistoryManager.HistoryEntry entry() {
        return new DownloadHistoryManager.HistoryEntry(
                2, "Big Little Lies", "Big Little Lies", "Big Little Lies", "", "2017", "",
                "TV Series", 0, 3, 1, 0, "352.9MB", 370124800L, "Not open", 0L, 100000L, "Set 2", "");
    }

    @Test public void trailerOnlyDetailIsDetectedAndRealDetailIsNot() {
        assertEquals(CatalogSubjectCapability.NO_RESOURCES,
                CatalogSubjectCapability.parseHasResource(trailerOnlyDetail()));
        assertEquals(CatalogSubjectCapability.HAS_RESOURCES,
                CatalogSubjectCapability.parseHasResource(realDetail()));
    }

    @Test public void errorsAndPartialBodiesAreUnknownNeverEmpty() {
        // A region refusal, an HTML notice page, a redirect and a truncated body are all
        // indistinguishable from "no files" if a missing flag were read as false.
        assertEquals(CatalogSubjectCapability.UNKNOWN, CatalogSubjectCapability.parseHasResource(null));
        assertEquals(CatalogSubjectCapability.UNKNOWN, CatalogSubjectCapability.parseHasResource(""));
        assertEquals(CatalogSubjectCapability.UNKNOWN, CatalogSubjectCapability.parseHasResource(
                "{\"code\":403,\"reason\":\"FORBIDDEN\",\"message\":\"Service not available in current region\"}"));
        assertEquals(CatalogSubjectCapability.UNKNOWN, CatalogSubjectCapability.parseHasResource(
                "<html><body>Service not available in current region</body></html>"));
        assertEquals(CatalogSubjectCapability.UNKNOWN, CatalogSubjectCapability.parseHasResource(
                "{\"code\":0,\"data\":{\"subject\":{\"subjectId\":\"" + TRAILER_ONLY + "\"}}}"));
        assertEquals(CatalogSubjectCapability.UNKNOWN, CatalogSubjectCapability.parseHasResource(
                "{\"code\":0,\"data\":{\"subject\":{\"hasResource\":\"false\"}}}"));
        assertFalse(CatalogSubjectCapability.blocksDownloads(CatalogSubjectCapability.UNKNOWN));
        assertTrue(CatalogSubjectCapability.blocksDownloads(CatalogSubjectCapability.NO_RESOURCES));
    }

    @Test public void emptyResourceListIsRecognisedAsAnEmptyCatalogNotANetworkFailure() {
        HistoryResources.Page page = HistoryResources.parse(emptyResourceList(), TRAILER_ONLY);
        assertTrue("a successful envelope with an empty list is a valid response", page.valid);
        assertTrue("but it proves the subject owns no files", page.catalogEmpty);
        assertTrue(page.resources.isEmpty());
    }

    @Test public void aTruncatedOrVolumeDeclaringPageIsNotCalledEmpty() {
        // An empty first page of a real catalog must not disable a working rank.
        String withVolume;
        try {
            withVolume = new JSONObject().put("code", 0).put("data", new JSONObject()
                    .put("subjectId", REAL).put("subjectType", 2)
                    .put("totalEpisode", 14).put("list", new JSONArray())).toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
        assertFalse(HistoryResources.parse(withVolume, REAL).catalogEmpty);
        assertEquals(0, HistoryResources.parse("{\"code\":500}", TRAILER_ONLY).resources.size());
        assertFalse(HistoryResources.parse("{\"code\":500}", TRAILER_ONLY).catalogEmpty);
    }

    @Test public void resolverReportsTheEmptyCatalogInsteadOfRetryingForever() {
        HistoryResourceResolver.Result result = HistoryResourceResolver.resolve(TRAILER_ONLY,
                java.util.Arrays.asList(new int[]{1, 1}, new int[]{1, 2}, new int[]{1, 3}), 0, true,
                new HistoryResourceResolver.Source() {
                    @Override public HistoryResources.Page fetch(String sid, int q, String page, int start) {
                        return HistoryResources.parse(emptyResourceList(), sid);
                    }
                    @Override public boolean cancelled() { return false; }
                });
        assertTrue(result.catalogEmpty);
        assertFalse(result.complete);
        assertTrue(result.resources.isEmpty());
        assertFalse("must not claim files were synced", result.message.contains("synced"));
    }

    @Test public void aRealCatalogStillResolvesSoTheGateCannotBlockValidRanks() {
        final String body;
        try {
            body = new JSONObject().put("code", 0).put("data", new JSONObject()
                    .put("subjectId", REAL).put("subjectType", 2)
                    .put("collectionResolutions", new JSONArray()
                            .put(new JSONObject().put("resolution", 1080))
                            .put(new JSONObject().put("resolution", 720)))
                    .put("list", new JSONArray()
                            .put(new JSONObject().put("subjectId", REAL).put("resourceId", "r1-1080")
                                    .put("postId", "p1").put("se", 1).put("ep", 1).put("resolution", 1080)
                                    .put("size", 586200567).put("downloadUrl", "https://cdn.example.test/1.mp4"))
                            .put(new JSONObject().put("subjectId", REAL).put("resourceId", "r2-1080")
                                    .put("postId", "p2").put("se", 1).put("ep", 2).put("resolution", 1080)
                                    .put("size", 687016980).put("downloadUrl", "https://cdn.example.test/2.mp4")))).toString();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
        HistoryResources.Page page = HistoryResources.parse(body, REAL);
        assertTrue(page.valid);
        assertFalse(page.catalogEmpty);
        assertEquals(2, page.resources.size());
        HistoryResourceResolver.Result result = HistoryResourceResolver.resolve(REAL,
                java.util.Arrays.asList(new int[]{1, 1}, new int[]{1, 2}), 0, true,
                new HistoryResourceResolver.Source() {
                    @Override public HistoryResources.Page fetch(String sid, int q, String page2, int start) {
                        return HistoryResources.parse(body, sid);
                    }
                    @Override public boolean cancelled() { return false; }
                });
        assertFalse(result.catalogEmpty);
        assertEquals(2, result.resources.size());
    }

    @Test public void anExactResourceBearingTwinIsPreferredOverTheTrailerTwin() {
        List<DownloadHistoryManager.CandidateSubject> candidates = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        candidates.add(candidate(TRAILER_ONLY, "Big Little Lies", 2, CatalogSubjectCapability.NO_RESOURCES));
        candidates.add(candidate(REAL, "Big Little Lies", 2, CatalogSubjectCapability.HAS_RESOURCES));
        List<DownloadHistoryManager.CandidateSubject> usable =
                DownloadHistoryManager.preferResourceBearingExact(entry(), candidates);
        assertEquals(1, usable.size());
        assertEquals(REAL, usable.get(0).subjectId);
    }

    @Test public void anUnknownTwinIsKeptBecauseItMayBeTheOnlyUsableEntry() {
        List<DownloadHistoryManager.CandidateSubject> candidates = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        candidates.add(candidate(TRAILER_ONLY, "Big Little Lies", 2, CatalogSubjectCapability.NO_RESOURCES));
        candidates.add(candidate("999", "Big Little Lies", 2, CatalogSubjectCapability.UNKNOWN));
        List<DownloadHistoryManager.CandidateSubject> usable =
                DownloadHistoryManager.preferResourceBearingExact(entry(), candidates);
        assertEquals(1, usable.size());
        assertEquals("999", usable.get(0).subjectId);
    }

    @Test public void everyExactMatchBeingEmptyIsReportedRatherThanTreatedAsAResult() {
        List<DownloadHistoryManager.CandidateSubject> candidates = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        candidates.add(candidate(TRAILER_ONLY, "Big Little Lies", 2, CatalogSubjectCapability.NO_RESOURCES));
        assertTrue(DownloadHistoryManager.exactMatchesAreAllEmpty(entry(), candidates));
        candidates.add(candidate(REAL, "Big Little Lies", 2, CatalogSubjectCapability.HAS_RESOURCES));
        assertFalse(DownloadHistoryManager.exactMatchesAreAllEmpty(entry(), candidates));
    }

    @Test public void exactAssessmentWillNotAutoVerifyATrailerOnlySubject() {
        List<DownloadHistoryManager.CandidateSubject> candidates = new ArrayList<DownloadHistoryManager.CandidateSubject>();
        candidates.add(candidate(TRAILER_ONLY, "Big Little Lies", 2, CatalogSubjectCapability.NO_RESOURCES));
        HistoryMatchPolicy.Assessment empty = HistoryMatchPolicy.assess(
                "Big Little Lies", 2, "2017", candidates, true);
        assertEquals(1, empty.exactCount);
        assertFalse("verifying an empty catalog entry is what produced 0-byte rows", empty.safe);

        candidates.add(candidate(REAL, "Big Little Lies", 2, CatalogSubjectCapability.HAS_RESOURCES));
        HistoryMatchPolicy.Assessment withTwin = HistoryMatchPolicy.assess(
                "Big Little Lies", 2, "2017", candidates, true);
        assertEquals(1, withTwin.exactCount);
        assertTrue(withTwin.safe);
        assertEquals(REAL, withTwin.unique.subjectId);
    }

    @Test public void capabilitySurvivesTheMatchRecordRoundTrip() {
        DownloadHistoryManager.MatchRecord rec = new DownloadHistoryManager.MatchRecord();
        rec.subjectId = TRAILER_ONLY;
        rec.matchedTitle = "Big Little Lies";
        rec.matchedSubjectType = 2;
        rec.userConfirmed = true;
        rec.catalogCapability = CatalogSubjectCapability.NO_RESOURCES;
        rec.catalogAlternateAvailable = true;
        rec.catalogAlternateTitle = "Big Little Lies S1-S2";
        DownloadHistoryManager.MatchRecord restored = DownloadHistoryManager.MatchRecord.fromJson(rec.toJson().toString());
        assertNotNull(restored);
        assertEquals(CatalogSubjectCapability.NO_RESOURCES, restored.catalogCapability);
        assertTrue(restored.catalogAlternateAvailable);
        assertEquals("Big Little Lies S1-S2", restored.catalogAlternateTitle);
    }
}
