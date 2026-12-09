package hx;

import org.json.JSONObject;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class HistoryRecoveryTest {
    static DownloadHistoryManager.HistoryEntry entry(String title, int quality, String type) {
        return new DownloadHistoryManager.HistoryEntry(1, title, title, title, "", "", "", type,
                quality, 2, 1, 1, "352.9MB", 370042470L, "Not open", 0L, 100000L, "test", "test.jpg");
    }
    static DownloadHistoryManager.CandidateSubject candidate(String id, String title, int type, String year) {
        DownloadHistoryManager.CandidateSubject c = new DownloadHistoryManager.CandidateSubject();
        c.subjectId = id; c.title = title; c.subjectType = type; c.subjectTypeKnown = true; c.releaseDate = year;
        return c;
    }
    static HistoryResources.Resource resource(String id, int se, int ep, int quality, long size) {
        HistoryResources.Resource r = new HistoryResources.Resource();
        r.subjectId = "subject"; r.resourceId = id; r.postId = "post-" + id;
        r.se = se; r.ep = ep; r.resolution = quality; r.size = size;
        r.title = "Episode " + ep;
        return r;
    }
    static HistoryResources.Page page(HistoryResources.Resource... resources) {
        HistoryResources.Page p = new HistoryResources.Page();
        p.valid = true; p.pagingKnown = true; p.qualitiesKnown = true;
        p.resources.addAll(Arrays.asList(resources));
        for (HistoryResources.Resource r : resources) p.qualities.add(r.resolution);
        return p;
    }

    @Test public void exactMatchCountIsNotTheTotalSuggestionCount() {
        List<DownloadHistoryManager.CandidateSubject> hits = Arrays.asList(
                candidate("1", "Mean Girls", 1, "2004"), candidate("2", "Mean Girls 2", 1, "2011"),
                candidate("3", "Mean Girls", 2, "2024"), candidate("1", "Mean Girls", 1, "2004"));
        HistoryMatchPolicy.Assessment a = HistoryMatchPolicy.assess("Mean Girls", 1, "2004", hits, true);
        assertEquals(1, a.exactCount); assertTrue(a.safe); assertEquals("1", a.unique.subjectId);
    }
    @Test public void remakesAndPrefixMatchesAreNotAutoVerified() {
        List<DownloadHistoryManager.CandidateSubject> hits = Arrays.asList(
                candidate("1", "Mean Girls", 1, "2004"), candidate("2", "Mean Girls", 1, "2024"));
        assertFalse(HistoryMatchPolicy.assess("Mean Girls", 1, "2004", hits, true).safe);
        assertEquals(0, HistoryMatchPolicy.assess("Mean", 1, "", hits, true).exactCount);
        assertFalse(HistoryMatchPolicy.assess("Mean Girls", 1, "2024", hits.subList(0, 1), true).safe);
    }
    @Test public void incompleteOrWrongTypeSearchCannotBeUnique() {
        List<DownloadHistoryManager.CandidateSubject> hits = Arrays.asList(candidate("1", "Girls", 2, "2012"));
        assertFalse(HistoryMatchPolicy.assess("Girls", 2, "", hits, false).safe);
        assertEquals(0, HistoryMatchPolicy.assess("Girls", 1, "", hits, true).exactCount);
        assertFalse(HistoryMatchPolicy.assess("", 2, "", hits, true).safe);
    }
    @Test public void exactFilenameNormalizationDoesNotEraseYearsOrSequels() {
        assertEquals("mean girls", HistoryMatchPolicy.normalize(" 1080P Mean_Girls.mp4 ".trim()));
        assertEquals("mean girls 2", HistoryMatchPolicy.normalize("Mean Girls 2"));
        assertNotEquals(HistoryMatchPolicy.normalize("Mean Girls (2004)"), HistoryMatchPolicy.normalize("Mean Girls (2024)"));
        assertNotEquals(HistoryMatchPolicy.normalize("Girls S6"), HistoryMatchPolicy.normalize("Girls"));
    }
    @Test public void classificationFiltersAreComplementsAndLegacyConfidenceIsUnknown() {
        DownloadHistoryManager.HistoryEntry e = entry("Mean Girls", 1080, "Movie");
        DownloadHistoryManager.MatchRecord m = new DownloadHistoryManager.MatchRecord();
        m.subjectId = "1"; m.candidateCount = 1;
        assertFalse(DownloadHistoryManager.isUniqueExactMatch(e, m));
        assertTrue(DownloadHistoryManager.needsManualReview(e, m));
        m.exactMatchCount = 1; m.exactMatchSafe = true; m.exactMatchComplete = true;
        m.exactMatchSubjectId = "1"; m.exactMatchQuery = "mean girls";
        assertTrue(DownloadHistoryManager.isUniqueExactMatch(e, m));
        assertFalse(DownloadHistoryManager.needsManualReview(e, m));
        m.userConfirmed = true; m.subjectId = "another-choice";
        assertFalse(DownloadHistoryManager.isUniqueExactMatch(e, m));
        assertFalse(DownloadHistoryManager.needsManualReview(e, m));
        m.markedRemoved = true; m.subjectId = "1";
        assertFalse(DownloadHistoryManager.isUniqueExactMatch(e, m));
    }
    @Test public void searchPaginationRequiresEvidenceOfExhaustion() {
        assertEquals(1, HistoryMatchPolicy.pageState("{\"code\":0,\"data\":{\"pager\":{\"hasMore\":false}}}"));
        assertEquals(0, HistoryMatchPolicy.pageState("{\"data\":{\"pager\":{\"hasMore\":true}}}"));
        assertEquals(-1, HistoryMatchPolicy.pageState("{\"data\":{\"results\":[{\"showMore\":true}],\"pager\":{\"hasMore\":false}}}"));
        assertEquals(-1, HistoryMatchPolicy.pageState("{\"code\":500,\"data\":{\"pager\":{\"hasMore\":false}}}"));
        assertEquals(-1, HistoryMatchPolicy.pageState("{\"data\":{\"results\":[]}}"));
        assertEquals(-1, HistoryMatchPolicy.pageState("not json"));
    }
    @Test public void parseNativeFlatResourceKeepsCanonicalIdsQualityAndBytes() {
        String raw = "{\"code\":0,\"data\":{\"subjectId\":\"5209002732488643616\",\"totalEpisode\":14,"
                + "\"collectionResolutions\":[{\"resolution\":480},{\"resolution\":1080}],\"list\":[{"
                + "\"resourceId\":\"4521954582964093432\",\"postId\":\"1063190069143651184\","
                + "\"title\":\"She Knows\",\"se\":2,\"ep\":4,\"resolution\":1080,\"size\":662829740,"
                + "\"duration\":2580000,\"resourceLink\":\"https://example.test/episode.mp4\",\"sourceUrl\":\"https://example.test/info\"}],"
                + "\"pager\":{\"hasMore\":false}}}";
        HistoryResources.Page p = HistoryResources.parse(raw, "5209002732488643616");
        assertTrue(p.valid); assertTrue(p.pagingKnown); assertFalse(p.hasMore);
        HistoryResources.Resource r = p.resources.get(0);
        assertEquals("4521954582964093432", r.resourceId);
        assertEquals("1063190069143651184", r.postId);
        assertEquals(662829740L, r.size); assertEquals(1080, r.resolution);
        assertEquals(2, r.se); assertEquals(4, r.ep); assertEquals(14, r.totalEpisode);
        assertEquals("She Knows", r.title); assertEquals(2580000L, r.duration);
        assertEquals(Integer.valueOf(1080), p.qualities.iterator().next());
        assertFalse(HistoryResources.parse(raw, "wrong-subject").valid);
    }
    @Test public void nestedQualitiesInheritEpisodeButNeverInventVariantIdentityOrSize() {
        String raw = "{\"data\":{\"list\":[{\"se\":2,\"ep\":3,\"postId\":\"p\",\"title\":\"Episode title\","
                + "\"resourceId\":\"parent\",\"resolution\":480,\"size\":100,\"resolutions\":["
                + "{\"resourceId\":\"hi\",\"resolution\":1080,\"size\":200},"
                + "{\"resolution\":2160,\"size\":300},{\"resourceId\":\"missing-size\",\"resolution\":720}]}]}}";
        HistoryResources.Page p = HistoryResources.parse(raw, "subject");
        assertEquals(1, p.resources.size());
        HistoryResources.Resource r = p.resources.get(0);
        assertEquals("hi", r.resourceId); assertEquals("p", r.postId);
        assertEquals("2:3", r.episodeKey()); assertEquals("Episode title", r.title);
    }
    @Test public void anExplicitZeroSizeKeepsTheNamedFileButAMissingSizeIsStillMalformed() {
        // The router stamps size=0 on a file whose byte count is not known yet (a size probe
        // that ran out of time). That is not the same as an item that omits "size" entirely.
        String stamped = "{\"data\":{\"list\":[{\"resourceId\":\"r\",\"postId\":\"p\",\"se\":1,\"ep\":2,"
                + "\"resolution\":1080,\"size\":0}],\"pager\":{\"hasMore\":false}}}";
        HistoryResources.Page p = HistoryResources.parse(stamped, "subject");
        assertTrue("a named file with an unknown size survives parsing", p.resources.size() == 1);
        HistoryResources.Resource r = p.resources.get(0);
        assertEquals("r", r.resourceId);
        assertEquals(0L, r.size);
        assertFalse("it still must not be certified as usable", r.isUsable());
        assertFalse("and it is not a complete size", HistoryResourceResolver.allSized(
                java.util.Collections.singletonMap("1:2", r), 1));

        String omitted = "{\"data\":{\"list\":[{\"resourceId\":\"r\",\"postId\":\"p\",\"se\":1,\"ep\":2,"
                + "\"resolution\":1080}],\"pager\":{\"hasMore\":false}}}";
        HistoryResources.Page malformed = HistoryResources.parse(omitted, "subject");
        assertTrue("an item with no size field at all stays malformed",
                malformed.resources.isEmpty());
        assertTrue(malformed.malformedResources);
    }
    @Test public void seriesChoosesHighestForEachEpisodeAndMovieKeepsExactQuality() {
        List<HistoryResources.Resource> list = Arrays.asList(resource("low",1,1,360,90),
                resource("hi",1,1,1080,700), resource("other",1,2,2160,900));
        assertEquals("hi", HistoryResources.choose(list,"subject",1,1,360,true).resourceId);
        assertEquals("low", HistoryResources.choose(list,"subject",1,1,360,false).resourceId);
        assertNull(HistoryResources.choose(list,"subject",1,1,720,false));
        assertNull(HistoryResources.choose(list,"other-subject",1,1,1080,true));
        assertNull(HistoryResources.choose(list,"subject",1,3,1080,true));
    }
    @Test public void resolverHandlesMixedEpisodeQualitiesAndSumsRealSizes() {
        final List<Integer> calls = new ArrayList<Integer>();
        HistoryResourceResolver.Result r = HistoryResourceResolver.resolve("subject", Arrays.asList(new int[]{1,1},new int[]{1,2}),0,true,
                new HistoryResourceResolver.Source() {
                    public boolean cancelled() { return false; }
                    public HistoryResources.Page fetch(String sid,int q,String token,int start) {
                        calls.add(q);
                        if(q==0) { HistoryResources.Page p=page(resource("low",1,1,360,10));p.qualities.addAll(Arrays.asList(1080,720));return p; }
                        if(q==1080) return page(resource("hi",1,1,1080,700));
                        return page(resource("medium",1,2,720,450));
                    }
                });
        assertTrue(r.complete); assertEquals(Arrays.asList(0,1080,720),calls);
        assertEquals(1080,r.resources.get("1:1").resolution);assertEquals(720,r.resources.get("1:2").resolution);
        assertEquals(1150L,HistoryResources.totalSize(r.resources));
    }
    @Test public void failedHigherQualityProbeDoesNotCertifyLowerAsHighest() {
        HistoryResourceResolver.Result r = HistoryResourceResolver.resolve("subject", Collections.singletonList(new int[]{1,1}),0,true,
                new HistoryResourceResolver.Source() {
                    public boolean cancelled() { return false; }
                    public HistoryResources.Page fetch(String sid,int q,String token,int start) {
                        if(q==0) { HistoryResources.Page p=page();p.qualities.addAll(Arrays.asList(1080,720));return p; }
                        return q==1080 ? null : page(resource("medium",1,1,720,450));
                    }
                });
        assertFalse(r.complete); assertTrue(r.resources.isEmpty());
    }
    @Test public void resolverContinuesPastFirstPageAndStopsWhenSelectedEpisodesFound() {
        final List<Integer> positions = new ArrayList<Integer>();
        HistoryResourceResolver.Result r = HistoryResourceResolver.resolve("subject", Arrays.asList(new int[]{1,1},new int[]{3,2}),0,true,
                new HistoryResourceResolver.Source() {
                    public boolean cancelled() { return false; }
                    public HistoryResources.Page fetch(String sid,int q,String token,int start) {
                        if(q==0) {HistoryResources.Page p=page();p.qualities.add(1080);return p;}
                        positions.add(start);
                        HistoryResources.Page p= start==1 ? page(resource("first",1,1,1080,100)) : page(resource("last",3,2,1080,200));
                        p.hasMore=start==1;p.nextPage=start==1?"cursor-2":"";return p;
                    }
                });
        assertEquals(20, HistoryResourceResolver.PAGE_SIZE);
        assertTrue(r.complete);assertEquals(Arrays.asList(1,21),positions);
        assertEquals(300L,HistoryResources.totalSize(r.resources));
    }
    @Test public void cancelledResolverDoesNotRequestOrPublishResources() {
        HistoryResourceResolver.Result r=HistoryResourceResolver.resolve("subject",Collections.singletonList(new int[]{1,1}),0,true,
                new HistoryResourceResolver.Source() {
                    public boolean cancelled(){return true;}
                    public HistoryResources.Page fetch(String s,int q,String p,int start){throw new AssertionError("request after cancel");}
                });
        assertFalse(r.complete);assertTrue(r.resources.isEmpty());
    }
    @Test public void oldMatchesUpgradeWithoutLosingManualChoicesAndNewFieldsRoundTrip() throws Exception {
        DownloadHistoryManager.MatchRecord old=DownloadHistoryManager.MatchRecord.fromJson(
                "{\"subjectId\":\"subject\",\"matchedTitle\":\"Big Little Lies\",\"userConfirmed\":true,\"selectedEpisodesSpec\":\"2:4,2:7\"}");
        assertTrue(old.userConfirmed);assertEquals("2:4,2:7",old.selectedEpisodesSpec);
        assertEquals(-1,old.exactMatchCount);assertFalse(old.nativeSyncComplete);
        old.nativeResources.put("2:4",resource("real-id",2,4,1080,662829740));
        old.exactMatchCount=1;old.exactMatchComplete=true;old.exactMatchSafe=true;
        old.exactMatchSubjectId="subject";old.exactMatchQuery="big little lies";
        old.nativeSyncComplete=true;old.resourceVersion=HistoryResources.SCHEMA_VERSION;old.selectedMovieResolution=720;
        DownloadHistoryManager.MatchRecord copy=old.copy();
        assertTrue(copy.userConfirmed);assertTrue(copy.nativeSyncComplete);assertTrue(copy.exactMatchSafe);
        assertEquals("real-id",copy.nativeResources.get("2:4").resourceId);
        assertEquals(662829740L,copy.nativeResources.get("2:4").size);
        assertEquals(1080,copy.nativeResources.get("2:4").resolution);
        assertEquals(1,copy.exactMatchCount);assertEquals(720,copy.selectedMovieResolution);
    }
    @Test public void movieMultiFileMatchDoesNotCreateInventedSeasonEpisodes() {
        DownloadHistoryManager.MatchRecord m=new DownloadHistoryManager.MatchRecord();m.matchedSubjectType=1;
        List<int[]> pairs=DownloadHistoryManager.resolveEpisodesForEntry(entry("Movie",0,"Movie (Multi-file)"),m);
        assertEquals(1,pairs.size());assertArrayEquals(new int[]{0,0},pairs.get(0));
    }
    @Test public void bulkVerifiedSeriesStillRequiresExplicitEpisodeChoice() {
        DownloadHistoryManager.MatchRecord m=new DownloadHistoryManager.MatchRecord();m.matchedSubjectType=2;m.userConfirmed=true;
        DownloadHistoryManager.HistoryEntry e=entry("Series",0,"TV Series");
        assertTrue(DownloadHistoryManager.needsEpisodeSelection(e,m));
        m.selectedEpisodesSpec="1:2,2:4";assertFalse(DownloadHistoryManager.needsEpisodeSelection(e,m));
    }
    @Test public void ownershipSelectorsAndNativeCacheKeysAreExact() {
        assertTrue(HistoryResources.rankPredicate(1).contains("GLOB 'ported_res_1_*'"));
        assertTrue(HistoryResources.rankPredicate(1).contains("&histRank=1&"));
        assertFalse(HistoryResources.rankPredicate(1).contains("LIKE"));
        assertEquals("520900273248864361624",HistoryResources.episodeCacheKey("5209002732488643616",2,4));
        assertNotEquals(HistoryResources.duplicateKey("r480",2,4,480),HistoryResources.duplicateKey("r1080",2,4,1080));
        assertEquals("'O''Brien'",HistoryResources.quote("O'Brien"));
    }
    @Test public void untypedExactCandidatePreventsUnsafeVerification() throws Exception {
        DownloadHistoryManager.CandidateSubject untyped = DownloadHistoryManager.parseCandidateFromSubjectJson(
                new JSONObject("{\"subjectId\":\"unknown\",\"title\":\"Girls\"}"));
        assertFalse(untyped.subjectTypeKnown);
        HistoryMatchPolicy.Assessment a = HistoryMatchPolicy.assess("Girls", 1, "", Arrays.asList(
                untyped, candidate("known", "Girls", 1, "2020")), true);
        assertFalse(a.safe);
    }
    @Test public void nullPaginationOrCappedGroupCannotProveUniqueness() {
        assertEquals(-1, HistoryMatchPolicy.pageState("{\"data\":{\"pager\":{\"hasMore\":null}}}"));
        assertEquals(-1, HistoryMatchPolicy.pageState("{\"data\":{\"pager\":{\"hasMore\":\"invalid\"}}}"));
        assertEquals(-1, HistoryMatchPolicy.pageState("{\"data\":{\"results\":[{\"subjects\":[]}],\"pager\":{\"hasMore\":false}}}"));
        assertEquals(1, HistoryMatchPolicy.pageState("{\"data\":{\"results\":[{\"subjects\":[],\"showMore\":false}],\"pager\":{\"hasMore\":false}}}"));
        assertEquals(1, HistoryMatchPolicy.pageState("{\"data\":{\"items\":[],\"pager\":{\"hasMore\":false}}}"));
    }
    @Test public void defaultQualityAloneIsNotProofOfHighest() {
        HistoryResourceResolver.Result r = HistoryResourceResolver.resolve("subject", Collections.singletonList(new int[]{1,1}),0,true,
                new HistoryResourceResolver.Source() {
                    public boolean cancelled(){ return false; }
                    public HistoryResources.Page fetch(String sid,int q,String token,int start) {
                        HistoryResources.Page p=page(resource("default-low",1,1,360,100));p.qualitiesKnown=false;return p;
                    }
                });
        assertFalse(r.complete); assertTrue(r.resources.isEmpty());
    }
    @Test public void sharedResourceIdDoesNotMakeDifferentQualityOrEpisodeTheSameFile() {
        assertTrue(HistoryResources.sameDownloadSelection("subject", 0, 0, 720, "subject", 0, 0, 720));
        assertFalse(HistoryResources.sameDownloadSelection("subject", 0, 0, 1080, "subject", 0, 0, 720));
        assertFalse(HistoryResources.sameDownloadSelection("subject", 2, 4, 720, "subject", 2, 5, 720));
        assertFalse(HistoryResources.sameDownloadSelection("subject", 0, 0, 720, "other", 0, 0, 720));
    }

    @Test public void matcherRedownloadDoesNotReplaceTheFreshSelectionWithAnIdCachedBean() throws Exception {
        String source = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(
                "app/src/main/java/hx/DownloadHistoryManager.java")), java.nio.charset.StandardCharsets.UTF_8);
        int start = source.indexOf("public static boolean triggerRedownload");
        int end = source.indexOf("public static int movieQuality", start);
        assertTrue(start >= 0 && end > start);
        String retry = source.substring(start, end);
        assertTrue(retry.contains("Keep the freshly resolved bean"));
        assertFalse(retry.contains("bean = existing;"));
        assertTrue(retry.contains("sameSelection && isFileOnDisk(existing.getPath())"));
    }

    @Test public void unknownMovieQualityNeedsAnExplicitChoiceNotAGuess() {
        DownloadHistoryManager.HistoryEntry e=entry("Movie",0,"Movie (Multi-file)");
        DownloadHistoryManager.MatchRecord m=new DownloadHistoryManager.MatchRecord();
        assertEquals(0,DownloadHistoryManager.movieQuality(e,m));
        m.selectedMovieResolution=720;assertEquals(720,DownloadHistoryManager.movieQuality(e,m));
        assertEquals(1080,DownloadHistoryManager.movieQuality(entry("Movie",1080,"Movie"),m));
        HistoryResourceResolver.Result r=HistoryResourceResolver.resolve("subject",Collections.singletonList(new int[]{0,0}),0,false,
                new HistoryResourceResolver.Source() {
                    public boolean cancelled(){return false;}
                    public HistoryResources.Page fetch(String s,int q,String p,int start){throw new AssertionError("No inferred movie quality");}
                });
        assertFalse(r.complete);assertTrue(r.resources.isEmpty());
    }
    @Test public void movieResolutionProbeIsExactEvenWhenDefaultIsLower() {
        final List<Integer> requests=new ArrayList<Integer>();
        HistoryResourceResolver.Result r=HistoryResourceResolver.resolve("subject",Collections.singletonList(new int[]{0,0}),1080,false,
                new HistoryResourceResolver.Source(){
                    public boolean cancelled(){return false;}
                    public HistoryResources.Page fetch(String s,int q,String p,int start){
                        requests.add(q);
                        return q==0 ? page(resource("low",0,0,480,100)) : page(resource("exact",0,0,1080,500));
                    }
                });
        assertTrue(r.complete);assertEquals(Collections.singletonList(1080),requests);
        assertEquals("exact",r.resources.get("0:0").resourceId);
    }
    @Test public void malformedHigherQualityMetadataCannotBecomeLowerQualityOwnership() {
        final List<Integer> calls=new ArrayList<Integer>();
        HistoryResourceResolver.Result r=HistoryResourceResolver.resolve("subject",Collections.singletonList(new int[]{1,1}),0,true,
                new HistoryResourceResolver.Source(){
                    public boolean cancelled(){return false;}
                    public HistoryResources.Page fetch(String s,int q,String p,int start){
                        calls.add(q);
                        if(q==0){HistoryResources.Page first=page(resource("low",1,1,720,400));first.qualities.add(1080);return first;}
                        return HistoryResources.parse("{\"data\":{\"list\":[{\"resourceId\":\"higher\",\"postId\":\"post\",\"se\":1,\"ep\":1,\"resolution\":1080,\"size\":0}],\"pager\":{\"hasMore\":false}}}",s);
                    }
                });
        // The 1080 item names a real file but withholds its bytes: keep the file, never call it done.
        assertFalse(r.complete);
        assertEquals(1, r.resources.size());
        assertEquals(0L, r.resources.get("1:1").size);
        assertEquals(Arrays.asList(0,1080),calls);
    }
    @Test public void nativeResourceRootQualityCanBeInheritedButAveragesAreNotEpisodeSizes() {
        HistoryResources.Page p=HistoryResources.parse("{\"data\":{\"resolution\":1080,\"list\":[{\"resourceId\":\"r\",\"postId\":\"p\",\"se\":2,\"ep\":4,\"size\":662829740}],\"collectionResolutions\":[{\"resolution\":1080,\"averageSize\":200}],\"pager\":{\"hasMore\":null}}}","subject");
        assertEquals(1080,p.resources.get(0).resolution);assertEquals(662829740,p.resources.get(0).size);
        assertTrue(p.qualitiesKnown);assertFalse(p.pagingKnown);
    }
    @Test public void activePausedPartialAndExistingFilesAreProtectedButMissingHistoryCanBeRepaired() {
        for(int status=1;status<=4;status++) assertTrue(HistoryResources.protectsFileOrTask(status,0,false));
        assertTrue(HistoryResources.protectsFileOrTask(0,50,false));
        assertTrue(HistoryResources.protectsFileOrTask(6,50,false));
        assertTrue(HistoryResources.protectsFileOrTask(5,100,true));
        assertFalse(HistoryResources.protectsFileOrTask(5,100,false));
        assertFalse(HistoryResources.protectsFileOrTask(0,0,false));
    }
    @Test public void onlyVerifiedMatchesCanOwnCanonicalSubjectRows() {
        DownloadHistoryManager.HistoryEntry e=entry("Movie",1080,"Movie");
        DownloadHistoryManager.MatchRecord m=new DownloadHistoryManager.MatchRecord();m.subjectId="canonical";
        assertEquals("ported_1",DownloadHistoryManager.getBeanSubjectIdForRank(e,m));
        m.userConfirmed=true;assertEquals("canonical",DownloadHistoryManager.getBeanSubjectIdForRank(e,m));
        m.markedRemoved=true;assertEquals("ported_1",DownloadHistoryManager.getBeanSubjectIdForRank(e,m));
    }
    @Test public void responseHookAndNativeCompletionAreWiredBeforeUiBinding() throws Exception {
        String patch=new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("app/src/main/java/hx/AppPatch.java")),"UTF-8");
        assertTrue(patch.contains("req.tag() != CloudFrontPlayInfoClient.HISTORY_RESOURCE_REQUEST"));
        assertTrue(patch.contains("DownloadHistoryManager.observeCatalogResources"));
        String manager=new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get("app/src/main/java/hx/DownloadHistoryManager.java")),"UTF-8");
        assertTrue(manager.contains(".e(new lj.a()"));
        assertTrue(manager.contains("void e(com.transsion.baselib.db.download.DownloadBean bean, String name)"));
        assertFalse(manager.contains("Class.forName(\"lj.a\""));
        assertTrue(manager.contains("if (db.j0(\"download_table\", 5, toContentValues(bean)) < 0)"));
    }
}
