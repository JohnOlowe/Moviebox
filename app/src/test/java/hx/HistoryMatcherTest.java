package hx;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;

import static org.junit.Assert.*;

/** Measure of Revenge reproduction, request-count performance contracts, and cache/cancellation safety. */
public class HistoryMatcherTest {
    private static final String SID = "3749351465513533688";
    private static final String TITLE = "Measure of Revenge";
    private final List<Request> requests = Collections.synchronizedList(new ArrayList<Request>());
    private final AtomicInteger detailCalls = new AtomicInteger(), resourceCalls = new AtomicInteger(), searchCalls = new AtomicInteger();
    private final AtomicReference<Call> running = new AtomicReference<Call>();
    private volatile CountDownLatch entered, release;
    private volatile boolean searchFail, emptySearch, detailWithoutQualities, resourceFail, v2Fail, v1Fail;
    private volatile boolean singleQualityWithoutSize;
    private volatile boolean purpleHeartsSecondHitShape;
    private volatile boolean countdownPaginationShape;
    private volatile String searchResponseOverride;
    private OkHttpClient client;
    private Method patch;

    static JSONObject resource(int quality, long bytes) throws Exception {
        return new JSONObject().put("resourceId", "resource-" + quality).put("postId", "post")
                .put("se", 0).put("ep", 0).put("resolution", quality).put("size", bytes)
                .put("resourceLink", "https://cdn.example.test/notice.mp4");
    }
    static String detail(boolean qualities) throws Exception {
        JSONObject subject = new JSONObject().put("subjectId", SID).put("title", TITLE).put("subjectType", 1)
                .put("releaseDate", "2022-06-06").put("description", "Synthetic matcher fixture")
                .put("trailer", new JSONObject().put("videoAddress", new JSONObject().put("url", "https://cdn.example.test/notice.mp4")));
        if (qualities) subject.put("resourceDetectors", new JSONArray().put(new JSONObject().put("type", 0)
                .put("resolutionList", new JSONArray().put(resource(480, 370000000)).put(resource(720, 605000000)))));
        return new JSONObject().put("code", 0).put("data", new JSONObject().put("subject", subject)).toString();
    }
    static DownloadHistoryManager.CandidateSubject candidate() {
        DownloadHistoryManager.CandidateSubject candidate = new DownloadHistoryManager.CandidateSubject();
        candidate.subjectId = SID; candidate.title = TITLE; candidate.subjectType = 1; candidate.subjectTypeKnown = true;
        return candidate;
    }
    private static Field field(Class<?> owner, String name) throws Exception {
        Field f = owner.getDeclaredField(name); f.setAccessible(true); return f;
    }
    @Before public void setup() throws Exception {
        HistoryMatcherCatalog.clear(); DownloadResourceMetadata.clear();
        patch = AppPatch.class.getDeclaredMethod("intercept", Interceptor.Chain.class); patch.setAccessible(true);
        client = new OkHttpClient.Builder().addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                try { return (Response) patch.invoke(null, chain); }
                catch (InvocationTargetException e) { throw new IOException(e.getCause()); }
                catch (Exception e) { throw new IOException(e); }
            }
        }).addInterceptor(new Interceptor() {
            @Override public Response intercept(Chain chain) throws IOException {
                Request request = chain.request(); requests.add(request); running.set(chain.call());
                if (HistoryMatcherRequests.isMetadata(request)) {
                    assertTrue(chain.connectTimeoutMillis() <= 12000); assertTrue(chain.readTimeoutMillis() <= 12000);
                    assertTrue(chain.call().timeout().timeoutNanos() <= TimeUnit.SECONDS.toNanos(12));
                }
                CountDownLatch gate = release;
                if (gate != null) {
                    entered.countDown();
                    try { if (!gate.await(4, TimeUnit.SECONDS)) throw new IOException("Fixture release timeout"); }
                    catch (InterruptedException e) { throw new IOException(e); }
                }
                try {
                    String path = request.url().encodedPath();
                    if (path.contains("/search")) {
                        searchCalls.incrementAndGet();
                        boolean suggest = path.endsWith("/search-suggest"), v2 = path.endsWith("/v2");
                        if (suggest) {
                            assertEquals("GET", request.method());
                            assertEquals("24", request.url().queryParameter("perPage"));
                            assertEquals("1", request.url().queryParameter("resultMode"));
                        } else {
                            Buffer buffer = new Buffer(); request.body().writeTo(buffer);
                            JSONObject query = new JSONObject(buffer.readUtf8());
                            assertFalse(query.has("tabId"));
                            assertTrue(query.getInt("page") >= 1);
                            if (!countdownPaginationShape) assertEquals(1, query.getInt("page"));
                            // Reject the old optimization's 24-item V2 request; native V2 is 10, live V1 caps at 20.
                            if (v2 && query.getInt("perPage") != 10) return json(request, 400, "{\"code\":400}");
                            if (!v2 && query.getInt("perPage") > 20) return json(request, 400, "{\"code\":400,\"reason\":\"LIMIT_EXCEED\",\"message\":\"Up to 20\"}");
                            assertEquals(v2 ? 10 : 20, query.getInt("perPage"));
                            if (v2) assertFalse(query.has("subjectType"));
                            else { assertTrue(query.has("subjectType")); assertEquals(1, query.getInt("resultMode")); }
                            if (countdownPaginationShape) {
                                String kw = query.optString("keyword", "");
                                int pg = query.optInt("page", 1);
                                if ("Countdown 1967".equalsIgnoreCase(kw)) {
                                    // Live catalog returns modern Countdown hits without 1966..1968 for "Countdown 1967"
                                    JSONObject mod = new JSONObject().put("subjectId", "9001").put("title", "Countdown")
                                            .put("subjectType", 1).put("releaseDate", "2019-10-24");
                                    JSONObject grp = new JSONObject().put("showMore", false).put("subjects", new JSONArray().put(mod));
                                    return json(request, 200, new JSONObject().put("code", 0)
                                            .put("data", new JSONObject().put("results", new JSONArray().put(grp))).toString());
                                }
                                if (v2 && pg == 1) {
                                    JSONArray p1 = new JSONArray();
                                    p1.put(new JSONObject().put("subjectId", "8000").put("title", "Countdown")
                                            .put("subjectType", 2).put("releaseDate", "2025-06-25"));
                                    for (int idx = 1; idx < 10; idx++) {
                                        p1.put(new JSONObject().put("subjectId", "800" + idx).put("title", "Countdown")
                                                .put("subjectType", 1).put("releaseDate", "201" + idx + "-01-01"));
                                    }
                                    JSONObject grp = new JSONObject().put("showMore", true).put("moreTabId", "MovieTV").put("subjects", p1);
                                    return json(request, 200, new JSONObject().put("code", 0)
                                            .put("data", new JSONObject().put("results", new JSONArray().put(grp))).toString());
                                }
                                if (v2 && pg == 2) {
                                    JSONArray p2 = new JSONArray();
                                    p2.put(new JSONObject().put("subjectId", "8011").put("title", "The Final Countdown")
                                            .put("subjectType", 1).put("releaseDate", "1980-08-01"));
                                    p2.put(new JSONObject().put("subjectId", "2511920294604982760").put("title", "Countdown")
                                            .put("subjectType", 1).put("releaseDate", "1968-02-01")
                                            .put("description", "In 1968, NASA races to land an American civilian on the Moon."));
                                    JSONObject grp = new JSONObject().put("showMore", false).put("moreTabId", "MovieTV").put("subjects", p2);
                                    return json(request, 200, new JSONObject().put("code", 0)
                                            .put("data", new JSONObject().put("results", new JSONArray().put(grp))).toString());
                                }
                                return json(request, 200, "{\"code\":0,\"data\":{\"items\":[],\"pager\":{\"hasMore\":false}}}");
                            }
                        }
                        if (searchFail || v2 && v2Fail || !suggest && !v2 && v1Fail) return json(request, 503, "{}");
                        if (searchResponseOverride != null) return json(request, 200, searchResponseOverride);
                        if (emptySearch) return json(request, 200, "{\"code\":0,\"data\":{\"results\":[]}}");
                        JSONObject subject = new JSONObject().put("subjectId", SID).put("title", TITLE).put("subjectType", 1);
                        JSONObject group = new JSONObject().put("subjects", new JSONArray().put(subject));
                        JSONObject data = new JSONObject().put("results", new JSONArray().put(group));
                        return json(request, 200, new JSONObject().put("code", 0).put("data", data).toString());
                    }
                    if (path.endsWith("/get")) {
                        detailCalls.incrementAndGet();
                        if (purpleHeartsSecondHitShape) {
                            JSONObject subject = new JSONObject().put("subjectId", SID).put("title", "Purple Hearts")
                                    .put("subjectType", 1).put("releaseDate", "2022-07-29")
                                    .put("resolutions", new JSONArray().put(new JSONObject().put("resolution", 1080).put("epNum", 1)));
                            JSONObject detector = new JSONObject().put("type", 0).put("postId", "1653520877185106576")
                                    .put("subjectId", SID).put("totalEpisode", 1)
                                    .put("totalSize", "1580496280").put("firstSize", "1580496280")
                                    .put("resourceId", "1514605225888339040")
                                    .put("resourceLink", "https://www.extto.com//93a63b5bdc51319e5700545440ec00ee/Purple Hearts-en-1080P-h265")
                                    .put("downloadUrl", "https://bcdn.hakunaymatata.com/resource/h265/47eaecd34e24f17d9ab19ff5011eb3ff.mp4?sign=abc")
                                    .put("resolutionList", new JSONArray());
                            JSONObject data = new JSONObject().put("subject", subject)
                                    .put("resourceDetectors", new JSONArray().put(detector));
                            return json(request, 200, new JSONObject().put("code", 0).put("data", data).toString());
                        }
                        if (singleQualityWithoutSize) {
                            JSONObject data = new JSONObject().put("subject", new JSONObject().put("subjectId", SID)
                                    .put("title", TITLE).put("subjectType", 1))
                                    .put("collectionResolutions", new JSONArray().put(720));
                            return json(request, 200, new JSONObject().put("code", 0).put("data", data).toString());
                        }
                        return json(request, 200, detail(!detailWithoutQualities));
                    }
                    if (path.endsWith("/resource")) {
                        resourceCalls.incrementAndGet();
                        // Live MovieBox /subject-api/resource rejects perPage > 20 or range > 20 with HTTP 400 "exceed limit".
                        String perPageParam = request.url().queryParameter("perPage");
                        if (perPageParam != null && Integer.parseInt(perPageParam) > 20) {
                            return json(request, 400, "{\"code\":400,\"message\":\"exceed limit\"}");
                        }
                        String startParam = request.url().queryParameter("startPosition");
                        String endParam = request.url().queryParameter("endPosition");
                        if (startParam != null && endParam != null
                                && (Integer.parseInt(endParam) - Integer.parseInt(startParam) + 1) > 20) {
                            return json(request, 400, "{\"code\":400,\"message\":\"exceed limit\"}");
                        }
                        // Reproduce the reported mismatch: quality=0 discovery fails, despite the detail card's choices.
                        if (resourceFail || "0".equals(request.url().queryParameter("resolution"))) return json(request, 400, "{\"code\":400}");
                        if (purpleHeartsSecondHitShape) {
                            JSONObject phRes = new JSONObject().put("resourceId", "1514605225888339040")
                                    .put("postId", "1653520877185106576").put("se", 0).put("ep", 0)
                                    .put("resolution", 1080).put("size", "1580496280")
                                    .put("resourceLink", "https://bcdn.hakunaymatata.com/resource/h265/47eaecd34e24f17d9ab19ff5011eb3ff.mp4?sign=abc");
                            return json(request, 200, new JSONObject().put("code", 0).put("data", new JSONObject()
                                    .put("subjectId", SID).put("subjectType", 1).put("totalEpisode", 1).put("totalSize", "1580496280")
                                    .put("list", new JSONArray().put(phRes))
                                    .put("pager", new JSONObject().put("hasMore", false))).toString());
                        }
                        JSONObject singleMovieResource = resource(720, 721000000L)
                                .put("resourceLink", "https://cdn.example.test/full-movie.mp4");
                        JSONArray catalogResources = singleQualityWithoutSize
                                ? new JSONArray().put(singleMovieResource)
                                : new JSONArray().put(resource(480, 370000000)).put(resource(720, 605000000));
                        JSONArray catalogChoices = singleQualityWithoutSize
                                ? new JSONArray().put(720) : new JSONArray().put(480).put(720);
                        return json(request, 200, new JSONObject().put("code", 0).put("data", new JSONObject()
                                .put("subjectId", SID).put("subjectType", 1).put("releaseDate", "2022-06-06")
                                .put("list", catalogResources)
                                .put("collectionResolutions", catalogChoices)
                                .put("pager", new JSONObject().put("hasMore", false))).toString());
                    }
                    throw new IOException("Unexpected fixture path");
                } catch (Exception e) { throw new IOException(e); }
            }
        }).build();
        CloudFrontPlayInfoClient.init(client, HttpUrl.parse("https://matcher.example.test/"));
        field(CloudFrontPlayInfoClient.class, "signerProbed").setBoolean(null, true);
        field(CloudFrontPlayInfoClient.class, "signMethod").set(null, null);
    }
    @After public void close() {
        if (release != null) release.countDown();
        client.connectionPool().evictAll(); client.dispatcher().executorService().shutdownNow();
        HistoryMatcherCatalog.clear();
    }
    private static Response json(Request request, int code, String raw) {
        return new Response.Builder().request(request).protocol(Protocol.HTTP_1_1).code(code).message("fixture")
                .body(ResponseBody.create(MediaType.parse("application/json"), raw)).build();
    }

    @Test public void measureOfRevengeRecordHasTwoFilesButNoPerFileQuality() throws Exception {
        // Read the shipped asset, not the repo-root copy that used to sit beside it: the two
        // blobs were byte-identical, and the redundant root copy was dropped from this branch.
        JSONArray records = new JSONArray(new String(Files.readAllBytes(Paths.get("app/src/main/assets/download_history.json")), StandardCharsets.UTF_8));
        JSONObject record = null;
        for (int i = 0; i < records.length(); i++) if (records.getJSONObject(i).getInt("rank") == 70) record = records.getJSONObject(i);
        assertNotNull(record); assertEquals(TITLE, record.getString("title")); assertTrue(record.isNull("resolution"));
        assertEquals(2, record.getInt("episodes")); assertEquals("930.2MB", record.getString("size"));
        assertEquals(0, DownloadHistoryManager.movieQuality(HistoryRecoveryTest.entry(TITLE, 0, "Movie (Multi-file)"), new DownloadHistoryManager.MatchRecord()));
    }

    @Test public void singleMovieQualityWithUndeclaredSizeIsEnrichedFromItsResource() throws Exception {
        singleQualityWithoutSize = true;
        DownloadHistoryManager.CandidateSubject candidate = candidate();
        HistoryMatcherCatalog.enrich(candidate, false);
        assertEquals(1, candidate.catalogQualities.choices().size());
        assertEquals(721000000L, candidate.catalogQualities.get(720).size);
        assertEquals("720P: " + DownloadHistoryManager.formatBytes(721000000L), candidate.resolutionSummary);
        assertEquals(1, detailCalls.get()); assertEquals(1, resourceCalls.get());
        HistoryMatcherCatalog.enrich(candidate, false);
        assertEquals(1, resourceCalls.get());
    }

    @Test public void purpleHeartsSecondHitSingleQualityShowsFormattedByteSizeAndSyncs() throws Exception {
        purpleHeartsSecondHitShape = true;
        DownloadHistoryManager.CandidateSubject candidate = candidate();
        candidate.title = "Purple Hearts";
        HistoryMatcherCatalog.enrich(candidate, false);
        assertEquals(1, candidate.catalogQualities.choices().size());
        assertEquals(1580496280L, candidate.catalogQualities.get(1080).size);
        assertEquals("1080P: " + DownloadHistoryManager.formatBytes(1580496280L), candidate.resolutionSummary);
        HistoryResources.Page cached = HistoryMatcherCatalog.cachedMovieResources(SID, 1080);
        assertNotNull(cached);
        assertEquals(1, cached.resources.size());
        assertEquals("1514605225888339040", cached.resources.get(0).resourceId);
        assertEquals(1580496280L, cached.resources.get(0).size);
    }

    @Test public void displayed480And720ChoicesAreReusableWithoutASecondRequest() {
        DownloadHistoryManager.CandidateSubject candidate = candidate();
        HistoryMatcherCatalog.enrich(candidate, false);
        assertTrue(candidate.resolutionSummary.contains("480P")); assertTrue(candidate.resolutionSummary.contains("720P"));
        for (int i = 0; i < 5; i++) {
            HistoryCatalogQualities choices = HistoryMatcherCatalog.available(candidate);
            assertEquals(2, choices.choices().size()); assertEquals(370000000L, choices.get(480).size); assertEquals(605000000L, choices.get(720).size);
        }
        assertEquals(1, detailCalls.get()); assertEquals(0, resourceCalls.get());
        assertTrue(HistoryMatcherRequests.isMetadata(requests.get(0)));
    }

    @Test public void selectedMovieCanSyncFromTheAlreadyLoadedExactResource() {
        HistoryMatcherCatalog.enrich(candidate(), false);
        HistoryResourceResolver.Result result = HistoryResourceResolver.resolve(SID, Collections.singletonList(new int[]{0, 0}), 720, false,
                new HistoryResourceResolver.Source() {
                    @Override public boolean cancelled() { return false; }
                    @Override public HistoryResources.Page fetch(String sid, int quality, String page, int start) {
                        assertEquals(720, quality); return HistoryMatcherCatalog.cachedMovieResources(sid, quality);
                    }
                });
        assertTrue(result.complete); assertEquals("resource-720", result.resources.get("0:0").resourceId);
        assertEquals(605000000L, result.resources.get("0:0").size);
        assertEquals(1, detailCalls.get()); assertEquals(0, resourceCalls.get());
    }

    @Test public void exactMovieSelectionDoesNotDependOnQualityZeroDiscovery() {
        final List<Integer> qualities = new ArrayList<Integer>();
        HistoryResourceResolver.Result result = HistoryResourceResolver.resolve("subject", Collections.singletonList(new int[]{0, 0}), 720, false,
                new HistoryResourceResolver.Source() {
                    @Override public boolean cancelled() { return false; }
                    @Override public HistoryResources.Page fetch(String sid, int quality, String page, int start) {
                        qualities.add(quality);
                        return quality == 0 ? null : HistoryRecoveryTest.page(HistoryRecoveryTest.resource("exact", 0, 0, 720, 123456));
                    }
                });
        assertTrue(result.complete); assertEquals(Collections.singletonList(720), qualities);
    }

    @Test public void movieResourceRequestUsesMovieCoordinatesAndSelectedQuality() {
        String raw = CloudFrontPlayInfoClient.fetchHistoryResourcePage(SID, 720, "1", 1, false);
        assertNotNull(raw); Request request = requests.get(0);
        assertEquals("720", request.url().queryParameter("resolution"));
        assertEquals("0", request.url().queryParameter("se")); assertEquals("0", request.url().queryParameter("epFrom"));
        assertEquals("0", request.url().queryParameter("epTo"));
    }

    @Test public void cardResourceFallbackUsesTheSameMovieEndpointNotBrokenDiscovery() {
        detailWithoutQualities = true;
        DownloadHistoryManager.CandidateSubject candidate = candidate(); HistoryMatcherCatalog.enrich(candidate, false);
        assertEquals(2, HistoryMatcherCatalog.available(candidate).choices().size());
        assertEquals(1, detailCalls.get()); assertEquals(1, resourceCalls.get());
        Request resource = requests.get(requests.size() - 1);
        assertNull(resource.url().queryParameter("resolution")); assertEquals("0", resource.url().queryParameter("se"));
        assertEquals("0", resource.url().queryParameter("ep"));
    }

    @Test public void metadataFailureCannotEraseAlreadyLoadedChoices() throws Exception {
        DownloadHistoryManager.CandidateSubject candidate = candidate();
        candidate.setQualities(HistoryCatalogQualities.parse(detail(true), SID));
        detailWithoutQualities = true; resourceFail = true;
        HistoryMatcherCatalog.enrich(candidate, true);
        assertNotNull(HistoryMatcherCatalog.available(candidate).get(480)); assertNotNull(candidate.catalogQualities.get(720));
    }

    @Test public void repeatedSearchUsesCacheAndReturnsIndependentCandidateObjects() {
        HistoryMatcherCatalog.SearchResult first = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false);
        assertEquals(1, first.candidates.size()); assertFalse(first.cached);
        first.candidates.get(0).title = "locally edited";
        HistoryMatcherCatalog.SearchResult second = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false);
        assertTrue(second.cached); assertEquals(TITLE, second.candidates.get(0).title); assertEquals(1, searchCalls.get());
        HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), true);
        assertEquals(2, searchCalls.get());
    }

    @Test public void failedSearchIsNotCachedAsNoMatches() {
        searchFail = true;
        assertFalse(HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false).validResponse);
        assertEquals(3, searchCalls.get()); searchFail = false; emptySearch = true;
        assertTrue(HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false).validResponse);
        assertEquals(6, searchCalls.get()); emptySearch = false;
        assertEquals(1, HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false).candidates.size());
        assertEquals(7, searchCalls.get());
    }

    @Test public void v2MatchesNativePayloadAndStopsWithoutRedundantFallbacks() {
        HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), true);
        assertEquals(1, result.candidates.size()); assertTrue(result.validResponse);
        assertEquals(1, requests.size()); assertTrue(requests.get(0).url().encodedPath().endsWith("/search/v2"));
    }

    @Test public void v2FailureFallsBackToNativeCompatibleV1() {
        v2Fail = true;
        HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(TITLE, 1, "", new HistoryMatcherRequests.Operation(), true);
        assertEquals(1, result.candidates.size()); assertTrue(result.validResponse);
        assertEquals(2, requests.size()); assertTrue(requests.get(1).url().encodedPath().endsWith("/search"));
    }

    @Test public void searchSuggestionsSurvivePostEndpointFailures() {
        v2Fail = true; v1Fail = true;
        HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), true);
        assertEquals(1, result.candidates.size()); assertTrue(result.validResponse);
        assertEquals(3, requests.size()); assertEquals("GET", requests.get(2).method());
        assertFalse(HistoryMatchPolicy.assess(TITLE, 1, "", result.candidates, false).safe);
    }

    @Test public void serviceErrorsAreNotMisreportedAsBadUserInternetOrCachedEmptyResults() {
        searchFail = true;
        HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), true);
        assertFalse(result.validResponse); assertTrue(result.message.contains("HTTP 503"));
        assertFalse(result.message.contains("connection"));
        searchFail = false;
        assertEquals(1, HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false).candidates.size());
    }

    @Test public void malformedAndApplicationErrorResponsesHaveUsefulSafeDiagnostics() {
        for (String raw : new String[]{"not json", "{\"code\":401,\"msg\":\"token=secret\"}", "{\"code\":0,\"data\":{\"surprise\":true}}"}) {
            searchResponseOverride = raw;
            HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), true);
            assertFalse(result.validResponse); assertFalse(result.message.isEmpty());
            assertFalse(result.message.contains("secret")); assertFalse(result.message.contains("connection"));
            assertTrue(result.message.contains(raw.contains("401") ? "catalog error 401"
                    : raw.startsWith("{") ? "unrecognized catalog response" : "invalid catalog response"));
        }
    }

    @Test public void observedNormalSearchResultsAreLabeledAndNeverProveUniqueMatching() throws Exception {
        Field live = field(DownloadHistoryManager.class, "LIVE_SEARCH_RESPONSES");
        List<String> saved = (List<String>) live.get(null);
        String raw = "{\"data\":{\"items\":[{\"subjectId\":\"" + SID + "\",\"title\":\"" + TITLE + "\",\"subjectType\":1}]}}";
        try {
            saved.clear(); DownloadHistoryManager.recordLiveSearchResponse(raw); searchFail = true;
            HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), true);
            assertEquals(1, result.candidates.size()); assertFalse(result.validResponse);
            assertTrue(result.message.contains("recent normal-search"));
            assertFalse(HistoryMatchPolicy.assess(TITLE, 1, "", result.candidates, false).safe);
            searchFail = false;
            assertFalse(HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false).cached);
        } finally { saved.clear(); }
    }

    @Test public void staleSearchCancellationCancelsTheActualHttpCallAndSkipsFallbacks() throws Exception {
        entered = new CountDownLatch(1); release = new CountDownLatch(1);
        final HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
        ExecutorService worker = Executors.newSingleThreadExecutor();
        try {
            Future<HistoryMatcherCatalog.SearchResult> result = worker.submit(new Callable<HistoryMatcherCatalog.SearchResult>() {
                @Override public HistoryMatcherCatalog.SearchResult call() { return HistoryMatcherCatalog.search(TITLE, 0, "alias", operation, false); }
            });
            assertTrue(entered.await(2, TimeUnit.SECONDS)); operation.cancel();
            assertTrue(running.get().isCanceled()); release.countDown();
            assertTrue(result.get(2, TimeUnit.SECONDS).candidates.isEmpty()); assertEquals(1, requests.size());
        } finally { release.countDown(); worker.shutdownNow(); }
    }

    @Test public void alreadyCancelledOperationMakesNoRequestAndRejectsLateRegistrations() {
        HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation(); operation.cancel();
        assertTrue(HistoryMatcherCatalog.search(TITLE, 0, "", operation, false).candidates.isEmpty());
        Call late = client.newCall(new Request.Builder().url("https://matcher.example.test/get").build());
        assertFalse(operation.register(late)); assertTrue(late.isCanceled()); assertEquals(0, requests.size());
    }

    @Test public void parallelDetailRequestsCoalesceAndDoNotBlockOtherCacheKeys() throws Exception {
        entered = new CountDownLatch(1); release = new CountDownLatch(1);
        ExecutorService workers = Executors.newFixedThreadPool(3);
        final DownloadHistoryManager.CandidateSubject first = candidate(), second = candidate();
        try {
            Future<?> a = workers.submit(new Runnable() { @Override public void run() { HistoryMatcherCatalog.enrich(first, false); } });
            assertTrue(entered.await(2, TimeUnit.SECONDS));
            Future<?> b = workers.submit(new Runnable() { @Override public void run() { HistoryMatcherCatalog.enrich(second, false); } });
            Future<HistoryCatalogQualities> peek = workers.submit(new Callable<HistoryCatalogQualities>() {
                @Override public HistoryCatalogQualities call() { return HistoryMatcherCatalog.available(candidate()); }
            });
            assertTrue(peek.get(1, TimeUnit.SECONDS).isEmpty()); release.countDown();
            a.get(2, TimeUnit.SECONDS); b.get(2, TimeUnit.SECONDS);
            assertEquals(1, detailCalls.get()); assertEquals(2, first.catalogQualities.choices().size()); assertEquals(2, second.catalogQualities.choices().size());
        } finally { release.countDown(); workers.shutdownNow(); }
    }

    @Test public void boundedCacheExpiresAndEvictsLeastRecentlyUsedEntries() {
        final long[] time = {0};
        HistoryMatcherCache<String> cache = new HistoryMatcherCache<String>(2, 100, new HistoryMatcherCache.Clock() {
            @Override public long now() { return time[0]; }
        });
        cache.put("a", "A"); cache.put("b", "B"); assertEquals("A", cache.get("a")); cache.put("c", "C");
        assertNull(cache.get("b")); assertEquals("A", cache.get("a")); time[0] = 100; assertNull(cache.get("a")); assertNull(cache.get("c"));
    }

    @Test public void cacheFailuresDoNotPoisonFutureLoads() {
        HistoryMatcherCache<String> cache = new HistoryMatcherCache<String>(2, 1000);
        assertNull(cache.getOrLoad("key", new Callable<String>() { @Override public String call() { throw new IllegalStateException("offline"); } }));
        assertEquals("recovered", cache.getOrLoad("key", new Callable<String>() { @Override public String call() { return "recovered"; } }));
    }

    @Test public void parserSupportsVisibleChoiceSchemasAndScopesTheSubject() throws Exception {
        for (String shape : new String[]{"downloads", "list", "resolutionList"}) {
            String json = new JSONObject().put("code", 0).put("data", new JSONObject().put("subjectId", SID)
                    .put(shape, new JSONArray().put(resource(480, 123)).put(resource(720, 456)))).toString();
            HistoryCatalogQualities parsed = HistoryCatalogQualities.parse(json, SID);
            assertEquals(2, parsed.choices().size()); assertEquals(456, parsed.get(720).size);
            assertTrue(HistoryCatalogQualities.parse(json, "another-subject").isEmpty());
        }
        assertTrue(HistoryCatalogQualities.parse("{\"code\":500,\"data\":{\"collectionResolutions\":[480,720]}}", SID).isEmpty());
        HistoryCatalogQualities declarations = HistoryCatalogQualities.parse("{\"data\":{\"collectionResolutions\":[480,720]}}", SID);
        assertEquals(2, declarations.choices().size()); assertEquals(0, declarations.get(480).size);
        assertTrue(declarations.hasMissingSizes());
        HistoryCatalogQualities sized = HistoryCatalogQualities.parse("{\"data\":{\"collectionResolutions\":[{\"resolution\":720,\"averageSize\":688500000}]}}", SID);
        assertFalse(sized.hasMissingSizes());
    }

    @Test public void ambiguousEpisodeSizesAreNotDisplayedAsOneFilesSize() throws Exception {
        JSONObject data = new JSONObject().put("list", new JSONArray().put(resource(720, 100))
                .put(resource(720, 200)).put(resource(720, 300)));
        HistoryCatalogQualities choices = HistoryCatalogQualities.parse(new JSONObject().put("data", data).toString(), SID);
        assertNotNull(choices.get(720)); assertEquals(0, choices.get(720).size);
        HistoryCatalogQualities oneEpisode = HistoryCatalogQualities.parse(new JSONObject().put("list", new JSONArray().put(resource(720, 300))).toString(), SID);
        assertEquals(0, choices.merge(oneEpisode).get(720).size);
    }

    @Test public void explicitSavedQualityRoundTripsWithoutGuessingFromTheGroupSize() throws Exception {
        DownloadHistoryManager.MatchRecord match = new DownloadHistoryManager.MatchRecord(); match.subjectId = SID;
        match.selectedMovieResolution = 720; match.userConfirmed = true;
        DownloadHistoryManager.MatchRecord read = DownloadHistoryManager.MatchRecord.fromJson(match.toJson().toString());
        assertEquals(720, read.selectedMovieResolution); assertTrue(read.userConfirmed);
        assertEquals(720, DownloadHistoryManager.movieQuality(HistoryRecoveryTest.entry(TITLE, 0, "Movie (Multi-file)"), read));
    }

    @Test public void suggestionCacheIsNotProofOfUniqueExhaustiveMatching() {
        HistoryMatcherCatalog.SearchResult suggestions = HistoryMatcherCatalog.search(TITLE, 0, "", new HistoryMatcherRequests.Operation(), false);
        assertEquals(1, suggestions.candidates.size());
        assertFalse(HistoryMatchPolicy.assess(TITLE, 1, "", suggestions.candidates, false).safe);
    }

    @Test public void dialogWiringUsesLoadedChoicesAndSeparatesImagesFromSaves() throws Exception {
        String ui = new String(Files.readAllBytes(Paths.get("app/src/main/java/hx/DownloadHistoryPortDialog.java")), StandardCharsets.UTF_8);
        assertFalse(ui.contains("Could not load catalog qualities")); assertFalse(ui.contains("This history entry has no quality recorded"));
        String confirmation = ui.substring(ui.indexOf("private static void confirmMovieMatch"), ui.indexOf("private static void showMovieQualityChoices"));
        assertTrue(confirmation.contains("HistoryMatcherCatalog.available(candidate)")); assertFalse(confirmation.contains("fetchHistoryResourcePage"));
        assertTrue(ui.contains("IMAGE_POOL.execute")); assertTrue(ui.contains("CATALOG_ACTIONS.execute"));
        assertTrue(ui.contains("searchOperation[0].cancel()")); assertTrue(ui.contains("inSampleSize"));
        assertTrue(ui.contains("historyLimit[0]")); assertTrue(ui.contains("Show more matches"));
    }

    @Test public void countdown1968MovieDiscoveredOnPageTwoAndRankedFirstFor1967Query() {
        countdownPaginationShape = true;
        HistoryMatcherCatalog.SearchResult direct = HistoryMatcherCatalog.search(
                "Countdown", 0, 1, "", new HistoryMatcherRequests.Operation(), true);
        boolean found1968 = false;
        for (DownloadHistoryManager.CandidateSubject c : direct.candidates) {
            if ("2511920294604982760".equals(c.subjectId)) {
                found1968 = true;
                assertEquals("1968", c.getYear());
                assertEquals(1, c.subjectType);
            }
        }
        assertTrue("Expected Countdown (1968, sid=2511920294604982760) in paginated search results", found1968);

        HistoryMatcherCatalog.SearchResult byYear1967 = HistoryMatcherCatalog.search(
                "Countdown 1967", 0, 1, "", new HistoryMatcherRequests.Operation(), true);
        assertFalse(byYear1967.candidates.isEmpty());
        assertEquals("2511920294604982760", byYear1967.candidates.get(0).subjectId);
        assertEquals("1968", byYear1967.candidates.get(0).getYear());
    }

    @Test public void downloadsLayoutsHidePathViewAndAdvancedSettingsHostsIt() throws Exception {
        for (String layout : new String[]{
                "app/src/main/res/layout/fragment_file_manager.xml",
                "app/src/main/res/layout/dialog_download_task_control_manager_layout.xml",
                "app/src/main/res/layout/layout_download_res_path_setting_content.xml"}) {
            String xml = new String(Files.readAllBytes(Paths.get(layout)), StandardCharsets.UTF_8);
            assertFalse("Unexpected DownloadPathInputView in " + layout, xml.contains("DownloadPathInputView"));
        }
        String stringsXml = new String(Files.readAllBytes(Paths.get("app/src/main/res/values/strings.xml")), StandardCharsets.UTF_8);
        assertTrue(stringsXml.contains("<string name=\"hx_advanced_settings\">Advanced Settings</string>"));
        String advDialog = new String(Files.readAllBytes(Paths.get("app/src/main/java/hx/AdvancedSettingsDialog.java")), StandardCharsets.UTF_8);
        assertTrue(advDialog.contains("new DownloadPathInputView("));
        assertTrue(advDialog.contains("DownloadHistoryPortDialog.showBrowser"));
    }

    @Test public void synopsisFolderJsonOrderMovieOnlyAndStatsWorkEndToEnd() throws Exception {
        java.io.File tmpBase = Files.createTempDirectory("hx-synopsis-test").toFile();
        try {
            DownloadPathInputView.ensureDownloadAndSubtitleDirs(tmpBase.getAbsolutePath());
            assertTrue(new java.io.File(tmpBase, "d").isDirectory());
            assertTrue(new java.io.File(tmpBase, "subtitle").isDirectory());
            assertTrue(new java.io.File(tmpBase, "subtitle_zip").isDirectory());
            java.io.File synDir = new java.io.File(tmpBase, "synopsis");
            assertTrue(synDir.isDirectory());

            SynopsisManager.clearCacheForTesting();
            SynopsisManager.setTestOverrideBaseDir(tmpBase.getAbsolutePath());

            String countdownDetailJson = new JSONObject()
                    .put("code", 0)
                    .put("data", new JSONObject().put("subject", new JSONObject()
                            .put("subjectId", "2511920294604982760")
                            .put("subjectType", 1)
                            .put("title", "Countdown")
                            .put("releaseDate", "1968-02-01")
                            .put("description", "In 1968, NASA races to land an American civilian on the Moon.")
                            .put("staffList", new JSONArray()
                                    .put(new JSONObject().put("staffType", 2).put("name", "Robert Altman").put("character", "Director"))
                                    .put(new JSONObject().put("staffType", 1).put("name", "James Caan").put("character", "Lee Stegler"))
                                    .put(new JSONObject().put("staffType", 1).put("name", "Robert Duvall").put("character", "Chiz"))
                                    .put(new JSONObject().put("staffType", 1).put("name", "Joanna Moore").put("character", "Mickey Stegler"))
                                    .put(new JSONObject().put("staffType", 3).put("name", "Loring Mandel").put("character", "Writer")))))
                    .toString();

            SynopsisManager.captureSubjectGetResponse(countdownDetailJson);
            SynopsisManager.MovieSynopsisInfo parsed = SynopsisManager.parseSubjectGetJson(countdownDetailJson, "");
            assertNotNull(parsed);
            assertTrue(parsed.isMovie());
            assertEquals("In 1968, NASA races to land an American civilian on the Moon.", parsed.synopsis);
            assertEquals(java.util.Arrays.asList("James Caan", "Robert Duvall", "Joanna Moore"), parsed.actors);

            // Auto-save triggered when movie filename is resolved during download
            String encodedMovieQuery = "false\u001f0\u001f0\u001f0\u001f720\u001f2511920294604982760\u001fCountdown\u001fCountdown\u001f1968-02-01\u001fres1";
            String stem = FileNameHelper.handleVideoFileNameQuery(encodedMovieQuery);
            assertEquals("Countdown_1968_720P", stem);

            java.io.File expectedJson = new java.io.File(synDir, "Countdown_1968_720P.json");
            long deadline = System.currentTimeMillis() + 3000L;
            while (!expectedJson.isFile() && System.currentTimeMillis() < deadline) {
                Thread.sleep(25L);
            }
            assertTrue("Expected auto-saved Countdown_1968_720P.json", expectedJson.isFile());
            String content = new String(Files.readAllBytes(expectedJson.toPath()), StandardCharsets.UTF_8);
            int synPos = content.indexOf("\"synopsis\":");
            int actPos = content.indexOf("\"actors\":");
            assertTrue("Expected synopsis key before actors key", synPos > 0 && actPos > synPos);
            JSONObject readBack = new JSONObject(content);
            assertEquals("In 1968, NASA races to land an American civilian on the Moon.", readBack.getString("synopsis"));
            assertEquals(3, readBack.getJSONArray("actors").length());
            assertEquals("James Caan", readBack.getJSONArray("actors").getString(0));
            assertEquals("Robert Duvall", readBack.getJSONArray("actors").getString(1));
            assertEquals("Joanna Moore", readBack.getJSONArray("actors").getString(2));

            // Verify TV series are skipped
            SynopsisManager.MovieSynopsisInfo seriesInfo = new SynopsisManager.MovieSynopsisInfo(
                    "series-1", 2, "Countdown", "2025-06-25", "Series synopsis",
                    java.util.Collections.singletonList("Jensen Ackles"));
            assertFalse(seriesInfo.isMovie());
            assertNull(SynopsisManager.writeSynopsisFile(synDir, "Countdown_S1E1", seriesInfo));
            assertFalse(SynopsisManager.isMovieEntry(HistoryRecoveryTest.entry("Countdown", 720, "TV Series"), null));
        } finally {
            SynopsisManager.clearCacheForTesting();
        }
    }
}
