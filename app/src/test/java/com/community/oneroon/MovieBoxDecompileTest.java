package com.community.oneroon;

import com.transsion.member.MemberProvider;
import com.transsion.member.premium.PremiumProvider;
import com.transsion.memberapi.MemberDetail;
import com.transsion.memberapi.MemberInfo;
import com.transsion.subroom.R$id;
import com.transsion.subroom.R$layout;
import com.transsion.subroom.R$string;
import com.transsion.subroom.R$styleable;
import com.transsion.subroom.deeplink.ILaunchApi;
import com.transsion.subroom.deeplink.b;
import com.transsion.subroom.guide.GuideStepEnum;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsnet.loginapi.bean.UserInfo;
import hx.AppPatch;
import hx.CloudFrontPlayInfoClient;
import hx.DashServer;
import hx.DownloadPathInputView;
import hx.FileNameHelper;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class MovieBoxDecompileTest {

    @Test
    public void testUserInfoBelovedAutoLogin() {
        UserInfo user = new UserInfo();
        assertEquals("Beloved", user.getNickname());
        assertEquals("Beloved", user.getUsername());
        assertEquals(1, user.getUserType());

        user.setToken("server-jwt-token");
        user.setUserId("10001");
        assertEquals("server-jwt-token", user.getToken());
        assertEquals("10001", user.getUserId());

        user.setNickname("");
        user.setUsername(null);
        user.setUserType(0);
        assertEquals("Beloved", user.getNickname());
        assertEquals("Beloved", user.getUsername());
        assertEquals(1, user.getUserType());
    }

    @Test
    public void testMemberInfoPremiumOverrides() {
        MemberInfo info = new MemberInfo(
                false,
                1,
                30,
                true,
                "2099-12-31",
                "2099-12-31",
                Integer.valueOf(365),
                Integer.valueOf(5),
                1000,
                0
        );
        assertTrue(info.isActive());
        assertEquals(2, info.getVipLevel());
        assertEquals(2, info.getMemberType());
        assertEquals(30, info.getDurationType());
        assertFalse(info.isAutoRenew());
        assertEquals("2099-12-31", info.getExpiryDate());
        assertEquals("2099-12-31", info.getNextRenewDate());
        assertEquals(Integer.valueOf(365), info.getDaysLeft());
        assertEquals(Integer.valueOf(5), info.getDeviceCount());
        assertEquals(1000, info.getPoint());
        assertTrue(info.toString().contains("MemberInfo("));

        MemberInfo defaultInfo = new MemberInfo();
        assertTrue(defaultInfo.isActive());
        assertEquals(2, defaultInfo.getVipLevel());
        assertEquals(2, defaultInfo.getMemberType());
        assertEquals("2099-12-31", defaultInfo.getExpiryDate());
        assertEquals(Integer.valueOf(26740), defaultInfo.getDaysLeft());
        assertEquals(Integer.valueOf(5), defaultInfo.getDeviceCount());
    }

    @Test
    public void testRemoteVersionInfoConstructorsAndGetters() {
        RemoteVersionInfo info = new RemoteVersionInfo(
                true,
                true,
                "https://example.com/patch.apk",
                "patchmd5",
                1024L,
                "https://example.com/MovieBox.apk",
                50020121L,
                "deadbeef",
                59235513L,
                "gp",
                "https://play.google.com/store/apps/details?id=com.community.oneroon",
                "https://moviebox.ng/download",
                null
        );
        assertFalse(info.getHasUpdate());
        assertFalse(info.getForceUpdate());
        assertEquals("https://example.com/patch.apk", info.getPatchUrl());
        assertEquals("patchmd5", info.getPatchMd5());
        assertEquals(1024L, info.getPatchSize());
        assertEquals("https://example.com/MovieBox.apk", info.getInstallPkgUrl());
        assertEquals(50020121L, info.getInstallPkgVersionCode());
        assertEquals("deadbeef", info.getInstallPkgMd5());
        assertEquals(59235513L, info.getInstallPkgSize());
        assertEquals("gp", info.getUpdateType());
        assertEquals(0, info.describeContents());
    }

    @Test
    public void testPremiumProviderFlagsAndDefaults() {
        PremiumProvider provider = new PremiumProvider();
        assertTrue(provider.c());
        assertTrue(provider.k());
        assertTrue(provider.s());
        assertTrue(provider.u());
        assertEquals(Integer.valueOf(30), provider.o());
        assertEquals("svip", provider.m());
        assertEquals(Integer.MAX_VALUE, provider.f());
        assertEquals(Integer.MAX_VALUE, provider.i());
        assertEquals(Integer.MAX_VALUE, provider.t());
        assertEquals(Integer.MAX_VALUE, provider.w());
        assertEquals(Integer.MAX_VALUE, provider.x());

        MemberDetail detail = provider.b();
        assertNotNull(detail);
        assertNotNull(detail.getUserInfo());
        assertEquals("Beloved", detail.getUserInfo().getNickname());
        assertEquals("Beloved", detail.getUserInfo().getUsername());
        assertEquals(1, detail.getUserInfo().getUserType());
        assertNotNull(detail.getMemberInfo());
        assertTrue(detail.getMemberInfo().isActive());
        assertEquals(2, detail.getMemberInfo().getVipLevel());
        assertEquals(2, detail.getMemberInfo().getMemberType());
    }

    @Test
    public void testMemberProviderBelovedAndPremiumUnlocked() {
        MemberProvider memberProvider = new MemberProvider();
        assertTrue(memberProvider.B());
        assertTrue(memberProvider.c());
        assertTrue(memberProvider.f());
        assertTrue(memberProvider.g());
        assertEquals(5, memberProvider.D());

        MemberDetail detail = memberProvider.b();
        assertNotNull(detail);
        assertNotNull(detail.getUserInfo());
        assertEquals("Beloved", detail.getUserInfo().getNickname());
        assertEquals(1, detail.getUserInfo().getUserType());
        assertNotNull(detail.getMemberInfo());
        assertTrue(detail.getMemberInfo().isActive());
        assertEquals(2, detail.getMemberInfo().getVipLevel());
    }

    @Test
    public void testGuideStepEnumValues() {
        assertEquals(2, GuideStepEnum.values().length);
        assertEquals("guide_step_1", GuideStepEnum.GUIDE_STEP_1.getValue());
        assertEquals("guide_step_2", GuideStepEnum.GUIDE_STEP_2.getValue());
        assertEquals(GuideStepEnum.GUIDE_STEP_1, GuideStepEnum.valueOf("GUIDE_STEP_1"));
    }

    @Test
    public void testDeepLinkSkipTwiceBackState() {
        b.a.b(false);
        assertFalse(b.a.a());
        b.a.b(true);
        assertTrue(b.a.a());
        b.a.b(false);
    }

    @Test
    public void testLaunchApiUrlBean() {
        ILaunchApi.UrlBean bean = new ILaunchApi.UrlBean("oneroom://moviebox/detail?id=42");
        assertEquals("oneroom://moviebox/detail?id=42", bean.getUrl());
        ILaunchApi.UrlBean copy = bean.copy("oneroom://moviebox/home");
        assertEquals("oneroom://moviebox/home", copy.getUrl());
        assertTrue(copy.toString().contains("UrlBean(url=oneroom://moviebox/home)"));
    }

    @Test
    public void testRemoteVersionInfoCopyAndEquality() {
        RemoteVersionInfo info1 = new RemoteVersionInfo(
                false, false, "https://example.com/p.apk", "md5a", 100L,
                "https://example.com/full.apk", 50020121L, "md5b", 200L,
                "gp", "https://store", "https://web", null
        );
        RemoteVersionInfo info2 = info1.copy(
                false, false, "https://example.com/p.apk", "md5a", 100L,
                "https://example.com/full.apk", 50020121L, "md5b", 200L,
                "gp", "https://store", "https://web", null
        );
        assertEquals(info1, info2);
        assertEquals(info1.hashCode(), info2.hashCode());
    }

    @Test
    public void testSubRoomResourcesIds() {
        assertTrue(R$id.tv_perfer != 0);
        assertTrue(R$layout.item_user_prefer != 0);
        assertTrue(R$string.not_available != 0);
        assertNotNull(R$styleable.Indicator);
        assertEquals(3, R$styleable.Indicator.length);
    }

    @Test
    public void testUnofficialBuildHooksDisabled() {
        for (java.lang.reflect.Method m : androidx.fragment.app.FragmentActivity.class.getDeclaredMethods()) {
            assertFalse("FragmentActivity method should not be native: " + m.getName(),
                    java.lang.reflect.Modifier.isNative(m.getModifiers()));
        }
        Activity0.com.get.MainActivity.registerNativesForClass(0, androidx.fragment.app.FragmentActivity.class);
        Activity0.hidden.Hidden0.special_clinit_0_420(androidx.fragment.app.FragmentActivity.class);
        com.GETMODPC.classesInit0(0);
    }

    @Test
    public void testDashServerAndPlayInfoRouting() {
        assertTrue(DashServer.isPlaceholderUrl(
                "https://macdn.aoneroom.com/other/2026/09/04/b164fbfb4347792950bdfbfb563d39d9.mp4"));
        assertTrue(DashServer.isPlaceholderUrl(
                "https://macdn.aoneroom.com/other/2026/05/01/1c7de0bd3393702d9191801f15f88f8d.mp4"));
        assertFalse(DashServer.isPlaceholderUrl(
                "https://macdn.aoneroom.com/movie/2026/10/01/real_movie_1080p.mp4"));

        String dashUrl = DashServer.buildUrl(
                "83716253", 1, 2, 720, 524288000L,
                "https://macdn.aoneroom.com/other/2026/09/04/b164fbfb4347792950bdfbfb563d39d9.mp4");
        assertTrue(dashUrl.startsWith("http://127.0.0.1:"));
        assertTrue(dashUrl.contains("/stream.mp4?subjectId=83716253&se=1&ep=2&res=720&size=524288000&origin="));

        // Edge-Cache-Cookie URLPrefix base64 -> index.mpd
        String edgeCookie = "Edge-Cache-Cookie=URLPrefix=aHR0cHM6Ly9tYWNkbi5hb25lcm9vbS5jb20vZGFzaC8xMjM0NQ==:Expires=1999999999:KeyName=k1:Signature=abc";
        assertEquals("https://macdn.aoneroom.com/dash/12345/index.mpd",
                AppPatch.extractCookiePrefixUrl(edgeCookie));
    }

    @Test
    public void testTrailerPoisonUrlDetectionAndCustomDownloadPath() {
        assertTrue(DashServer.isPlaceholderUrl(
                "https://valiw.hakunaymatata.com/resource/212233d712018a07a031e19e25fb51ef.mp4"));
        assertTrue(DashServer.isPlaceholderUrl(
                "https://bcdnw.hakunaymatata.com/media/other/2025/12/26/abc123.mp4"));
        assertFalse(DashServer.isPlaceholderUrl(
                "https://macdn.aoneroom.com/media/vone/09/ae/09ae7aa3327323c5222fd958c9b4fd41-sd.mp4"));

        assertEquals("/storage/emulated/0/Download/MovieBox",
                DownloadPathInputView.normalizePath("  /storage/emulated/0/Download/MovieBox/  "));
        assertEquals("/storage/emulated/0/Download/MovieBox",
                DownloadPathInputView.normalizePath("/storage/emulated/0/Download/MovieBox/d"));
        assertEquals("/storage/emulated/0/Android/data/com.community.oneroon/files/Download",
                DownloadPathInputView.normalizePath("/storage/emulated/0/Android/data/com.community.oneroon/files/Download/d"));
        assertEquals("/storage/emulated/0/Download/MovieBox/d",
                DownloadPathInputView.getVideoDownloadDir("/storage/emulated/0/Download/MovieBox"));
        assertEquals("", DownloadPathInputView.normalizePath("   "));
        assertTrue(DownloadPathInputView.getDefaultAndroidDataDir(null)
                .endsWith("/Android/data/com.community.oneroon/files/Download"));
        assertFalse(DownloadPathInputView.getDefaultAndroidDataDir(null).endsWith("/d"));

        java.io.File tmpOut = new java.io.File("/tmp/mb-test-output-" + System.currentTimeMillis());
        try {
            DownloadPathInputView.ensureDownloadAndSubtitleDirs(tmpOut.getAbsolutePath());
            assertTrue(new java.io.File(tmpOut, "d").isDirectory());
            assertTrue(new java.io.File(tmpOut, "subtitle").isDirectory());
            assertTrue(new java.io.File(tmpOut, "subtitle_zip").isDirectory());
        } finally {
            new java.io.File(tmpOut, "d").delete();
            new java.io.File(tmpOut, "subtitle").delete();
            new java.io.File(tmpOut, "subtitle_zip").delete();
            tmpOut.delete();
        }
    }

    @Test
    public void testCustomMovieSeriesAndSubtitleFileNaming() {
        FileNameHelper.init(null);

        // 1. Standalone movie with known year -> Brand_New_Day_2020_1080P (.mp4)
        assertEquals("Brand_New_Day_2020_1080P",
                FileNameHelper.formatVideoFileName(
                        false, 0, 0, 0, 1080,
                        "sub-movie-1", "Brand New Day", "Brand New Day-1080P",
                        "2020-05-12", "res-1"));
        assertEquals("Brand_New_Day_2020_1080P",
                MemberProvider.h("false\u001f0\u001f0\u001f0\u001f1080\u001fsub-movie-1\u001fBrand New Day\u001fBrand New Day-1080P\u001f2020-05-12\u001fres-1"));

        // 2. Standalone movie subtitle with known year -> Brand_New_Day_2020 (_English.srt)
        assertEquals("Brand_New_Day_2020",
                FileNameHelper.formatSubtitleSubjectFileName(0, "sub-movie-1", "Brand New Day"));
        assertEquals("Brand_New_Day_2020",
                com.transsion.subroom.activity.SplashActivity.d0("0\u001esub-movie-1\u001eBrand New Day"));

        // 3. Standalone movie with unknown year -> keeps Brand_New_Day_1080P and Brand_New_Day
        assertEquals("Brand_New_Day_1080P",
                FileNameHelper.formatVideoFileName(
                        false, 0, 0, 0, 1080,
                        "sub-movie-unknown", "Brand New Day", "Brand New Day-1080P",
                        "", "res-2"));
        assertEquals("Brand_New_Day",
                FileNameHelper.formatSubtitleSubjectFileName(0, "sub-movie-unknown", "Brand New Day"));

        // 4. Series episode with episode title -> Outer_Banks - 1x9 - The Episode Title - 2020.MVB.IMDB.en (.mp4)
        assertEquals("Outer_Banks - 1x9 - The Episode Title - 2020.MVB.IMDB.en",
                FileNameHelper.formatVideoFileName(
                        true, 1, 9, 0, 720,
                        "sub-series-1", "Outer Banks", "The Episode Title",
                        "2020-04-15", "res-ep-9"));
        assertEquals("Outer_Banks - 1x9 - The Episode Title - 2020.MVB.IMDB.en",
                MemberProvider.h("true\u001f1\u001f9\u001f0\u001f720\u001fsub-series-1\u001fOuter Banks\u001fThe Episode Title\u001f2020-04-15\u001fres-ep-9"));

        // 5. Series episode without episode title -> Outer_Banks - 1x9 - 2020.MVB.IMDB.en (.mp4)
        assertEquals("Outer_Banks - 1x9 - 2020.MVB.IMDB.en",
                FileNameHelper.formatVideoFileName(
                        true, 1, 9, 0, 720,
                        "sub-series-unknown-ep", "Outer Banks", "",
                        "2020-04-15", "res-ep-9-notitle"));
        assertEquals("Outer_Banks - 1x9 - 2020.MVB.IMDB.en",
                FileNameHelper.formatVideoFileName(
                        true, 1, 9, 0, 720,
                        "sub-series-unknown-ep", "Outer Banks", "Outer Banks-720P",
                        "2020-04-15", "res-ep-9-generic"));
    }

    @Test
    public void testMeaningfulDownloadTimeLeftFormatting() {
        FileNameHelper.init(null);

        assertEquals("14 minutes left", FileNameHelper.formatTimeLeft(14 * 60L));
        assertEquals("10 hours left", FileNameHelper.formatTimeLeft(10 * 3600L));
        assertEquals("1 day left", FileNameHelper.formatTimeLeft(86400L));
        assertEquals("3 minutes 30 seconds left", FileNameHelper.formatTimeLeft(3 * 60L + 30L));
        assertEquals("10 seconds left", FileNameHelper.formatTimeLeft(10L));
        assertEquals("Almost done", FileNameHelper.formatTimeLeft(1L));
        assertEquals("Almost done", FileNameHelper.formatTimeLeft(0L));

        assertEquals("1 minute left", FileNameHelper.formatTimeLeft(60L));
        assertEquals("1 hour left", FileNameHelper.formatTimeLeft(3600L));
        assertEquals("2 hours 15 minutes left", FileNameHelper.formatTimeLeft(2 * 3600L + 15 * 60L));
        assertEquals("2 days left", FileNameHelper.formatTimeLeft(2 * 86400L));
        assertEquals("1 day 4 hours left", FileNameHelper.formatTimeLeft(86400L + 4 * 3600L));

        assertEquals("2.4MB/s 3 minutes 30 seconds left",
                com.transsion.subroom.activity.SplashActivity.d0("2.4MB\u001d210"));
        assertEquals("2.4MB/s Almost done",
                com.transsion.subroom.activity.SplashActivity.d0("2.4MB\u001d1"));
    }

    @Test
    public void testDownloadResumeAndMaxSpeedConfiguration() throws Exception {
        String url = DashServer.buildUrl("8317972546560417816", 1, 9, 1080, 123456L, "https://example.com/v.mp4");
        assertTrue(url.startsWith("http://127.0.0.1:"));

        java.io.File patchScript = new java.io.File("toolchain/patch_dex.py");
        assertTrue(patchScript.isFile());
        byte[] raw = new byte[(int) patchScript.length()];
        java.io.FileInputStream fis = new java.io.FileInputStream(patchScript);
        try {
            int off = 0;
            while (off < raw.length) {
                int n = fis.read(raw, off, raw.length - off);
                if (n < 0) break;
                off += n;
            }
        } finally {
            fis.close();
        }
        String script = new String(raw, "UTF-8");
        assertTrue("DownloadTaskImpl2.d pause persistence patch present",
                script.contains("0x9A85B0"));
        assertTrue("DownloadTaskImpl.d pause persistence patch present",
                script.contains("0x9AAE64"));
        assertTrue("DownloadUtil.i progress preservation patch present",
                script.contains("0x35F270"));
        assertTrue("Thread sleep throttle disabled in b.h()",
                script.contains("0x9B0FC4"));
        assertTrue("h.a()Z uses const/4 v0, 1 (0x1012) before return v0",
                script.contains("0xA07C88, 18, [0x1012, 0x000F]"));
        assertTrue("256 KiB download chunk buffer in lj.b$a.d()",
                script.contains("0xC4192C"));
        assertTrue("DownloadFileInfoTask.c size-reset patch present",
                script.contains("0x9ABCC4"));
        assertTrue("DownloadTaskImpl2.z empty-ranges failure check present",
                script.contains("0x9A817C"));
        assertTrue("DownloadTaskImpl2.e requires both progress >= size and r() == true",
                script.contains("0x003A, 0x00F9"));
        assertTrue("DownloadTaskImpl.e requires both progress >= size and r() == true",
                script.contains("0x003A, 0x00DD"));
        assertTrue("Premature EOF retry and slow-restart suppression in b.f()",
                script.contains("0x0029, 0x039C") && script.contains("0x2728, 0x0000"));
        assertTrue("16 MiB downloadRangeSize in oy.c.k() and oy.c.g()",
                script.contains("0x392B6C") && script.contains("0x392CA0"));
        assertTrue("Header range splitting disabled in DownloadTaskImpl2.z",
                script.contains("0x0828, 0x0000"));
        assertTrue("DownloadTaskImpl2.z loads DownloadTaskImpl2->a:c (0x412E) and not DownloadTaskImpl2->b (0x412F)",
                script.contains("0x0154, 0x412E") && !script.contains("0x0154, 0x412F"));
        assertTrue("HTTP/2 + 64-idle-connection pool in com.transsnet.downloader.core.b.e()",
                script.contains("0x9AB8CC") && script.contains("*([0x0000] * 15)"));
        assertTrue("Millisecond-accurate speed calculation in ly.g.y",
                script.contains("0xECBD") && script.contains("0x01F4"));
        java.lang.reflect.Method cfgMethod = DashServer.class.getDeclaredMethod(
                "configureDownloadClient", okhttp3.OkHttpClient.Builder.class);
        assertNotNull("DashServer.configureDownloadClient method present", cfgMethod);
        java.lang.reflect.Method ensureMethod = DashServer.class.getDeclaredMethod(
                "ensureDownloadClientInstalled");
        assertNotNull("DashServer.ensureDownloadClientInstalled method present", ensureMethod);
    }

    @Test
    public void testPortedDownloadHistory485AndScrollFixes() throws Exception {
        // 1. Verify assets/download_history.json exists and contains all 485 stitched entries (#1..#485)
        java.io.File assetJson = new java.io.File("app/src/main/assets/download_history.json");
        assertTrue("assets/download_history.json must exist", assetJson.isFile());
        byte[] jsonBytes = java.nio.file.Files.readAllBytes(assetJson.toPath());
        String jsonText = new String(jsonBytes, "UTF-8");
        assertTrue(jsonText.contains("\"rank\": 1"));
        assertTrue(jsonText.contains("\"1080P The Internship\""));
        assertTrue(jsonText.contains("\"rank\": 485"));
        assertTrue(jsonText.contains("\"480P No Sleep 'Til Christmas\""));

        // 2. Verify DownloadHistoryManager size and rank suffix helpers
        assertEquals(681574400L, hx.DownloadHistoryManager.parseSizeToExactBytes("650MB"));
        assertEquals(2147483648L, hx.DownloadHistoryManager.parseSizeToExactBytes("2.0GB"));
        assertEquals("650.0MB", hx.DownloadHistoryManager.formatBytes(681574400L));
        assertEquals("2.0GB", hx.DownloadHistoryManager.formatBytes(2147483648L));

        assertEquals("8317972546560417816",
                hx.CloudFrontPlayInfoClient.stripRankSuffix("8317972546560417816#6"));
        assertEquals("8317972546560417816",
                hx.CloudFrontPlayInfoClient.stripRankSuffix("8317972546560417816"));

        // 3. Verify SplashActivity.X(Object, Object, Object) bridge and DownloadHistoryPortDialog exist
        java.lang.reflect.Method bridgeMethod =
                com.transsion.subroom.activity.SplashActivity.class.getDeclaredMethod(
                        "X", Object.class, Object.class, Object.class);
        assertNotNull("SplashActivity.X 3-arg bridge must exist", bridgeMethod);
        assertNotNull(hx.DownloadHistoryPortDialog.class.getDeclaredMethod(
                "showBrowser", android.content.Context.class));
        assertNotNull(hx.DownloadHistoryPortDialog.class.getDeclaredMethod(
                "showForRank", android.content.Context.class, int.class));

        // 4. Verify fragment_file_manager.xml enables scroll|exitUntilCollapsed on the
        //    flDownloadingContainer wrapper and attaches DownloadsAppBarBehavior +
        //    DownloadsScrollingViewBehavior so multi-episode season downloads scroll smoothly
        //    and never produce negative MeasureSpec heights (~16,776,915 px ANR).
        java.io.File fmLayout = new java.io.File("app/src/main/res/layout/fragment_file_manager.xml");
        String fmXml = new String(java.nio.file.Files.readAllBytes(fmLayout.toPath()), "UTF-8");
        assertTrue("AppBarLayout child wrapping flDownloadingContainer must have scroll|exitUntilCollapsed",
                fmXml.contains("app:layout_scrollFlags=\"scroll|exitUntilCollapsed\""));
        assertTrue("AppBarLayout must use hx.DownloadsAppBarBehavior",
                fmXml.contains("app:layout_behavior=\"hx.DownloadsAppBarBehavior\""));
        assertTrue("NestedScrollableHost must use hx.DownloadsScrollingViewBehavior",
                fmXml.contains("app:layout_behavior=\"hx.DownloadsScrollingViewBehavior\""));
        assertNotNull(hx.DownloadsAppBarBehavior.class.getConstructor(
                android.content.Context.class, android.util.AttributeSet.class));
        assertNotNull(hx.DownloadsScrollingViewBehavior.class.getConstructor(
                android.content.Context.class, android.util.AttributeSet.class));

        int exactlyMode = 0x1 << 30;
        int sizeMask = ~(0x3 << 30);
        int spec1419 = (1419 & sizeMask) | exactlyMode;
        // Normal season download (10 episodes = 1576px, AppBarLayout = 1720px, scrollRange = 1576px):
        int normalClamped = hx.DownloadsScrollingViewBehavior.clampParentHeightMeasureSpec(spec1419, 1720, 1576);
        assertEquals(1419, normalClamped & sizeMask);
        assertEquals(1275, (normalClamped & sizeMask) - 1720 + 1576);
        // Transient 0 scrollRange or tiny split-screen: must clamp to 1720 (0px child) instead of -301 (16,776,915px):
        int transientClamped = hx.DownloadsScrollingViewBehavior.clampParentHeightMeasureSpec(spec1419, 1720, 0);
        assertEquals(1720, transientClamped & sizeMask);
        assertEquals(0, (transientClamped & sizeMask) - 1720 + 0);

        // 5. Verify DEX patches for DownloadEsHelper.A (0x351D64), DownloadUtil.s (0x3602EC),
        //    DownloadListBaseFragment.D0 (0x9BAC78), ly.f.A (0xB17C3C), LocalVideoNotExistUtil$download$1 (0xA05120),
        //    DownloadedBaseFragment.B0 (0x9D6280), and scroll-reset fixes (0x9D5B7C, 0x9D5C24, 0x9DA49C, 0x9B7228)
        java.io.File patchScript = new java.io.File("toolchain/patch_dex.py");
        String script = new String(java.nio.file.Files.readAllBytes(patchScript.toPath()), "UTF-8");
        assertTrue(script.contains("0x351D64"));
        assertTrue(script.contains("0x3602EC"));
        assertTrue(script.contains("0x9BAC78"));
        assertTrue(script.contains("0xB17C3C"));
        assertTrue(script.contains("0xA05120"));
        assertTrue(script.contains("0x9D6280"));
        assertTrue(script.contains("0x9D5B7C"));
        assertTrue(script.contains("0x9D5C24"));
        assertTrue(script.contains("0x9DA49C"));
        assertTrue(script.contains("0x9B7228"));

        // 6. Verify Series episode selection spec formatting, description, and redownload probe
        java.util.List<int[]> sampleEps = new java.util.ArrayList<int[]>();
        sampleEps.add(new int[]{1, 1});
        sampleEps.add(new int[]{1, 2});
        sampleEps.add(new int[]{2, 5});
        String spec = hx.DownloadHistoryManager.formatEpisodesSpec(sampleEps);
        assertEquals("1:1,1:2,2:5", spec);
        String desc = hx.DownloadHistoryManager.describeSelectedEpisodes(spec);
        assertEquals("3 EP (S1: 2ep; S2: 1ep)", desc);

        assertEquals(0L, hx.DashServer.probeExactLength("ported_1", 0, 0, 1080));
    }

    @Test
    public void testSearchResponseParsingV2AndV1AndSuggestAndUgc() {
        String v2Json = "{\"code\":0,\"message\":\"ok\",\"data\":{\"results\":["
                + "{\"topicType\":\"subject\",\"title\":\"Movies & TV\",\"subjects\":["
                + "{\"subjectId\":\"111\",\"title\":\"Mean Girls\",\"subjectType\":1,\"releaseDate\":\"2004-04-30\",\"cover\":{\"url\":\"https://img/mg2004.jpg\"}},"
                + "{\"subjectId\":\"222\",\"title\":\"Mean Girls\",\"subjectType\":1,\"releaseDate\":\"2024-01-12\",\"cover\":{\"url\":\"https://img/mg2024.jpg\"}}"
                + "]}]}}";
        String v1Json = "{\"code\":0,\"message\":\"ok\",\"data\":{"
                + "\"accurateSubject\":{\"subject\":{\"subjectId\":\"333\",\"title\":\"The Internship\",\"subjectType\":1,\"releaseDate\":\"2013-06-07\"}},"
                + "\"items\":[{\"subjectId\":\"111\",\"title\":\"Mean Girls\",\"subjectType\":1},"
                + "{\"subjectId\":\"444\",\"title\":\"Gen V\",\"subjectType\":2,\"totalEpisode\":8}]}}";
        String suggestJson = "{\"code\":0,\"message\":\"ok\",\"data\":{\"items\":["
                + "{\"type\":1,\"word\":\"Superman\",\"subject\":{\"subjectId\":\"555\",\"title\":\"Superman & Lois\",\"subjectType\":2}}"
                + "]}}";
        String ugcJson = "{\"code\":0,\"message\":\"ok\",\"data\":{\"_items\":["
                + "{\"topicType\":\"rank\",\"verticalRank\":{\"subjects\":[{\"subjectId\":\"666\",\"title\":\"Soorarai Pottru\",\"subjectType\":1}]}}"
                + "]}}";

        assertTrue(hx.CloudFrontPlayInfoClient.hasSearchSubjectsInJson(v2Json));
        assertTrue(hx.CloudFrontPlayInfoClient.hasSearchSubjectsInJson(v1Json));
        assertTrue(hx.CloudFrontPlayInfoClient.hasSearchSubjectsInJson(suggestJson));
        assertTrue(hx.CloudFrontPlayInfoClient.hasSearchSubjectsInJson(ugcJson));
        assertTrue(!hx.CloudFrontPlayInfoClient.hasSearchSubjectsInJson("{\"code\":0,\"data\":{\"items\":[]}}"));
        assertEquals("api6.aoneroom.com", hx.CloudFrontPlayInfoClient.getActiveHost());

        java.util.List<hx.DownloadHistoryManager.CandidateSubject> out =
                new java.util.ArrayList<hx.DownloadHistoryManager.CandidateSubject>();
        java.util.Set<String> seen = new java.util.HashSet<String>();
        hx.DownloadHistoryManager.parseSearchResponseInto(v2Json, out, seen);
        hx.DownloadHistoryManager.parseSearchResponseInto(v1Json, out, seen);
        hx.DownloadHistoryManager.parseSearchResponseInto(suggestJson, out, seen);
        hx.DownloadHistoryManager.parseSearchResponseInto(ugcJson, out, seen);

        assertEquals(6, out.size());
        assertEquals("111", out.get(0).subjectId);
        assertEquals("2004", out.get(0).getYear());
        assertEquals("222", out.get(1).subjectId);
        assertEquals("2024", out.get(1).getYear());
        assertEquals("333", out.get(2).subjectId);
        assertEquals("The Internship", out.get(2).title);
        assertEquals("444", out.get(3).subjectId);
        assertEquals(2, out.get(3).subjectType);
        assertEquals("555", out.get(4).subjectId);
        assertEquals("666", out.get(5).subjectId);

        assertEquals("Soorarai Pottru",
                hx.DownloadHistoryManager.simplifySearchQuery("Soorarai Pottru (Hindi)"));
        assertEquals("The Office",
                hx.DownloadHistoryManager.simplifySearchQuery("The Office S2"));
    }

    @Test
    public void testDownloadTargetAllocationPauseRestartAndCollisionSafety() throws Exception {
        java.io.File dir = java.nio.file.Files.createTempDirectory("moviebox-targets").toFile();
        try {
            // A target allocated before the first byte is written is durably owned, so pause/resume
            // and a fresh-process (app-close/reopen) allocation both reuse it.
            java.io.File paused = hx.DownloadFileAllocator.allocateTarget(dir, "Movie_1080P.mp4", "movie-A|1080");
            assertTrue(paused.exists());
            assertEquals(0L, paused.length());
            java.io.File resumed = hx.DownloadFileAllocator.allocateTarget(dir, "Movie_1080P.mp4", "movie-A|1080");
            java.io.File afterRestart = hx.DownloadFileAllocator.allocateTarget(dir, "Movie_1080P.mp4", "movie-A|1080");
            assertEquals(paused.getAbsolutePath(), resumed.getAbsolutePath());
            assertEquals(paused.getAbsolutePath(), afterRestart.getAbsolutePath());
            assertEquals(1, countVideoFiles(dir, "Movie_1080P"));

            // A legacy orphaned 0-byte duplicate is not retained when the same download is
            // allocated; an unowned zero-byte base stub is reused and duplicate stubs are removed.
            java.io.File legacyBase = new java.io.File(dir, "Legacy.mp4");
            java.io.File legacyDuplicate = new java.io.File(dir, "Legacy_1.mp4");
            assertTrue(legacyBase.createNewFile());
            assertTrue(legacyDuplicate.createNewFile());
            java.io.File legacyTarget = hx.DownloadFileAllocator.allocateTarget(dir, "Legacy.mp4", "legacy-movie|720");
            assertEquals(legacyBase.getAbsolutePath(), legacyTarget.getAbsolutePath());
            assertTrue(legacyBase.exists());
            assertFalse("unstarted orphan duplicate must be cleaned", legacyDuplicate.exists());

            // Partial-byte resumes keep both the path and downloaded bytes.
            java.io.FileOutputStream partialOut = new java.io.FileOutputStream(paused);
            partialOut.write(new byte[]{1, 2, 3, 4, 5});
            partialOut.close();
            java.io.File partialResume = hx.DownloadFileAllocator.allocateTarget(dir, "Movie_1080P.mp4", "movie-A|1080");
            assertEquals(paused.getAbsolutePath(), partialResume.getAbsolutePath());
            assertEquals(5L, partialResume.length());

            // Truly different download identities collide deterministically into _1/_2, and
            // the previous valid media files are never overwritten or deleted.
            java.io.File second = hx.DownloadFileAllocator.allocateTarget(dir, "Shared.mp4", "movie-B|720");
            java.io.FileOutputStream secondOut = new java.io.FileOutputStream(second);
            secondOut.write(new byte[]{11, 12, 13});
            secondOut.close();
            java.io.File third = hx.DownloadFileAllocator.allocateTarget(dir, "Shared.mp4", "movie-C|720");
            assertEquals("Shared_1.mp4", third.getName());
            java.io.FileOutputStream thirdOut = new java.io.FileOutputStream(third);
            thirdOut.write(new byte[]{21, 22});
            thirdOut.close();
            java.io.File fourth = hx.DownloadFileAllocator.allocateTarget(dir, "Shared.mp4", "movie-D|720");
            assertEquals("Shared_2.mp4", fourth.getName());
            assertEquals(3L, second.length());
            assertEquals(2L, third.length());
            assertTrue(fourth.exists());

            // A pending 0-byte target with a persisted different owner is not mistaken for
            // this download's orphan; it stays in place and the new task gets _1.
            java.io.File pendingOwner = hx.DownloadFileAllocator.allocateTarget(dir, "Pending.mp4", "pending-resource-A");
            java.io.File otherPending = hx.DownloadFileAllocator.allocateTarget(dir, "Pending.mp4", "pending-resource-B");
            assertEquals("Pending_1.mp4", otherPending.getName());
            assertTrue(pendingOwner.exists());
            assertEquals(0L, pendingOwner.length());

            // Existing unowned non-empty media is also preserved and forces a suffix.
            java.io.File preserved = new java.io.File(dir, "Existing.mp4");
            java.io.FileOutputStream keepOut = new java.io.FileOutputStream(preserved);
            keepOut.write(new byte[]{31, 32, 33, 34});
            keepOut.close();
            java.io.File newDownload = hx.DownloadFileAllocator.allocateTarget(dir, "Existing.mp4", "different-resource");
            assertEquals("Existing_1.mp4", newDownload.getName());
            assertEquals(4L, preserved.length());

            String build = new String(java.nio.file.Files.readAllBytes(new java.io.File("build.sh").toPath()), "UTF-8");
            String patcher = new String(java.nio.file.Files.readAllBytes(new java.io.File("toolchain/PatchDownloadTargets.java").toPath()), "UTF-8");
            assertTrue("target allocator patch must be run on classes2.dex", build.contains("PatchDownloadTargets"));
            assertTrue("native DownloadUtil.s must call the allocator", patcher.contains("hx/DownloadFileAllocator")
                    && patcher.contains("DownloadUtil.s"));
        } finally {
            deleteTree(dir);
        }
    }

    private static int countVideoFiles(java.io.File dir, String stem) {
        java.io.File[] files = dir.listFiles();
        int count = 0;
        if (files != null) for (java.io.File file : files)
            if (file.isFile() && (file.getName().equals(stem + ".mp4") || file.getName().matches(java.util.regex.Pattern.quote(stem) + "_\\d+\\.mp4"))) count++;
        return count;
    }

    private static void deleteTree(java.io.File file) {
        if (file == null || !file.exists()) return;
        java.io.File[] children = file.listFiles();
        if (children != null) for (java.io.File child : children) deleteTree(child);
        file.delete();
    }

    @Test
    public void testWatchHistoryRefreshKeepsItsVisibleRowAnchor() throws Exception {
        java.util.List<Object> before = new java.util.ArrayList<Object>();
        before.add(new FakeWatchHistoryRow("movie-a", 1, 1));
        before.add(new FakeWatchHistoryRow("series-42", 2, 7));
        before.add(new FakeWatchHistoryRow("movie-b", 1, 1));
        String anchor = hx.WatchHistoryScrollAnchor.stableItemKey(before.get(1));

        java.util.List<Object> refreshed = new java.util.ArrayList<Object>();
        refreshed.add(new FakeWatchHistoryRow("movie-new", 1, 1));
        refreshed.add(new FakeWatchHistoryRow("movie-a", 1, 1));
        refreshed.add(new FakeWatchHistoryRow("series-42", 2, 7));
        assertEquals("refreshed ordering must find the same subject and episode", 2,
                hx.WatchHistoryScrollAnchor.findPosition(refreshed, anchor));
        assertEquals(-1, hx.WatchHistoryScrollAnchor.findPosition(refreshed, "missing|id|1|1|"));

        String build = new String(java.nio.file.Files.readAllBytes(new java.io.File("build.sh").toPath()), "UTF-8");
        String patcher = new String(java.nio.file.Files.readAllBytes(
                new java.io.File("toolchain/PatchWatchHistoryScroll.java").toPath()), "UTF-8");
        assertTrue("watch-history scroll anchor must be injected into the native fragment", build.contains("PatchWatchHistoryScroll"));
        assertTrue("both watch-history list observers must route through the anchor helper",
                patcher.contains("method.getName().equals(\"R0\")")
                        && patcher.contains("method.getName().equals(\"S0\")")
                        && patcher.contains("WatchHistoryScrollAnchor") && patcher.contains("replaceData"));
    }

    public static final class FakeWatchHistoryRow {
        private final FakeWatchVideo streamVideo;
        public FakeWatchHistoryRow(String subjectId, int season, int episode) {
            streamVideo = new FakeWatchVideo(subjectId, season, episode);
        }
        public FakeWatchVideo getStreamVideo() { return streamVideo; }
    }

    public static final class FakeWatchVideo {
        private final String subjectId;
        private final int season;
        private final int episode;
        public FakeWatchVideo(String subjectId, int season, int episode) {
            this.subjectId = subjectId; this.season = season; this.episode = episode;
        }
        public String getSubjectId() { return subjectId; }
        public int getSe() { return season; }
        public int getEp() { return episode; }
    }

    @Test
    public void testDatabaseTransactionCommitAndNativeSearchIntegration() throws Exception {
        java.io.File mgrFile = new java.io.File("app/src/main/java/hx/DownloadHistoryManager.java");
        String mgrSrc = new String(java.nio.file.Files.readAllBytes(mgrFile.toPath()), "UTF-8");

        // 1. Verify SupportSQLiteDatabase (a4.d / b4.f) transaction calls:
        //    A() = beginTransaction(), I() = setTransactionSuccessful(), L() = endTransaction(),
        //    and Y() (beginTransactionReadOnly) must NEVER be called.
        assertTrue("Must call writableDb.A() (beginTransaction)",
                mgrSrc.contains("writableDb.A()"));
        assertTrue("Must call writableDb.I() (setTransactionSuccessful)",
                mgrSrc.contains("writableDb.I()"));
        assertTrue("Must call writableDb.L() (endTransaction)",
                mgrSrc.contains("writableDb.L()"));
        assertTrue("Must never call writableDb.Y() (beginTransactionReadOnly)",
                !mgrSrc.contains("writableDb.Y()"));

        // 2. Native q uses resourceId; K uses subjectId+se+ep, NOT subjectId -> List.
        assertTrue("Must clear and rebuild all native indexes",
                mgrSrc.contains("new String[]{\"c\", \"d\", \"e\"}"));
        assertTrue("Must use the actual native episode cache key",
                mgrSrc.contains("HistoryResources.episodeCacheKey(sid, bean.getSe(), bean.getEp())"));
        assertTrue("Must post my.a to FlowEventBus for DownloadedListFragment.n1()",
                mgrSrc.contains("my.a.class.getName()"));
        assertTrue("Must invoke native SearchApi (yq.g) for exact catalog search parity",
                mgrSrc.contains("invokeNativeSearchApi") && mgrSrc.contains("Class.forName(\"yq.g\""));

        // 3. Verify CloudFrontPlayInfoClient.searchSubjectsV2Json omits tabId on /search/v2
        java.io.File cfFile = new java.io.File("app/src/main/java/hx/CloudFrontPlayInfoClient.java");
        String cfSrc = new String(java.nio.file.Files.readAllBytes(cfFile.toPath()), "UTF-8");
        int v2Idx = cfSrc.indexOf("public static String searchSubjectsV2Json");
        int v1Idx = cfSrc.indexOf("public static String searchSubjectsV1Json");
        assertTrue(v2Idx > 0 && v1Idx > v2Idx);
        String v2MethodBody = cfSrc.substring(v2Idx, v1Idx);
        assertTrue("/search/v2 request body must omit tabId just like SearchResultViewModel",
                !v2MethodBody.contains("\"tabId\""));
    }
}
