package com.transsion.baselib.db.video;

import androidx.core.app.NotificationCompat;
import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cloud.config.utils.CommonUtils;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class n0 implements UGCVideoDetailPlayDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52445a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52446b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f52447c = new b();

    /* renamed from: d  reason: collision with root package name */
    private final e f52448d = new c();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `ugc_video_detail_play` (`collectionId`,`ugcVideoId`,`progress`,`title`,`coverUrl`,`thumbnail`,`position`,`type`,`cateLev1Id`,`cateLev2Id`,`cateLev3Id`,`cateLev4Id`,`timeStamp`,`subtitleSelectId`,`totalDuration`,`subjectDurationSeconds`,`averageHueLight`,`subjectType`,`hasDelete`,`playMode`,`downloadUrl`,`downloadResid`,`downloadFilePath`,`downloadSize`,`lastAdStartTimeStamp`,`lastAdEndTimeStamp`,`rewardPlayed`,`rewardUnlock`,`rewardFree`,`ops`,`uid`,`userName`,`userAvatar`,`description`,`videoStyle`,`kidId`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
            if (uGCVideoDetailPlayBean.getCollectionId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, uGCVideoDetailPlayBean.getCollectionId());
            }
            if (uGCVideoDetailPlayBean.getUgcVideoId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, uGCVideoDetailPlayBean.getUgcVideoId());
            }
            eVar.c(3, uGCVideoDetailPlayBean.getProgress());
            if (uGCVideoDetailPlayBean.getTitle() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, uGCVideoDetailPlayBean.getTitle());
            }
            if (uGCVideoDetailPlayBean.getCoverUrl() == null) {
                eVar.g(5);
            } else {
                eVar.j(5, uGCVideoDetailPlayBean.getCoverUrl());
            }
            if (uGCVideoDetailPlayBean.getThumbnail() == null) {
                eVar.g(6);
            } else {
                eVar.j(6, uGCVideoDetailPlayBean.getThumbnail());
            }
            eVar.c(7, (long) uGCVideoDetailPlayBean.getPosition());
            if (uGCVideoDetailPlayBean.getType() == null) {
                eVar.g(8);
            } else {
                eVar.j(8, uGCVideoDetailPlayBean.getType());
            }
            if (uGCVideoDetailPlayBean.getCateLev1Id() == null) {
                eVar.g(9);
            } else {
                eVar.c(9, (long) uGCVideoDetailPlayBean.getCateLev1Id().intValue());
            }
            if (uGCVideoDetailPlayBean.getCateLev2Id() == null) {
                eVar.g(10);
            } else {
                eVar.c(10, (long) uGCVideoDetailPlayBean.getCateLev2Id().intValue());
            }
            if (uGCVideoDetailPlayBean.getCateLev3Id() == null) {
                eVar.g(11);
            } else {
                eVar.c(11, (long) uGCVideoDetailPlayBean.getCateLev3Id().intValue());
            }
            if (uGCVideoDetailPlayBean.getCateLev4Id() == null) {
                eVar.g(12);
            } else {
                eVar.c(12, (long) uGCVideoDetailPlayBean.getCateLev4Id().intValue());
            }
            eVar.c(13, uGCVideoDetailPlayBean.getTimeStamp());
            if (uGCVideoDetailPlayBean.getSubtitleSelectId() == null) {
                eVar.g(14);
            } else {
                eVar.j(14, uGCVideoDetailPlayBean.getSubtitleSelectId());
            }
            if (uGCVideoDetailPlayBean.getTotalDuration() == null) {
                eVar.g(15);
            } else {
                eVar.c(15, uGCVideoDetailPlayBean.getTotalDuration().longValue());
            }
            if (uGCVideoDetailPlayBean.getSubjectDurationSeconds() == null) {
                eVar.g(16);
            } else {
                eVar.c(16, uGCVideoDetailPlayBean.getSubjectDurationSeconds().longValue());
            }
            if (uGCVideoDetailPlayBean.getAverageHueLight() == null) {
                eVar.g(17);
            } else {
                eVar.j(17, uGCVideoDetailPlayBean.getAverageHueLight());
            }
            if (uGCVideoDetailPlayBean.getSubjectType() == null) {
                eVar.g(18);
            } else {
                eVar.c(18, (long) uGCVideoDetailPlayBean.getSubjectType().intValue());
            }
            eVar.c(19, uGCVideoDetailPlayBean.getHasDelete() ? 1 : 0);
            if (uGCVideoDetailPlayBean.getPlayMode() == null) {
                eVar.g(20);
            } else {
                eVar.j(20, uGCVideoDetailPlayBean.getPlayMode());
            }
            if (uGCVideoDetailPlayBean.getDownloadUrl() == null) {
                eVar.g(21);
            } else {
                eVar.j(21, uGCVideoDetailPlayBean.getDownloadUrl());
            }
            if (uGCVideoDetailPlayBean.getDownloadResid() == null) {
                eVar.g(22);
            } else {
                eVar.j(22, uGCVideoDetailPlayBean.getDownloadResid());
            }
            if (uGCVideoDetailPlayBean.getDownloadFilePath() == null) {
                eVar.g(23);
            } else {
                eVar.j(23, uGCVideoDetailPlayBean.getDownloadFilePath());
            }
            eVar.c(24, uGCVideoDetailPlayBean.getDownloadSize());
            if (uGCVideoDetailPlayBean.getLastAdStartTimeStamp() == null) {
                eVar.g(25);
            } else {
                eVar.c(25, uGCVideoDetailPlayBean.getLastAdStartTimeStamp().longValue());
            }
            if (uGCVideoDetailPlayBean.getLastAdEndTimeStamp() == null) {
                eVar.g(26);
            } else {
                eVar.c(26, uGCVideoDetailPlayBean.getLastAdEndTimeStamp().longValue());
            }
            eVar.c(27, uGCVideoDetailPlayBean.getRewardPlayed() ? 1 : 0);
            eVar.c(28, uGCVideoDetailPlayBean.getRewardUnlock() ? 1 : 0);
            eVar.c(29, uGCVideoDetailPlayBean.getRewardFree() ? 1 : 0);
            if (uGCVideoDetailPlayBean.getOps() == null) {
                eVar.g(30);
            } else {
                eVar.j(30, uGCVideoDetailPlayBean.getOps());
            }
            if (uGCVideoDetailPlayBean.getUid() == null) {
                eVar.g(31);
            } else {
                eVar.j(31, uGCVideoDetailPlayBean.getUid());
            }
            if (uGCVideoDetailPlayBean.getUserName() == null) {
                eVar.g(32);
            } else {
                eVar.j(32, uGCVideoDetailPlayBean.getUserName());
            }
            if (uGCVideoDetailPlayBean.getUserAvatar() == null) {
                eVar.g(33);
            } else {
                eVar.j(33, uGCVideoDetailPlayBean.getUserAvatar());
            }
            if (uGCVideoDetailPlayBean.getDescription() == null) {
                eVar.g(34);
            } else {
                eVar.j(34, uGCVideoDetailPlayBean.getDescription());
            }
            if (uGCVideoDetailPlayBean.getVideoStyle() == null) {
                eVar.g(35);
            } else {
                eVar.j(35, uGCVideoDetailPlayBean.getVideoStyle());
            }
            if (uGCVideoDetailPlayBean.getKidId() == null) {
                eVar.g(36);
            } else {
                eVar.j(36, uGCVideoDetailPlayBean.getKidId());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `ugc_video_detail_play` WHERE `collectionId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
            if (uGCVideoDetailPlayBean.getCollectionId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, uGCVideoDetailPlayBean.getCollectionId());
            }
        }
    }

    /* compiled from: source */
    class c extends e {
        c() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `ugc_video_detail_play` SET `collectionId` = ?,`ugcVideoId` = ?,`progress` = ?,`title` = ?,`coverUrl` = ?,`thumbnail` = ?,`position` = ?,`type` = ?,`cateLev1Id` = ?,`cateLev2Id` = ?,`cateLev3Id` = ?,`cateLev4Id` = ?,`timeStamp` = ?,`subtitleSelectId` = ?,`totalDuration` = ?,`subjectDurationSeconds` = ?,`averageHueLight` = ?,`subjectType` = ?,`hasDelete` = ?,`playMode` = ?,`downloadUrl` = ?,`downloadResid` = ?,`downloadFilePath` = ?,`downloadSize` = ?,`lastAdStartTimeStamp` = ?,`lastAdEndTimeStamp` = ?,`rewardPlayed` = ?,`rewardUnlock` = ?,`rewardFree` = ?,`ops` = ?,`uid` = ?,`userName` = ?,`userAvatar` = ?,`description` = ?,`videoStyle` = ?,`kidId` = ? WHERE `collectionId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, UGCVideoDetailPlayBean uGCVideoDetailPlayBean) {
            if (uGCVideoDetailPlayBean.getCollectionId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, uGCVideoDetailPlayBean.getCollectionId());
            }
            if (uGCVideoDetailPlayBean.getUgcVideoId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, uGCVideoDetailPlayBean.getUgcVideoId());
            }
            eVar.c(3, uGCVideoDetailPlayBean.getProgress());
            if (uGCVideoDetailPlayBean.getTitle() == null) {
                eVar.g(4);
            } else {
                eVar.j(4, uGCVideoDetailPlayBean.getTitle());
            }
            if (uGCVideoDetailPlayBean.getCoverUrl() == null) {
                eVar.g(5);
            } else {
                eVar.j(5, uGCVideoDetailPlayBean.getCoverUrl());
            }
            if (uGCVideoDetailPlayBean.getThumbnail() == null) {
                eVar.g(6);
            } else {
                eVar.j(6, uGCVideoDetailPlayBean.getThumbnail());
            }
            eVar.c(7, (long) uGCVideoDetailPlayBean.getPosition());
            if (uGCVideoDetailPlayBean.getType() == null) {
                eVar.g(8);
            } else {
                eVar.j(8, uGCVideoDetailPlayBean.getType());
            }
            if (uGCVideoDetailPlayBean.getCateLev1Id() == null) {
                eVar.g(9);
            } else {
                eVar.c(9, (long) uGCVideoDetailPlayBean.getCateLev1Id().intValue());
            }
            if (uGCVideoDetailPlayBean.getCateLev2Id() == null) {
                eVar.g(10);
            } else {
                eVar.c(10, (long) uGCVideoDetailPlayBean.getCateLev2Id().intValue());
            }
            if (uGCVideoDetailPlayBean.getCateLev3Id() == null) {
                eVar.g(11);
            } else {
                eVar.c(11, (long) uGCVideoDetailPlayBean.getCateLev3Id().intValue());
            }
            if (uGCVideoDetailPlayBean.getCateLev4Id() == null) {
                eVar.g(12);
            } else {
                eVar.c(12, (long) uGCVideoDetailPlayBean.getCateLev4Id().intValue());
            }
            eVar.c(13, uGCVideoDetailPlayBean.getTimeStamp());
            if (uGCVideoDetailPlayBean.getSubtitleSelectId() == null) {
                eVar.g(14);
            } else {
                eVar.j(14, uGCVideoDetailPlayBean.getSubtitleSelectId());
            }
            if (uGCVideoDetailPlayBean.getTotalDuration() == null) {
                eVar.g(15);
            } else {
                eVar.c(15, uGCVideoDetailPlayBean.getTotalDuration().longValue());
            }
            if (uGCVideoDetailPlayBean.getSubjectDurationSeconds() == null) {
                eVar.g(16);
            } else {
                eVar.c(16, uGCVideoDetailPlayBean.getSubjectDurationSeconds().longValue());
            }
            if (uGCVideoDetailPlayBean.getAverageHueLight() == null) {
                eVar.g(17);
            } else {
                eVar.j(17, uGCVideoDetailPlayBean.getAverageHueLight());
            }
            if (uGCVideoDetailPlayBean.getSubjectType() == null) {
                eVar.g(18);
            } else {
                eVar.c(18, (long) uGCVideoDetailPlayBean.getSubjectType().intValue());
            }
            eVar.c(19, uGCVideoDetailPlayBean.getHasDelete() ? 1 : 0);
            if (uGCVideoDetailPlayBean.getPlayMode() == null) {
                eVar.g(20);
            } else {
                eVar.j(20, uGCVideoDetailPlayBean.getPlayMode());
            }
            if (uGCVideoDetailPlayBean.getDownloadUrl() == null) {
                eVar.g(21);
            } else {
                eVar.j(21, uGCVideoDetailPlayBean.getDownloadUrl());
            }
            if (uGCVideoDetailPlayBean.getDownloadResid() == null) {
                eVar.g(22);
            } else {
                eVar.j(22, uGCVideoDetailPlayBean.getDownloadResid());
            }
            if (uGCVideoDetailPlayBean.getDownloadFilePath() == null) {
                eVar.g(23);
            } else {
                eVar.j(23, uGCVideoDetailPlayBean.getDownloadFilePath());
            }
            eVar.c(24, uGCVideoDetailPlayBean.getDownloadSize());
            if (uGCVideoDetailPlayBean.getLastAdStartTimeStamp() == null) {
                eVar.g(25);
            } else {
                eVar.c(25, uGCVideoDetailPlayBean.getLastAdStartTimeStamp().longValue());
            }
            if (uGCVideoDetailPlayBean.getLastAdEndTimeStamp() == null) {
                eVar.g(26);
            } else {
                eVar.c(26, uGCVideoDetailPlayBean.getLastAdEndTimeStamp().longValue());
            }
            eVar.c(27, uGCVideoDetailPlayBean.getRewardPlayed() ? 1 : 0);
            eVar.c(28, uGCVideoDetailPlayBean.getRewardUnlock() ? 1 : 0);
            eVar.c(29, uGCVideoDetailPlayBean.getRewardFree() ? 1 : 0);
            if (uGCVideoDetailPlayBean.getOps() == null) {
                eVar.g(30);
            } else {
                eVar.j(30, uGCVideoDetailPlayBean.getOps());
            }
            if (uGCVideoDetailPlayBean.getUid() == null) {
                eVar.g(31);
            } else {
                eVar.j(31, uGCVideoDetailPlayBean.getUid());
            }
            if (uGCVideoDetailPlayBean.getUserName() == null) {
                eVar.g(32);
            } else {
                eVar.j(32, uGCVideoDetailPlayBean.getUserName());
            }
            if (uGCVideoDetailPlayBean.getUserAvatar() == null) {
                eVar.g(33);
            } else {
                eVar.j(33, uGCVideoDetailPlayBean.getUserAvatar());
            }
            if (uGCVideoDetailPlayBean.getDescription() == null) {
                eVar.g(34);
            } else {
                eVar.j(34, uGCVideoDetailPlayBean.getDescription());
            }
            if (uGCVideoDetailPlayBean.getVideoStyle() == null) {
                eVar.g(35);
            } else {
                eVar.j(35, uGCVideoDetailPlayBean.getVideoStyle());
            }
            if (uGCVideoDetailPlayBean.getKidId() == null) {
                eVar.g(36);
            } else {
                eVar.j(36, uGCVideoDetailPlayBean.getKidId());
            }
            if (uGCVideoDetailPlayBean.getCollectionId() == null) {
                eVar.g(37);
            } else {
                eVar.j(37, uGCVideoDetailPlayBean.getCollectionId());
            }
        }
    }

    public n0(RoomDatabase roomDatabase) {
        this.f52445a = roomDatabase;
    }

    public static List P() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit Q(z3.b bVar) {
        z3.e D0 = bVar.D0("DELETE FROM UGC_VIDEO_DETAIL_PLAY");
        try {
            D0.A0();
            return Unit.f74408a;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit R(String str, z3.b bVar) {
        z3.e D0 = bVar.D0("DELETE FROM UGC_VIDEO_DETAIL_PLAY WHERE ugcVideoId=?");
        if (str == null) {
            try {
                D0.g(1);
            } catch (Throwable th2) {
                D0.close();
                throw th2;
            }
        } else {
            D0.j(1, str);
        }
        D0.A0();
        Unit unit = Unit.f74408a;
        D0.close();
        return unit;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List S(String str, int i11, int i12, z3.b bVar) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i13;
        String str6;
        int i14;
        String str7;
        int i15;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str8;
        int i16;
        Long l11;
        int i17;
        int i18;
        Long valueOf;
        String str9;
        int i19;
        int i20;
        Integer valueOf2;
        int i21;
        boolean z10;
        int i22;
        String str10;
        int i23;
        String str11;
        int i24;
        int i25;
        String str12;
        int i26;
        String str13;
        int i27;
        Long l12;
        int i28;
        int i29;
        Long valueOf3;
        int i30;
        int i31;
        boolean z11;
        int i32;
        boolean z12;
        boolean z13;
        int i33;
        String str14;
        int i34;
        String str15;
        int i35;
        int i36;
        String str16;
        int i37;
        String str17;
        int i38;
        String str18;
        int i39;
        String str19;
        int i40;
        String str20 = str;
        z3.e D0 = bVar.D0("SELECT * FROM ugc_video_detail_play WHERE kidId = ? AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' AND rowid IN (SELECT rowid FROM (SELECT rowid, collectionId, MAX(timeStamp) as maxTimeStamp FROM ugc_video_detail_play WHERE kidId = ? AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' GROUP BY collectionId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?");
        if (str20 == null) {
            try {
                D0.g(1);
            } catch (Throwable th2) {
                D0.close();
                throw th2;
            }
        } else {
            D0.j(1, str20);
        }
        if (str20 == null) {
            D0.g(2);
        } else {
            D0.j(2, str20);
        }
        D0.c(3, (long) i11);
        D0.c(4, (long) i12);
        int d11 = k.d(D0, "collectionId");
        int d12 = k.d(D0, "ugcVideoId");
        int d13 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
        int d14 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
        int d15 = k.d(D0, "coverUrl");
        int d16 = k.d(D0, "thumbnail");
        int d17 = k.d(D0, RequestParameters.POSITION);
        int d18 = k.d(D0, NativeComponentConstants.KEY_COMPONENT_TYPE);
        int d19 = k.d(D0, "cateLev1Id");
        int d20 = k.d(D0, "cateLev2Id");
        int d21 = k.d(D0, "cateLev3Id");
        int d22 = k.d(D0, "cateLev4Id");
        int d23 = k.d(D0, "timeStamp");
        int d24 = k.d(D0, "subtitleSelectId");
        int d25 = k.d(D0, "totalDuration");
        int d26 = k.d(D0, "subjectDurationSeconds");
        int d27 = k.d(D0, "averageHueLight");
        int d28 = k.d(D0, "subjectType");
        int d29 = k.d(D0, "hasDelete");
        int d30 = k.d(D0, "playMode");
        int d31 = k.d(D0, "downloadUrl");
        int d32 = k.d(D0, "downloadResid");
        int d33 = k.d(D0, "downloadFilePath");
        int d34 = k.d(D0, "downloadSize");
        int d35 = k.d(D0, "lastAdStartTimeStamp");
        int d36 = k.d(D0, "lastAdEndTimeStamp");
        int d37 = k.d(D0, "rewardPlayed");
        int d38 = k.d(D0, "rewardUnlock");
        int d39 = k.d(D0, "rewardFree");
        int d40 = k.d(D0, "ops");
        int d41 = k.d(D0, CommonUtils.PARAM_UID);
        int d42 = k.d(D0, "userName");
        int d43 = k.d(D0, "userAvatar");
        int d44 = k.d(D0, TrackingKey.DESCRIPTION);
        int d45 = k.d(D0, "videoStyle");
        int d46 = k.d(D0, "kidId");
        ArrayList arrayList = new ArrayList();
        while (D0.A0()) {
            String str21 = null;
            if (D0.isNull(d11)) {
                str2 = null;
            } else {
                str2 = D0.n0(d11);
            }
            if (D0.isNull(d12)) {
                str3 = null;
            } else {
                str3 = D0.n0(d12);
            }
            long j11 = D0.getLong(d13);
            if (D0.isNull(d14)) {
                str4 = null;
            } else {
                str4 = D0.n0(d14);
            }
            if (D0.isNull(d15)) {
                str5 = null;
            } else {
                str5 = D0.n0(d15);
            }
            if (D0.isNull(d16)) {
                i14 = d12;
                i13 = d13;
                str6 = null;
            } else {
                i13 = d13;
                str6 = D0.n0(d16);
                i14 = d12;
            }
            int i41 = (int) D0.getLong(d17);
            if (D0.isNull(d18)) {
                str7 = null;
            } else {
                str7 = D0.n0(d18);
            }
            if (D0.isNull(d19)) {
                i15 = d14;
                num = null;
            } else {
                i15 = d14;
                num = Integer.valueOf((int) D0.getLong(d19));
            }
            if (D0.isNull(d20)) {
                num2 = null;
            } else {
                num2 = Integer.valueOf((int) D0.getLong(d20));
            }
            if (D0.isNull(d21)) {
                num3 = null;
            } else {
                num3 = Integer.valueOf((int) D0.getLong(d21));
            }
            if (D0.isNull(d22)) {
                num4 = null;
            } else {
                num4 = Integer.valueOf((int) D0.getLong(d22));
            }
            long j12 = D0.getLong(d23);
            if (D0.isNull(d24)) {
                i16 = d25;
                str8 = null;
            } else {
                str8 = D0.n0(d24);
                i16 = d25;
            }
            if (D0.isNull(i16)) {
                i17 = d26;
                l11 = null;
            } else {
                l11 = Long.valueOf(D0.getLong(i16));
                i17 = d26;
            }
            if (D0.isNull(i17)) {
                i18 = d11;
                valueOf = null;
            } else {
                i18 = d11;
                valueOf = Long.valueOf(D0.getLong(i17));
            }
            int i42 = d27;
            if (D0.isNull(i42)) {
                d27 = i42;
                i19 = d28;
                str9 = null;
            } else {
                String n02 = D0.n0(i42);
                d27 = i42;
                i19 = d28;
                str9 = n02;
            }
            if (D0.isNull(i19)) {
                i20 = i16;
                d26 = i17;
                i21 = d29;
                valueOf2 = null;
            } else {
                i20 = i16;
                d26 = i17;
                valueOf2 = Integer.valueOf((int) D0.getLong(i19));
                i21 = d29;
            }
            int i43 = d15;
            if (((int) D0.getLong(i21)) != 0) {
                i22 = d30;
                z10 = true;
            } else {
                i22 = d30;
                z10 = false;
            }
            if (D0.isNull(i22)) {
                i23 = d31;
                str10 = null;
            } else {
                str10 = D0.n0(i22);
                i23 = d31;
            }
            if (D0.isNull(i23)) {
                i24 = i19;
                i25 = d32;
                str11 = null;
            } else {
                str11 = D0.n0(i23);
                i24 = i19;
                i25 = d32;
            }
            if (D0.isNull(i25)) {
                d32 = i25;
                i26 = d33;
                str12 = null;
            } else {
                str12 = D0.n0(i25);
                d32 = i25;
                i26 = d33;
            }
            if (D0.isNull(i26)) {
                d33 = i26;
                i27 = d34;
                str13 = null;
            } else {
                str13 = D0.n0(i26);
                d33 = i26;
                i27 = d34;
            }
            long j13 = D0.getLong(i27);
            d34 = i27;
            int i44 = d35;
            if (D0.isNull(i44)) {
                d35 = i44;
                i28 = d36;
                l12 = null;
            } else {
                l12 = Long.valueOf(D0.getLong(i44));
                d35 = i44;
                i28 = d36;
            }
            if (D0.isNull(i28)) {
                d36 = i28;
                i29 = i22;
                i30 = d37;
                valueOf3 = null;
            } else {
                i29 = i22;
                valueOf3 = Long.valueOf(D0.getLong(i28));
                d36 = i28;
                i30 = d37;
            }
            int i45 = i21;
            if (((int) D0.getLong(i30)) != 0) {
                i31 = d38;
                z11 = true;
            } else {
                i31 = d38;
                z11 = false;
            }
            int i46 = i23;
            if (((int) D0.getLong(i31)) != 0) {
                i32 = d39;
                z12 = true;
            } else {
                i32 = d39;
                z12 = false;
            }
            int i47 = d16;
            if (((int) D0.getLong(i32)) != 0) {
                i33 = d40;
                z13 = true;
            } else {
                i33 = d40;
                z13 = false;
            }
            if (D0.isNull(i33)) {
                i34 = d41;
                str14 = null;
            } else {
                str14 = D0.n0(i33);
                i34 = d41;
            }
            if (D0.isNull(i34)) {
                i35 = i30;
                i36 = d42;
                str15 = null;
            } else {
                str15 = D0.n0(i34);
                i35 = i30;
                i36 = d42;
            }
            if (D0.isNull(i36)) {
                d42 = i36;
                i37 = d43;
                str16 = null;
            } else {
                d42 = i36;
                str16 = D0.n0(i36);
                i37 = d43;
            }
            if (D0.isNull(i37)) {
                d43 = i37;
                i38 = d44;
                str17 = null;
            } else {
                d43 = i37;
                str17 = D0.n0(i37);
                i38 = d44;
            }
            if (D0.isNull(i38)) {
                d44 = i38;
                i39 = d45;
                str18 = null;
            } else {
                d44 = i38;
                str18 = D0.n0(i38);
                i39 = d45;
            }
            if (D0.isNull(i39)) {
                d45 = i39;
                i40 = d46;
                str19 = null;
            } else {
                d45 = i39;
                str19 = D0.n0(i39);
                i40 = d46;
            }
            if (!D0.isNull(i40)) {
                str21 = D0.n0(i40);
            }
            d46 = i40;
            arrayList.add(new UGCVideoDetailPlayBean(str2, str3, j11, str4, str5, str6, i41, str7, num, num2, num3, num4, j12, str8, l11, valueOf, str9, valueOf2, z10, str10, str11, str12, str13, j13, l12, valueOf3, z11, z12, z13, str14, str15, str16, str17, str18, str19, str21));
            d11 = i18;
            d40 = i33;
            d41 = i34;
            d25 = i20;
            d15 = i43;
            d28 = i24;
            d29 = i45;
            d31 = i46;
            d16 = i47;
            d12 = i14;
            d38 = i31;
            d39 = i32;
            d37 = i35;
            d13 = i13;
            d14 = i15;
            d30 = i29;
        }
        D0.close();
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List T(int i11, int i12, z3.b bVar) {
        String str;
        String str2;
        String str3;
        String str4;
        int i13;
        String str5;
        int i14;
        String str6;
        int i15;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str7;
        int i16;
        Long l11;
        int i17;
        Long l12;
        int i18;
        String str8;
        int i19;
        int i20;
        int i21;
        Integer valueOf;
        int i22;
        boolean z10;
        int i23;
        String str9;
        int i24;
        String str10;
        int i25;
        int i26;
        String str11;
        int i27;
        String str12;
        int i28;
        Long l13;
        int i29;
        int i30;
        Long valueOf2;
        int i31;
        int i32;
        boolean z11;
        int i33;
        boolean z12;
        boolean z13;
        int i34;
        String str13;
        int i35;
        String str14;
        int i36;
        String str15;
        int i37;
        String str16;
        int i38;
        String str17;
        int i39;
        String str18;
        int i40;
        z3.e D0 = bVar.D0("SELECT * FROM ugc_video_detail_play WHERE (kidId IS NULL OR kidId = '') AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' AND rowid IN (SELECT rowid FROM (SELECT rowid, collectionId, MAX(timeStamp) as maxTimeStamp FROM ugc_video_detail_play WHERE (kidId IS NULL OR kidId = '') AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' GROUP BY collectionId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?");
        try {
            D0.c(1, (long) i11);
            D0.c(2, (long) i12);
            int d11 = k.d(D0, "collectionId");
            int d12 = k.d(D0, "ugcVideoId");
            int d13 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
            int d14 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
            int d15 = k.d(D0, "coverUrl");
            int d16 = k.d(D0, "thumbnail");
            int d17 = k.d(D0, RequestParameters.POSITION);
            int d18 = k.d(D0, NativeComponentConstants.KEY_COMPONENT_TYPE);
            int d19 = k.d(D0, "cateLev1Id");
            int d20 = k.d(D0, "cateLev2Id");
            int d21 = k.d(D0, "cateLev3Id");
            int d22 = k.d(D0, "cateLev4Id");
            int d23 = k.d(D0, "timeStamp");
            int d24 = k.d(D0, "subtitleSelectId");
            int d25 = k.d(D0, "totalDuration");
            int d26 = k.d(D0, "subjectDurationSeconds");
            int d27 = k.d(D0, "averageHueLight");
            int d28 = k.d(D0, "subjectType");
            int d29 = k.d(D0, "hasDelete");
            int d30 = k.d(D0, "playMode");
            int d31 = k.d(D0, "downloadUrl");
            int d32 = k.d(D0, "downloadResid");
            int d33 = k.d(D0, "downloadFilePath");
            int d34 = k.d(D0, "downloadSize");
            int d35 = k.d(D0, "lastAdStartTimeStamp");
            int d36 = k.d(D0, "lastAdEndTimeStamp");
            int d37 = k.d(D0, "rewardPlayed");
            int d38 = k.d(D0, "rewardUnlock");
            int d39 = k.d(D0, "rewardFree");
            int d40 = k.d(D0, "ops");
            int d41 = k.d(D0, CommonUtils.PARAM_UID);
            int d42 = k.d(D0, "userName");
            int d43 = k.d(D0, "userAvatar");
            int d44 = k.d(D0, TrackingKey.DESCRIPTION);
            int d45 = k.d(D0, "videoStyle");
            int d46 = k.d(D0, "kidId");
            ArrayList arrayList = new ArrayList();
            while (D0.A0()) {
                String str19 = null;
                if (D0.isNull(d11)) {
                    str = null;
                } else {
                    str = D0.n0(d11);
                }
                if (D0.isNull(d12)) {
                    str2 = null;
                } else {
                    str2 = D0.n0(d12);
                }
                long j11 = D0.getLong(d13);
                if (D0.isNull(d14)) {
                    str3 = null;
                } else {
                    str3 = D0.n0(d14);
                }
                if (D0.isNull(d15)) {
                    str4 = null;
                } else {
                    str4 = D0.n0(d15);
                }
                if (D0.isNull(d16)) {
                    i14 = d11;
                    i13 = d12;
                    str5 = null;
                } else {
                    i13 = d12;
                    str5 = D0.n0(d16);
                    i14 = d11;
                }
                int i41 = (int) D0.getLong(d17);
                if (D0.isNull(d18)) {
                    str6 = null;
                } else {
                    str6 = D0.n0(d18);
                }
                if (D0.isNull(d19)) {
                    i15 = d13;
                    num = null;
                } else {
                    i15 = d13;
                    num = Integer.valueOf((int) D0.getLong(d19));
                }
                if (D0.isNull(d20)) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf((int) D0.getLong(d20));
                }
                if (D0.isNull(d21)) {
                    num3 = null;
                } else {
                    num3 = Integer.valueOf((int) D0.getLong(d21));
                }
                if (D0.isNull(d22)) {
                    num4 = null;
                } else {
                    num4 = Integer.valueOf((int) D0.getLong(d22));
                }
                long j12 = D0.getLong(d23);
                if (D0.isNull(d24)) {
                    i16 = d25;
                    str7 = null;
                } else {
                    str7 = D0.n0(d24);
                    i16 = d25;
                }
                if (D0.isNull(i16)) {
                    i17 = d26;
                    l11 = null;
                } else {
                    l11 = Long.valueOf(D0.getLong(i16));
                    i17 = d26;
                }
                if (D0.isNull(i17)) {
                    d25 = i16;
                    i18 = d27;
                    l12 = null;
                } else {
                    d25 = i16;
                    i18 = d27;
                    l12 = Long.valueOf(D0.getLong(i17));
                }
                if (D0.isNull(i18)) {
                    d27 = i18;
                    i19 = d28;
                    str8 = null;
                } else {
                    str8 = D0.n0(i18);
                    d27 = i18;
                    i19 = d28;
                }
                if (D0.isNull(i19)) {
                    i20 = i17;
                    i21 = d14;
                    i22 = d29;
                    valueOf = null;
                } else {
                    i20 = i17;
                    i21 = d14;
                    valueOf = Integer.valueOf((int) D0.getLong(i19));
                    i22 = d29;
                }
                int i42 = d15;
                if (((int) D0.getLong(i22)) != 0) {
                    i23 = d30;
                    z10 = true;
                } else {
                    i23 = d30;
                    z10 = false;
                }
                if (D0.isNull(i23)) {
                    i24 = d31;
                    str9 = null;
                } else {
                    str9 = D0.n0(i23);
                    i24 = d31;
                }
                if (D0.isNull(i24)) {
                    i25 = i19;
                    i26 = d32;
                    str10 = null;
                } else {
                    str10 = D0.n0(i24);
                    i25 = i19;
                    i26 = d32;
                }
                if (D0.isNull(i26)) {
                    d32 = i26;
                    i27 = d33;
                    str11 = null;
                } else {
                    str11 = D0.n0(i26);
                    d32 = i26;
                    i27 = d33;
                }
                if (D0.isNull(i27)) {
                    d33 = i27;
                    i28 = d34;
                    str12 = null;
                } else {
                    str12 = D0.n0(i27);
                    d33 = i27;
                    i28 = d34;
                }
                long j13 = D0.getLong(i28);
                d34 = i28;
                int i43 = d35;
                if (D0.isNull(i43)) {
                    d35 = i43;
                    i29 = d36;
                    l13 = null;
                } else {
                    l13 = Long.valueOf(D0.getLong(i43));
                    d35 = i43;
                    i29 = d36;
                }
                if (D0.isNull(i29)) {
                    d36 = i29;
                    i30 = i23;
                    i31 = d37;
                    valueOf2 = null;
                } else {
                    i30 = i23;
                    valueOf2 = Long.valueOf(D0.getLong(i29));
                    d36 = i29;
                    i31 = d37;
                }
                int i44 = i22;
                if (((int) D0.getLong(i31)) != 0) {
                    i32 = d38;
                    z11 = true;
                } else {
                    i32 = d38;
                    z11 = false;
                }
                int i45 = i24;
                int i46 = i31;
                if (((int) D0.getLong(i32)) != 0) {
                    i33 = d39;
                    z12 = true;
                } else {
                    i33 = d39;
                    z12 = false;
                }
                int i47 = i32;
                if (((int) D0.getLong(i33)) != 0) {
                    i34 = d40;
                    z13 = true;
                } else {
                    i34 = d40;
                    z13 = false;
                }
                if (D0.isNull(i34)) {
                    i35 = d41;
                    str13 = null;
                } else {
                    str13 = D0.n0(i34);
                    i35 = d41;
                }
                if (D0.isNull(i35)) {
                    d40 = i34;
                    i36 = d42;
                    str14 = null;
                } else {
                    d40 = i34;
                    str14 = D0.n0(i35);
                    i36 = d42;
                }
                if (D0.isNull(i36)) {
                    d42 = i36;
                    i37 = d43;
                    str15 = null;
                } else {
                    d42 = i36;
                    str15 = D0.n0(i36);
                    i37 = d43;
                }
                if (D0.isNull(i37)) {
                    d43 = i37;
                    i38 = d44;
                    str16 = null;
                } else {
                    d43 = i37;
                    str16 = D0.n0(i37);
                    i38 = d44;
                }
                if (D0.isNull(i38)) {
                    d44 = i38;
                    i39 = d45;
                    str17 = null;
                } else {
                    d44 = i38;
                    str17 = D0.n0(i38);
                    i39 = d45;
                }
                if (D0.isNull(i39)) {
                    d45 = i39;
                    i40 = d46;
                    str18 = null;
                } else {
                    d45 = i39;
                    str18 = D0.n0(i39);
                    i40 = d46;
                }
                if (!D0.isNull(i40)) {
                    str19 = D0.n0(i40);
                }
                d46 = i40;
                arrayList.add(new UGCVideoDetailPlayBean(str, str2, j11, str3, str4, str5, i41, str6, num, num2, num3, num4, j12, str7, l11, l12, str8, valueOf, z10, str9, str10, str11, str12, j13, l13, valueOf2, z11, z12, z13, str13, str14, str15, str16, str17, str18, str19));
                d41 = i35;
                d11 = i14;
                d12 = i13;
                d13 = i15;
                d30 = i30;
                int i48 = i33;
                d14 = i21;
                d26 = i20;
                d28 = i25;
                d31 = i45;
                d38 = i47;
                d39 = i48;
                int i49 = i44;
                d37 = i46;
                d15 = i42;
                d29 = i49;
            }
            return arrayList;
        } finally {
            D0.close();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r77v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r37v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean U(java.lang.String r78, z3.b r79) {
        /*
            r0 = r78
            java.lang.String r1 = "SELECT * FROM UGC_VIDEO_DETAIL_PLAY WHERE ugcVideoId = ? AND collectionId NOT LIKE 'SINGLE_%' ORDER BY timeStamp DESC LIMIT 1"
            r2 = r79
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r0 = move-exception
            goto L_0x038e
        L_0x0014:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0017:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "ugcVideoId"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "progress"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "totalDuration"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r78 = r2
            java.lang.String r2 = "subjectDurationSeconds"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r16 = r2
            java.lang.String r2 = "averageHueLight"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r17 = r2
            java.lang.String r2 = "subjectType"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r18 = r2
            java.lang.String r2 = "hasDelete"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r19 = r2
            java.lang.String r2 = "playMode"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r20 = r2
            java.lang.String r2 = "downloadUrl"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r21 = r2
            java.lang.String r2 = "downloadResid"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r22 = r2
            java.lang.String r2 = "downloadFilePath"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r23 = r2
            java.lang.String r2 = "downloadSize"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r24 = r2
            java.lang.String r2 = "lastAdStartTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r25 = r2
            java.lang.String r2 = "lastAdEndTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r26 = r2
            java.lang.String r2 = "rewardPlayed"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r27 = r2
            java.lang.String r2 = "rewardUnlock"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r28 = r2
            java.lang.String r2 = "rewardFree"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r29 = r2
            java.lang.String r2 = "ops"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r30 = r2
            java.lang.String r2 = "uid"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r31 = r2
            java.lang.String r2 = "userName"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r32 = r2
            java.lang.String r2 = "userAvatar"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r33 = r2
            java.lang.String r2 = "description"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r34 = r2
            java.lang.String r2 = "videoStyle"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r35 = r2
            java.lang.String r2 = "kidId"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            boolean r36 = r1.A0()     // Catch:{ all -> 0x0011 }
            r37 = 0
            if (r36 == 0) goto L_0x038a
            boolean r36 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r36 == 0) goto L_0x012a
            r39 = r37
            goto L_0x0130
        L_0x012a:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r39 = r0
        L_0x0130:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0139
            r40 = r37
            goto L_0x013f
        L_0x0139:
            java.lang.String r0 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r40 = r0
        L_0x013f:
            long r41 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            boolean r0 = r1.isNull(r5)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x014c
            r43 = r37
            goto L_0x0152
        L_0x014c:
            java.lang.String r0 = r1.n0(r5)     // Catch:{ all -> 0x0011 }
            r43 = r0
        L_0x0152:
            boolean r0 = r1.isNull(r6)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x015b
            r44 = r37
            goto L_0x0161
        L_0x015b:
            java.lang.String r0 = r1.n0(r6)     // Catch:{ all -> 0x0011 }
            r44 = r0
        L_0x0161:
            boolean r0 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x016a
            r45 = r37
            goto L_0x0170
        L_0x016a:
            java.lang.String r0 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r45 = r0
        L_0x0170:
            long r3 = r1.getLong(r8)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            boolean r3 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x017e
            r47 = r37
            goto L_0x0184
        L_0x017e:
            java.lang.String r3 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r47 = r3
        L_0x0184:
            boolean r3 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x018d
            r48 = r37
            goto L_0x0198
        L_0x018d:
            long r3 = r1.getLong(r10)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r48 = r3
        L_0x0198:
            boolean r3 = r1.isNull(r11)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01a1
            r49 = r37
            goto L_0x01ac
        L_0x01a1:
            long r3 = r1.getLong(r11)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r49 = r3
        L_0x01ac:
            boolean r3 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01b5
            r50 = r37
            goto L_0x01c0
        L_0x01b5:
            long r3 = r1.getLong(r12)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r50 = r3
        L_0x01c0:
            boolean r3 = r1.isNull(r13)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01c9
            r51 = r37
            goto L_0x01d4
        L_0x01c9:
            long r3 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r51 = r3
        L_0x01d4:
            long r52 = r1.getLong(r14)     // Catch:{ all -> 0x0011 }
            boolean r3 = r1.isNull(r15)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01e3
            r3 = r78
            r54 = r37
            goto L_0x01eb
        L_0x01e3:
            java.lang.String r3 = r1.n0(r15)     // Catch:{ all -> 0x0011 }
            r54 = r3
            r3 = r78
        L_0x01eb:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x01f6
            r3 = r16
            r55 = r37
            goto L_0x0202
        L_0x01f6:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r55 = r3
            r3 = r16
        L_0x0202:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x020d
            r3 = r17
            r56 = r37
            goto L_0x0219
        L_0x020d:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r56 = r3
            r3 = r17
        L_0x0219:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0224
            r3 = r18
            r57 = r37
            goto L_0x022c
        L_0x0224:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r57 = r3
            r3 = r18
        L_0x022c:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0237
            r3 = r19
            r58 = r37
            goto L_0x0244
        L_0x0237:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r58 = r3
            r3 = r19
        L_0x0244:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            r4 = 0
            if (r3 == 0) goto L_0x0251
            r3 = r20
            r59 = 1
            goto L_0x0255
        L_0x0251:
            r59 = r4
            r3 = r20
        L_0x0255:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0260
            r3 = r21
            r60 = r37
            goto L_0x0268
        L_0x0260:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r60 = r3
            r3 = r21
        L_0x0268:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0273
            r3 = r22
            r61 = r37
            goto L_0x027b
        L_0x0273:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r61 = r3
            r3 = r22
        L_0x027b:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0286
            r3 = r23
            r62 = r37
            goto L_0x028e
        L_0x0286:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r62 = r3
            r3 = r23
        L_0x028e:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0299
            r3 = r24
            r63 = r37
            goto L_0x02a1
        L_0x0299:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r63 = r3
            r3 = r24
        L_0x02a1:
            long r64 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            r3 = r25
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x02b2
            r3 = r26
            r66 = r37
            goto L_0x02be
        L_0x02b2:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0011 }
            r66 = r3
            r3 = r26
        L_0x02be:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x02c9
            r3 = r27
            r67 = r37
            goto L_0x02d5
        L_0x02c9:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0011 }
            r67 = r3
            r3 = r27
        L_0x02d5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x02e1
            r3 = r28
            r68 = 1
            goto L_0x02e5
        L_0x02e1:
            r68 = r4
            r3 = r28
        L_0x02e5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x02f1
            r3 = r29
            r69 = 1
            goto L_0x02f5
        L_0x02f1:
            r69 = r4
            r3 = r29
        L_0x02f5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x0301
            r3 = r30
            r70 = 1
            goto L_0x0305
        L_0x0301:
            r70 = r4
            r3 = r30
        L_0x0305:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0310
            r3 = r31
            r71 = r37
            goto L_0x0318
        L_0x0310:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r71 = r3
            r3 = r31
        L_0x0318:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0323
            r3 = r32
            r72 = r37
            goto L_0x032b
        L_0x0323:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r72 = r3
            r3 = r32
        L_0x032b:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0336
            r3 = r33
            r73 = r37
            goto L_0x033e
        L_0x0336:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r73 = r3
            r3 = r33
        L_0x033e:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0349
            r3 = r34
            r74 = r37
            goto L_0x0351
        L_0x0349:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r74 = r3
            r3 = r34
        L_0x0351:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x035c
            r3 = r35
            r75 = r37
            goto L_0x0364
        L_0x035c:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r75 = r3
            r3 = r35
        L_0x0364:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x036d
            r76 = r37
            goto L_0x0373
        L_0x036d:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r76 = r3
        L_0x0373:
            boolean r3 = r1.isNull(r2)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x037c
        L_0x0379:
            r77 = r37
            goto L_0x0381
        L_0x037c:
            java.lang.String r37 = r1.n0(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0379
        L_0x0381:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r37 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0011 }
            r38 = r37
            r46 = r0
            r38.<init>(r39, r40, r41, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77)     // Catch:{ all -> 0x0011 }
        L_0x038a:
            r1.close()
            return r37
        L_0x038e:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.U(java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r77v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r37v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean V(java.lang.String r78, z3.b r79) {
        /*
            r0 = r78
            java.lang.String r1 = "SELECT * FROM UGC_VIDEO_DETAIL_PLAY WHERE collectionId = ? ORDER BY timeStamp DESC LIMIT 1"
            r2 = r79
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r0 = move-exception
            goto L_0x038e
        L_0x0014:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0017:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "ugcVideoId"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "progress"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "totalDuration"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r78 = r2
            java.lang.String r2 = "subjectDurationSeconds"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r16 = r2
            java.lang.String r2 = "averageHueLight"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r17 = r2
            java.lang.String r2 = "subjectType"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r18 = r2
            java.lang.String r2 = "hasDelete"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r19 = r2
            java.lang.String r2 = "playMode"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r20 = r2
            java.lang.String r2 = "downloadUrl"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r21 = r2
            java.lang.String r2 = "downloadResid"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r22 = r2
            java.lang.String r2 = "downloadFilePath"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r23 = r2
            java.lang.String r2 = "downloadSize"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r24 = r2
            java.lang.String r2 = "lastAdStartTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r25 = r2
            java.lang.String r2 = "lastAdEndTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r26 = r2
            java.lang.String r2 = "rewardPlayed"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r27 = r2
            java.lang.String r2 = "rewardUnlock"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r28 = r2
            java.lang.String r2 = "rewardFree"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r29 = r2
            java.lang.String r2 = "ops"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r30 = r2
            java.lang.String r2 = "uid"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r31 = r2
            java.lang.String r2 = "userName"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r32 = r2
            java.lang.String r2 = "userAvatar"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r33 = r2
            java.lang.String r2 = "description"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r34 = r2
            java.lang.String r2 = "videoStyle"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r35 = r2
            java.lang.String r2 = "kidId"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            boolean r36 = r1.A0()     // Catch:{ all -> 0x0011 }
            r37 = 0
            if (r36 == 0) goto L_0x038a
            boolean r36 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r36 == 0) goto L_0x012a
            r39 = r37
            goto L_0x0130
        L_0x012a:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r39 = r0
        L_0x0130:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0139
            r40 = r37
            goto L_0x013f
        L_0x0139:
            java.lang.String r0 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r40 = r0
        L_0x013f:
            long r41 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            boolean r0 = r1.isNull(r5)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x014c
            r43 = r37
            goto L_0x0152
        L_0x014c:
            java.lang.String r0 = r1.n0(r5)     // Catch:{ all -> 0x0011 }
            r43 = r0
        L_0x0152:
            boolean r0 = r1.isNull(r6)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x015b
            r44 = r37
            goto L_0x0161
        L_0x015b:
            java.lang.String r0 = r1.n0(r6)     // Catch:{ all -> 0x0011 }
            r44 = r0
        L_0x0161:
            boolean r0 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x016a
            r45 = r37
            goto L_0x0170
        L_0x016a:
            java.lang.String r0 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r45 = r0
        L_0x0170:
            long r3 = r1.getLong(r8)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            boolean r3 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x017e
            r47 = r37
            goto L_0x0184
        L_0x017e:
            java.lang.String r3 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r47 = r3
        L_0x0184:
            boolean r3 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x018d
            r48 = r37
            goto L_0x0198
        L_0x018d:
            long r3 = r1.getLong(r10)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r48 = r3
        L_0x0198:
            boolean r3 = r1.isNull(r11)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01a1
            r49 = r37
            goto L_0x01ac
        L_0x01a1:
            long r3 = r1.getLong(r11)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r49 = r3
        L_0x01ac:
            boolean r3 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01b5
            r50 = r37
            goto L_0x01c0
        L_0x01b5:
            long r3 = r1.getLong(r12)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r50 = r3
        L_0x01c0:
            boolean r3 = r1.isNull(r13)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01c9
            r51 = r37
            goto L_0x01d4
        L_0x01c9:
            long r3 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r51 = r3
        L_0x01d4:
            long r52 = r1.getLong(r14)     // Catch:{ all -> 0x0011 }
            boolean r3 = r1.isNull(r15)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01e3
            r3 = r78
            r54 = r37
            goto L_0x01eb
        L_0x01e3:
            java.lang.String r3 = r1.n0(r15)     // Catch:{ all -> 0x0011 }
            r54 = r3
            r3 = r78
        L_0x01eb:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x01f6
            r3 = r16
            r55 = r37
            goto L_0x0202
        L_0x01f6:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r55 = r3
            r3 = r16
        L_0x0202:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x020d
            r3 = r17
            r56 = r37
            goto L_0x0219
        L_0x020d:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r56 = r3
            r3 = r17
        L_0x0219:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0224
            r3 = r18
            r57 = r37
            goto L_0x022c
        L_0x0224:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r57 = r3
            r3 = r18
        L_0x022c:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0237
            r3 = r19
            r58 = r37
            goto L_0x0244
        L_0x0237:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r58 = r3
            r3 = r19
        L_0x0244:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            r4 = 0
            if (r3 == 0) goto L_0x0251
            r3 = r20
            r59 = 1
            goto L_0x0255
        L_0x0251:
            r59 = r4
            r3 = r20
        L_0x0255:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0260
            r3 = r21
            r60 = r37
            goto L_0x0268
        L_0x0260:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r60 = r3
            r3 = r21
        L_0x0268:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0273
            r3 = r22
            r61 = r37
            goto L_0x027b
        L_0x0273:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r61 = r3
            r3 = r22
        L_0x027b:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0286
            r3 = r23
            r62 = r37
            goto L_0x028e
        L_0x0286:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r62 = r3
            r3 = r23
        L_0x028e:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0299
            r3 = r24
            r63 = r37
            goto L_0x02a1
        L_0x0299:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r63 = r3
            r3 = r24
        L_0x02a1:
            long r64 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            r3 = r25
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x02b2
            r3 = r26
            r66 = r37
            goto L_0x02be
        L_0x02b2:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0011 }
            r66 = r3
            r3 = r26
        L_0x02be:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x02c9
            r3 = r27
            r67 = r37
            goto L_0x02d5
        L_0x02c9:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0011 }
            r67 = r3
            r3 = r27
        L_0x02d5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x02e1
            r3 = r28
            r68 = 1
            goto L_0x02e5
        L_0x02e1:
            r68 = r4
            r3 = r28
        L_0x02e5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x02f1
            r3 = r29
            r69 = 1
            goto L_0x02f5
        L_0x02f1:
            r69 = r4
            r3 = r29
        L_0x02f5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x0301
            r3 = r30
            r70 = 1
            goto L_0x0305
        L_0x0301:
            r70 = r4
            r3 = r30
        L_0x0305:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0310
            r3 = r31
            r71 = r37
            goto L_0x0318
        L_0x0310:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r71 = r3
            r3 = r31
        L_0x0318:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0323
            r3 = r32
            r72 = r37
            goto L_0x032b
        L_0x0323:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r72 = r3
            r3 = r32
        L_0x032b:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0336
            r3 = r33
            r73 = r37
            goto L_0x033e
        L_0x0336:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r73 = r3
            r3 = r33
        L_0x033e:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0349
            r3 = r34
            r74 = r37
            goto L_0x0351
        L_0x0349:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r74 = r3
            r3 = r34
        L_0x0351:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x035c
            r3 = r35
            r75 = r37
            goto L_0x0364
        L_0x035c:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r75 = r3
            r3 = r35
        L_0x0364:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x036d
            r76 = r37
            goto L_0x0373
        L_0x036d:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r76 = r3
        L_0x0373:
            boolean r3 = r1.isNull(r2)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x037c
        L_0x0379:
            r77 = r37
            goto L_0x0381
        L_0x037c:
            java.lang.String r37 = r1.n0(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0379
        L_0x0381:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r37 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0011 }
            r38 = r37
            r46 = r0
            r38.<init>(r39, r40, r41, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77)     // Catch:{ all -> 0x0011 }
        L_0x038a:
            r1.close()
            return r37
        L_0x038e:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.V(java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r76v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r36v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean W(java.lang.String r77, java.lang.String r78, z3.b r79) {
        /*
            r0 = r77
            r1 = r78
            java.lang.String r2 = "SELECT * FROM UGC_VIDEO_DETAIL_PLAY WHERE ugcVideoId = ? AND collectionId = ? ORDER BY timeStamp DESC LIMIT 1"
            r3 = r79
            z3.e r2 = r3.D0(r2)
            r3 = 1
            if (r0 != 0) goto L_0x0016
            r2.g(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x0019
        L_0x0013:
            r0 = move-exception
            goto L_0x039a
        L_0x0016:
            r2.j(r3, r0)     // Catch:{ all -> 0x0013 }
        L_0x0019:
            r0 = 2
            if (r1 != 0) goto L_0x0020
            r2.g(r0)     // Catch:{ all -> 0x0013 }
            goto L_0x0023
        L_0x0020:
            r2.j(r0, r1)     // Catch:{ all -> 0x0013 }
        L_0x0023:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r2, r0)     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = "ugcVideoId"
            int r1 = androidx.room.util.k.d(r2, r1)     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = "progress"
            int r4 = androidx.room.util.k.d(r2, r4)     // Catch:{ all -> 0x0013 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r2, r5)     // Catch:{ all -> 0x0013 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r2, r6)     // Catch:{ all -> 0x0013 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r2, r7)     // Catch:{ all -> 0x0013 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r2, r8)     // Catch:{ all -> 0x0013 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r2, r9)     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r2, r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r2, r11)     // Catch:{ all -> 0x0013 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r2, r12)     // Catch:{ all -> 0x0013 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r2, r13)     // Catch:{ all -> 0x0013 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r2, r14)     // Catch:{ all -> 0x0013 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r2, r15)     // Catch:{ all -> 0x0013 }
            java.lang.String r3 = "totalDuration"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r77 = r3
            java.lang.String r3 = "subjectDurationSeconds"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r78 = r3
            java.lang.String r3 = "averageHueLight"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r16 = r3
            java.lang.String r3 = "subjectType"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r17 = r3
            java.lang.String r3 = "hasDelete"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r18 = r3
            java.lang.String r3 = "playMode"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r19 = r3
            java.lang.String r3 = "downloadUrl"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r20 = r3
            java.lang.String r3 = "downloadResid"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r21 = r3
            java.lang.String r3 = "downloadFilePath"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r22 = r3
            java.lang.String r3 = "downloadSize"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r23 = r3
            java.lang.String r3 = "lastAdStartTimeStamp"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r24 = r3
            java.lang.String r3 = "lastAdEndTimeStamp"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r25 = r3
            java.lang.String r3 = "rewardPlayed"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r26 = r3
            java.lang.String r3 = "rewardUnlock"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r27 = r3
            java.lang.String r3 = "rewardFree"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r28 = r3
            java.lang.String r3 = "ops"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r29 = r3
            java.lang.String r3 = "uid"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r30 = r3
            java.lang.String r3 = "userName"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r31 = r3
            java.lang.String r3 = "userAvatar"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r32 = r3
            java.lang.String r3 = "description"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r33 = r3
            java.lang.String r3 = "videoStyle"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r34 = r3
            java.lang.String r3 = "kidId"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            boolean r35 = r2.A0()     // Catch:{ all -> 0x0013 }
            r36 = 0
            if (r35 == 0) goto L_0x0396
            boolean r35 = r2.isNull(r0)     // Catch:{ all -> 0x0013 }
            if (r35 == 0) goto L_0x0136
            r38 = r36
            goto L_0x013c
        L_0x0136:
            java.lang.String r0 = r2.n0(r0)     // Catch:{ all -> 0x0013 }
            r38 = r0
        L_0x013c:
            boolean r0 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0145
            r39 = r36
            goto L_0x014b
        L_0x0145:
            java.lang.String r0 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r39 = r0
        L_0x014b:
            long r40 = r2.getLong(r4)     // Catch:{ all -> 0x0013 }
            boolean r0 = r2.isNull(r5)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0158
            r42 = r36
            goto L_0x015e
        L_0x0158:
            java.lang.String r0 = r2.n0(r5)     // Catch:{ all -> 0x0013 }
            r42 = r0
        L_0x015e:
            boolean r0 = r2.isNull(r6)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0167
            r43 = r36
            goto L_0x016d
        L_0x0167:
            java.lang.String r0 = r2.n0(r6)     // Catch:{ all -> 0x0013 }
            r43 = r0
        L_0x016d:
            boolean r0 = r2.isNull(r7)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0176
            r44 = r36
            goto L_0x017c
        L_0x0176:
            java.lang.String r0 = r2.n0(r7)     // Catch:{ all -> 0x0013 }
            r44 = r0
        L_0x017c:
            long r0 = r2.getLong(r8)     // Catch:{ all -> 0x0013 }
            int r0 = (int) r0     // Catch:{ all -> 0x0013 }
            boolean r1 = r2.isNull(r9)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x018a
            r46 = r36
            goto L_0x0190
        L_0x018a:
            java.lang.String r1 = r2.n0(r9)     // Catch:{ all -> 0x0013 }
            r46 = r1
        L_0x0190:
            boolean r1 = r2.isNull(r10)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0199
            r47 = r36
            goto L_0x01a4
        L_0x0199:
            long r4 = r2.getLong(r10)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r47 = r1
        L_0x01a4:
            boolean r1 = r2.isNull(r11)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01ad
            r48 = r36
            goto L_0x01b8
        L_0x01ad:
            long r4 = r2.getLong(r11)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r48 = r1
        L_0x01b8:
            boolean r1 = r2.isNull(r12)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01c1
            r49 = r36
            goto L_0x01cc
        L_0x01c1:
            long r4 = r2.getLong(r12)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r49 = r1
        L_0x01cc:
            boolean r1 = r2.isNull(r13)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01d5
            r50 = r36
            goto L_0x01e0
        L_0x01d5:
            long r4 = r2.getLong(r13)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r50 = r1
        L_0x01e0:
            long r51 = r2.getLong(r14)     // Catch:{ all -> 0x0013 }
            boolean r1 = r2.isNull(r15)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01ef
            r1 = r77
            r53 = r36
            goto L_0x01f7
        L_0x01ef:
            java.lang.String r1 = r2.n0(r15)     // Catch:{ all -> 0x0013 }
            r53 = r1
            r1 = r77
        L_0x01f7:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0202
            r1 = r78
            r54 = r36
            goto L_0x020e
        L_0x0202:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0013 }
            r54 = r1
            r1 = r78
        L_0x020e:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0219
            r1 = r16
            r55 = r36
            goto L_0x0225
        L_0x0219:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0013 }
            r55 = r1
            r1 = r16
        L_0x0225:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0230
            r1 = r17
            r56 = r36
            goto L_0x0238
        L_0x0230:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r56 = r1
            r1 = r17
        L_0x0238:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0243
            r1 = r18
            r57 = r36
            goto L_0x0250
        L_0x0243:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r57 = r1
            r1 = r18
        L_0x0250:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            r4 = 0
            if (r1 == 0) goto L_0x025d
            r1 = r19
            r58 = 1
            goto L_0x0261
        L_0x025d:
            r58 = r4
            r1 = r19
        L_0x0261:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x026c
            r1 = r20
            r59 = r36
            goto L_0x0274
        L_0x026c:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r59 = r1
            r1 = r20
        L_0x0274:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x027f
            r1 = r21
            r60 = r36
            goto L_0x0287
        L_0x027f:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r60 = r1
            r1 = r21
        L_0x0287:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x0292
            r1 = r22
            r61 = r36
            goto L_0x029a
        L_0x0292:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r61 = r1
            r1 = r22
        L_0x029a:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02a5
            r1 = r23
            r62 = r36
            goto L_0x02ad
        L_0x02a5:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r62 = r1
            r1 = r23
        L_0x02ad:
            long r63 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            r1 = r24
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02be
            r1 = r25
            r65 = r36
            goto L_0x02ca
        L_0x02be:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0013 }
            r65 = r1
            r1 = r25
        L_0x02ca:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02d5
            r1 = r26
            r66 = r36
            goto L_0x02e1
        L_0x02d5:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0013 }
            r66 = r1
            r1 = r26
        L_0x02e1:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x02ed
            r1 = r27
            r67 = 1
            goto L_0x02f1
        L_0x02ed:
            r67 = r4
            r1 = r27
        L_0x02f1:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x02fd
            r1 = r28
            r68 = 1
            goto L_0x0301
        L_0x02fd:
            r68 = r4
            r1 = r28
        L_0x0301:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x030d
            r1 = r29
            r69 = 1
            goto L_0x0311
        L_0x030d:
            r69 = r4
            r1 = r29
        L_0x0311:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x031c
            r1 = r30
            r70 = r36
            goto L_0x0324
        L_0x031c:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r70 = r1
            r1 = r30
        L_0x0324:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x032f
            r1 = r31
            r71 = r36
            goto L_0x0337
        L_0x032f:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r71 = r1
            r1 = r31
        L_0x0337:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0342
            r1 = r32
            r72 = r36
            goto L_0x034a
        L_0x0342:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r72 = r1
            r1 = r32
        L_0x034a:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0355
            r1 = r33
            r73 = r36
            goto L_0x035d
        L_0x0355:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r73 = r1
            r1 = r33
        L_0x035d:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0368
            r1 = r34
            r74 = r36
            goto L_0x0370
        L_0x0368:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r74 = r1
            r1 = r34
        L_0x0370:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0379
            r75 = r36
            goto L_0x037f
        L_0x0379:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r75 = r1
        L_0x037f:
            boolean r1 = r2.isNull(r3)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0388
        L_0x0385:
            r76 = r36
            goto L_0x038d
        L_0x0388:
            java.lang.String r36 = r2.n0(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x0385
        L_0x038d:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r36 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0013 }
            r37 = r36
            r45 = r0
            r37.<init>(r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76)     // Catch:{ all -> 0x0013 }
        L_0x0396:
            r2.close()
            return r36
        L_0x039a:
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.W(java.lang.String, java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r76v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r36v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean X(java.lang.String r77, java.lang.String r78, z3.b r79) {
        /*
            r0 = r77
            r1 = r78
            java.lang.String r2 = "SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND kidId = ? ORDER BY timeStamp DESC LIMIT 1"
            r3 = r79
            z3.e r2 = r3.D0(r2)
            r3 = 1
            if (r0 != 0) goto L_0x0016
            r2.g(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x0019
        L_0x0013:
            r0 = move-exception
            goto L_0x039a
        L_0x0016:
            r2.j(r3, r0)     // Catch:{ all -> 0x0013 }
        L_0x0019:
            r0 = 2
            if (r1 != 0) goto L_0x0020
            r2.g(r0)     // Catch:{ all -> 0x0013 }
            goto L_0x0023
        L_0x0020:
            r2.j(r0, r1)     // Catch:{ all -> 0x0013 }
        L_0x0023:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r2, r0)     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = "ugcVideoId"
            int r1 = androidx.room.util.k.d(r2, r1)     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = "progress"
            int r4 = androidx.room.util.k.d(r2, r4)     // Catch:{ all -> 0x0013 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r2, r5)     // Catch:{ all -> 0x0013 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r2, r6)     // Catch:{ all -> 0x0013 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r2, r7)     // Catch:{ all -> 0x0013 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r2, r8)     // Catch:{ all -> 0x0013 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r2, r9)     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r2, r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r2, r11)     // Catch:{ all -> 0x0013 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r2, r12)     // Catch:{ all -> 0x0013 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r2, r13)     // Catch:{ all -> 0x0013 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r2, r14)     // Catch:{ all -> 0x0013 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r2, r15)     // Catch:{ all -> 0x0013 }
            java.lang.String r3 = "totalDuration"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r77 = r3
            java.lang.String r3 = "subjectDurationSeconds"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r78 = r3
            java.lang.String r3 = "averageHueLight"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r16 = r3
            java.lang.String r3 = "subjectType"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r17 = r3
            java.lang.String r3 = "hasDelete"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r18 = r3
            java.lang.String r3 = "playMode"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r19 = r3
            java.lang.String r3 = "downloadUrl"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r20 = r3
            java.lang.String r3 = "downloadResid"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r21 = r3
            java.lang.String r3 = "downloadFilePath"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r22 = r3
            java.lang.String r3 = "downloadSize"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r23 = r3
            java.lang.String r3 = "lastAdStartTimeStamp"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r24 = r3
            java.lang.String r3 = "lastAdEndTimeStamp"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r25 = r3
            java.lang.String r3 = "rewardPlayed"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r26 = r3
            java.lang.String r3 = "rewardUnlock"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r27 = r3
            java.lang.String r3 = "rewardFree"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r28 = r3
            java.lang.String r3 = "ops"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r29 = r3
            java.lang.String r3 = "uid"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r30 = r3
            java.lang.String r3 = "userName"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r31 = r3
            java.lang.String r3 = "userAvatar"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r32 = r3
            java.lang.String r3 = "description"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r33 = r3
            java.lang.String r3 = "videoStyle"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r34 = r3
            java.lang.String r3 = "kidId"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            boolean r35 = r2.A0()     // Catch:{ all -> 0x0013 }
            r36 = 0
            if (r35 == 0) goto L_0x0396
            boolean r35 = r2.isNull(r0)     // Catch:{ all -> 0x0013 }
            if (r35 == 0) goto L_0x0136
            r38 = r36
            goto L_0x013c
        L_0x0136:
            java.lang.String r0 = r2.n0(r0)     // Catch:{ all -> 0x0013 }
            r38 = r0
        L_0x013c:
            boolean r0 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0145
            r39 = r36
            goto L_0x014b
        L_0x0145:
            java.lang.String r0 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r39 = r0
        L_0x014b:
            long r40 = r2.getLong(r4)     // Catch:{ all -> 0x0013 }
            boolean r0 = r2.isNull(r5)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0158
            r42 = r36
            goto L_0x015e
        L_0x0158:
            java.lang.String r0 = r2.n0(r5)     // Catch:{ all -> 0x0013 }
            r42 = r0
        L_0x015e:
            boolean r0 = r2.isNull(r6)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0167
            r43 = r36
            goto L_0x016d
        L_0x0167:
            java.lang.String r0 = r2.n0(r6)     // Catch:{ all -> 0x0013 }
            r43 = r0
        L_0x016d:
            boolean r0 = r2.isNull(r7)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0176
            r44 = r36
            goto L_0x017c
        L_0x0176:
            java.lang.String r0 = r2.n0(r7)     // Catch:{ all -> 0x0013 }
            r44 = r0
        L_0x017c:
            long r0 = r2.getLong(r8)     // Catch:{ all -> 0x0013 }
            int r0 = (int) r0     // Catch:{ all -> 0x0013 }
            boolean r1 = r2.isNull(r9)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x018a
            r46 = r36
            goto L_0x0190
        L_0x018a:
            java.lang.String r1 = r2.n0(r9)     // Catch:{ all -> 0x0013 }
            r46 = r1
        L_0x0190:
            boolean r1 = r2.isNull(r10)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0199
            r47 = r36
            goto L_0x01a4
        L_0x0199:
            long r4 = r2.getLong(r10)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r47 = r1
        L_0x01a4:
            boolean r1 = r2.isNull(r11)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01ad
            r48 = r36
            goto L_0x01b8
        L_0x01ad:
            long r4 = r2.getLong(r11)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r48 = r1
        L_0x01b8:
            boolean r1 = r2.isNull(r12)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01c1
            r49 = r36
            goto L_0x01cc
        L_0x01c1:
            long r4 = r2.getLong(r12)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r49 = r1
        L_0x01cc:
            boolean r1 = r2.isNull(r13)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01d5
            r50 = r36
            goto L_0x01e0
        L_0x01d5:
            long r4 = r2.getLong(r13)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r50 = r1
        L_0x01e0:
            long r51 = r2.getLong(r14)     // Catch:{ all -> 0x0013 }
            boolean r1 = r2.isNull(r15)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01ef
            r1 = r77
            r53 = r36
            goto L_0x01f7
        L_0x01ef:
            java.lang.String r1 = r2.n0(r15)     // Catch:{ all -> 0x0013 }
            r53 = r1
            r1 = r77
        L_0x01f7:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0202
            r1 = r78
            r54 = r36
            goto L_0x020e
        L_0x0202:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0013 }
            r54 = r1
            r1 = r78
        L_0x020e:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0219
            r1 = r16
            r55 = r36
            goto L_0x0225
        L_0x0219:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0013 }
            r55 = r1
            r1 = r16
        L_0x0225:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0230
            r1 = r17
            r56 = r36
            goto L_0x0238
        L_0x0230:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r56 = r1
            r1 = r17
        L_0x0238:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0243
            r1 = r18
            r57 = r36
            goto L_0x0250
        L_0x0243:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r57 = r1
            r1 = r18
        L_0x0250:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            r4 = 0
            if (r1 == 0) goto L_0x025d
            r1 = r19
            r58 = 1
            goto L_0x0261
        L_0x025d:
            r58 = r4
            r1 = r19
        L_0x0261:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x026c
            r1 = r20
            r59 = r36
            goto L_0x0274
        L_0x026c:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r59 = r1
            r1 = r20
        L_0x0274:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x027f
            r1 = r21
            r60 = r36
            goto L_0x0287
        L_0x027f:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r60 = r1
            r1 = r21
        L_0x0287:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x0292
            r1 = r22
            r61 = r36
            goto L_0x029a
        L_0x0292:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r61 = r1
            r1 = r22
        L_0x029a:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02a5
            r1 = r23
            r62 = r36
            goto L_0x02ad
        L_0x02a5:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r62 = r1
            r1 = r23
        L_0x02ad:
            long r63 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            r1 = r24
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02be
            r1 = r25
            r65 = r36
            goto L_0x02ca
        L_0x02be:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0013 }
            r65 = r1
            r1 = r25
        L_0x02ca:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02d5
            r1 = r26
            r66 = r36
            goto L_0x02e1
        L_0x02d5:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0013 }
            r66 = r1
            r1 = r26
        L_0x02e1:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x02ed
            r1 = r27
            r67 = 1
            goto L_0x02f1
        L_0x02ed:
            r67 = r4
            r1 = r27
        L_0x02f1:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x02fd
            r1 = r28
            r68 = 1
            goto L_0x0301
        L_0x02fd:
            r68 = r4
            r1 = r28
        L_0x0301:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x030d
            r1 = r29
            r69 = 1
            goto L_0x0311
        L_0x030d:
            r69 = r4
            r1 = r29
        L_0x0311:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x031c
            r1 = r30
            r70 = r36
            goto L_0x0324
        L_0x031c:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r70 = r1
            r1 = r30
        L_0x0324:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x032f
            r1 = r31
            r71 = r36
            goto L_0x0337
        L_0x032f:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r71 = r1
            r1 = r31
        L_0x0337:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0342
            r1 = r32
            r72 = r36
            goto L_0x034a
        L_0x0342:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r72 = r1
            r1 = r32
        L_0x034a:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0355
            r1 = r33
            r73 = r36
            goto L_0x035d
        L_0x0355:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r73 = r1
            r1 = r33
        L_0x035d:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0368
            r1 = r34
            r74 = r36
            goto L_0x0370
        L_0x0368:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r74 = r1
            r1 = r34
        L_0x0370:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0379
            r75 = r36
            goto L_0x037f
        L_0x0379:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r75 = r1
        L_0x037f:
            boolean r1 = r2.isNull(r3)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0388
        L_0x0385:
            r76 = r36
            goto L_0x038d
        L_0x0388:
            java.lang.String r36 = r2.n0(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x0385
        L_0x038d:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r36 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0013 }
            r37 = r36
            r45 = r0
            r37.<init>(r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76)     // Catch:{ all -> 0x0013 }
        L_0x0396:
            r2.close()
            return r36
        L_0x039a:
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.X(java.lang.String, java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r77v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r37v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean Y(java.lang.String r78, z3.b r79) {
        /*
            r0 = r78
            java.lang.String r1 = "SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND (kidId IS NULL OR kidId = '') ORDER BY timeStamp DESC LIMIT 1"
            r2 = r79
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r0 = move-exception
            goto L_0x038e
        L_0x0014:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0017:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "ugcVideoId"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "progress"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "totalDuration"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r78 = r2
            java.lang.String r2 = "subjectDurationSeconds"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r16 = r2
            java.lang.String r2 = "averageHueLight"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r17 = r2
            java.lang.String r2 = "subjectType"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r18 = r2
            java.lang.String r2 = "hasDelete"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r19 = r2
            java.lang.String r2 = "playMode"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r20 = r2
            java.lang.String r2 = "downloadUrl"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r21 = r2
            java.lang.String r2 = "downloadResid"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r22 = r2
            java.lang.String r2 = "downloadFilePath"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r23 = r2
            java.lang.String r2 = "downloadSize"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r24 = r2
            java.lang.String r2 = "lastAdStartTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r25 = r2
            java.lang.String r2 = "lastAdEndTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r26 = r2
            java.lang.String r2 = "rewardPlayed"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r27 = r2
            java.lang.String r2 = "rewardUnlock"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r28 = r2
            java.lang.String r2 = "rewardFree"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r29 = r2
            java.lang.String r2 = "ops"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r30 = r2
            java.lang.String r2 = "uid"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r31 = r2
            java.lang.String r2 = "userName"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r32 = r2
            java.lang.String r2 = "userAvatar"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r33 = r2
            java.lang.String r2 = "description"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r34 = r2
            java.lang.String r2 = "videoStyle"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r35 = r2
            java.lang.String r2 = "kidId"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            boolean r36 = r1.A0()     // Catch:{ all -> 0x0011 }
            r37 = 0
            if (r36 == 0) goto L_0x038a
            boolean r36 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r36 == 0) goto L_0x012a
            r39 = r37
            goto L_0x0130
        L_0x012a:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r39 = r0
        L_0x0130:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0139
            r40 = r37
            goto L_0x013f
        L_0x0139:
            java.lang.String r0 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r40 = r0
        L_0x013f:
            long r41 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            boolean r0 = r1.isNull(r5)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x014c
            r43 = r37
            goto L_0x0152
        L_0x014c:
            java.lang.String r0 = r1.n0(r5)     // Catch:{ all -> 0x0011 }
            r43 = r0
        L_0x0152:
            boolean r0 = r1.isNull(r6)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x015b
            r44 = r37
            goto L_0x0161
        L_0x015b:
            java.lang.String r0 = r1.n0(r6)     // Catch:{ all -> 0x0011 }
            r44 = r0
        L_0x0161:
            boolean r0 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x016a
            r45 = r37
            goto L_0x0170
        L_0x016a:
            java.lang.String r0 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r45 = r0
        L_0x0170:
            long r3 = r1.getLong(r8)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            boolean r3 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x017e
            r47 = r37
            goto L_0x0184
        L_0x017e:
            java.lang.String r3 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r47 = r3
        L_0x0184:
            boolean r3 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x018d
            r48 = r37
            goto L_0x0198
        L_0x018d:
            long r3 = r1.getLong(r10)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r48 = r3
        L_0x0198:
            boolean r3 = r1.isNull(r11)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01a1
            r49 = r37
            goto L_0x01ac
        L_0x01a1:
            long r3 = r1.getLong(r11)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r49 = r3
        L_0x01ac:
            boolean r3 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01b5
            r50 = r37
            goto L_0x01c0
        L_0x01b5:
            long r3 = r1.getLong(r12)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r50 = r3
        L_0x01c0:
            boolean r3 = r1.isNull(r13)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01c9
            r51 = r37
            goto L_0x01d4
        L_0x01c9:
            long r3 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r51 = r3
        L_0x01d4:
            long r52 = r1.getLong(r14)     // Catch:{ all -> 0x0011 }
            boolean r3 = r1.isNull(r15)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x01e3
            r3 = r78
            r54 = r37
            goto L_0x01eb
        L_0x01e3:
            java.lang.String r3 = r1.n0(r15)     // Catch:{ all -> 0x0011 }
            r54 = r3
            r3 = r78
        L_0x01eb:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x01f6
            r3 = r16
            r55 = r37
            goto L_0x0202
        L_0x01f6:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r55 = r3
            r3 = r16
        L_0x0202:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x020d
            r3 = r17
            r56 = r37
            goto L_0x0219
        L_0x020d:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r56 = r3
            r3 = r17
        L_0x0219:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0224
            r3 = r18
            r57 = r37
            goto L_0x022c
        L_0x0224:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r57 = r3
            r3 = r18
        L_0x022c:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0237
            r3 = r19
            r58 = r37
            goto L_0x0244
        L_0x0237:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x0011 }
            r58 = r3
            r3 = r19
        L_0x0244:
            long r3 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            r4 = 0
            if (r3 == 0) goto L_0x0251
            r3 = r20
            r59 = 1
            goto L_0x0255
        L_0x0251:
            r59 = r4
            r3 = r20
        L_0x0255:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0260
            r3 = r21
            r60 = r37
            goto L_0x0268
        L_0x0260:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r60 = r3
            r3 = r21
        L_0x0268:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0273
            r3 = r22
            r61 = r37
            goto L_0x027b
        L_0x0273:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r61 = r3
            r3 = r22
        L_0x027b:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0286
            r3 = r23
            r62 = r37
            goto L_0x028e
        L_0x0286:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r62 = r3
            r3 = r23
        L_0x028e:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x0299
            r3 = r24
            r63 = r37
            goto L_0x02a1
        L_0x0299:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r63 = r3
            r3 = r24
        L_0x02a1:
            long r64 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            r3 = r25
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x02b2
            r3 = r26
            r66 = r37
            goto L_0x02be
        L_0x02b2:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0011 }
            r66 = r3
            r3 = r26
        L_0x02be:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x02c9
            r3 = r27
            r67 = r37
            goto L_0x02d5
        L_0x02c9:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0011 }
            r67 = r3
            r3 = r27
        L_0x02d5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x02e1
            r3 = r28
            r68 = 1
            goto L_0x02e5
        L_0x02e1:
            r68 = r4
            r3 = r28
        L_0x02e5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x02f1
            r3 = r29
            r69 = 1
            goto L_0x02f5
        L_0x02f1:
            r69 = r4
            r3 = r29
        L_0x02f5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r5     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x0301
            r3 = r30
            r70 = 1
            goto L_0x0305
        L_0x0301:
            r70 = r4
            r3 = r30
        L_0x0305:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0310
            r3 = r31
            r71 = r37
            goto L_0x0318
        L_0x0310:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r71 = r3
            r3 = r31
        L_0x0318:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0323
            r3 = r32
            r72 = r37
            goto L_0x032b
        L_0x0323:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r72 = r3
            r3 = r32
        L_0x032b:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0336
            r3 = r33
            r73 = r37
            goto L_0x033e
        L_0x0336:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r73 = r3
            r3 = r33
        L_0x033e:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0349
            r3 = r34
            r74 = r37
            goto L_0x0351
        L_0x0349:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r74 = r3
            r3 = r34
        L_0x0351:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x035c
            r3 = r35
            r75 = r37
            goto L_0x0364
        L_0x035c:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r75 = r3
            r3 = r35
        L_0x0364:
            boolean r4 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x036d
            r76 = r37
            goto L_0x0373
        L_0x036d:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r76 = r3
        L_0x0373:
            boolean r3 = r1.isNull(r2)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x037c
        L_0x0379:
            r77 = r37
            goto L_0x0381
        L_0x037c:
            java.lang.String r37 = r1.n0(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0379
        L_0x0381:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r37 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0011 }
            r38 = r37
            r46 = r0
            r38.<init>(r39, r40, r41, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77)     // Catch:{ all -> 0x0011 }
        L_0x038a:
            r1.close()
            return r37
        L_0x038e:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.Y(java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r75v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r35v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean Z(java.lang.String r76, java.lang.String r77, java.lang.String r78, z3.b r79) {
        /*
            r0 = r76
            r1 = r77
            r2 = r78
            java.lang.String r3 = "SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND ugcVideoId = ? AND kidId = ? ORDER BY timeStamp DESC LIMIT 1"
            r4 = r79
            z3.e r3 = r4.D0(r3)
            r4 = 1
            if (r0 != 0) goto L_0x0018
            r3.g(r4)     // Catch:{ all -> 0x0015 }
            goto L_0x001b
        L_0x0015:
            r0 = move-exception
            goto L_0x03a6
        L_0x0018:
            r3.j(r4, r0)     // Catch:{ all -> 0x0015 }
        L_0x001b:
            r0 = 2
            if (r1 != 0) goto L_0x0022
            r3.g(r0)     // Catch:{ all -> 0x0015 }
            goto L_0x0025
        L_0x0022:
            r3.j(r0, r1)     // Catch:{ all -> 0x0015 }
        L_0x0025:
            r0 = 3
            if (r2 != 0) goto L_0x002c
            r3.g(r0)     // Catch:{ all -> 0x0015 }
            goto L_0x002f
        L_0x002c:
            r3.j(r0, r2)     // Catch:{ all -> 0x0015 }
        L_0x002f:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r3, r0)     // Catch:{ all -> 0x0015 }
            java.lang.String r1 = "ugcVideoId"
            int r1 = androidx.room.util.k.d(r3, r1)     // Catch:{ all -> 0x0015 }
            java.lang.String r2 = "progress"
            int r2 = androidx.room.util.k.d(r3, r2)     // Catch:{ all -> 0x0015 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r3, r5)     // Catch:{ all -> 0x0015 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r3, r6)     // Catch:{ all -> 0x0015 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r3, r7)     // Catch:{ all -> 0x0015 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r3, r8)     // Catch:{ all -> 0x0015 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r3, r9)     // Catch:{ all -> 0x0015 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r3, r10)     // Catch:{ all -> 0x0015 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r3, r11)     // Catch:{ all -> 0x0015 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r3, r12)     // Catch:{ all -> 0x0015 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r3, r13)     // Catch:{ all -> 0x0015 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r3, r14)     // Catch:{ all -> 0x0015 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r3, r15)     // Catch:{ all -> 0x0015 }
            java.lang.String r4 = "totalDuration"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r76 = r4
            java.lang.String r4 = "subjectDurationSeconds"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r77 = r4
            java.lang.String r4 = "averageHueLight"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r78 = r4
            java.lang.String r4 = "subjectType"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r16 = r4
            java.lang.String r4 = "hasDelete"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r17 = r4
            java.lang.String r4 = "playMode"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r18 = r4
            java.lang.String r4 = "downloadUrl"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r19 = r4
            java.lang.String r4 = "downloadResid"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r20 = r4
            java.lang.String r4 = "downloadFilePath"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r21 = r4
            java.lang.String r4 = "downloadSize"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r22 = r4
            java.lang.String r4 = "lastAdStartTimeStamp"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r23 = r4
            java.lang.String r4 = "lastAdEndTimeStamp"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r24 = r4
            java.lang.String r4 = "rewardPlayed"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r25 = r4
            java.lang.String r4 = "rewardUnlock"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r26 = r4
            java.lang.String r4 = "rewardFree"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r27 = r4
            java.lang.String r4 = "ops"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r28 = r4
            java.lang.String r4 = "uid"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r29 = r4
            java.lang.String r4 = "userName"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r30 = r4
            java.lang.String r4 = "userAvatar"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r31 = r4
            java.lang.String r4 = "description"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r32 = r4
            java.lang.String r4 = "videoStyle"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            r33 = r4
            java.lang.String r4 = "kidId"
            int r4 = androidx.room.util.k.d(r3, r4)     // Catch:{ all -> 0x0015 }
            boolean r34 = r3.A0()     // Catch:{ all -> 0x0015 }
            r35 = 0
            if (r34 == 0) goto L_0x03a2
            boolean r34 = r3.isNull(r0)     // Catch:{ all -> 0x0015 }
            if (r34 == 0) goto L_0x0142
            r37 = r35
            goto L_0x0148
        L_0x0142:
            java.lang.String r0 = r3.n0(r0)     // Catch:{ all -> 0x0015 }
            r37 = r0
        L_0x0148:
            boolean r0 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0151
            r38 = r35
            goto L_0x0157
        L_0x0151:
            java.lang.String r0 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r38 = r0
        L_0x0157:
            long r39 = r3.getLong(r2)     // Catch:{ all -> 0x0015 }
            boolean r0 = r3.isNull(r5)     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0164
            r41 = r35
            goto L_0x016a
        L_0x0164:
            java.lang.String r0 = r3.n0(r5)     // Catch:{ all -> 0x0015 }
            r41 = r0
        L_0x016a:
            boolean r0 = r3.isNull(r6)     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0173
            r42 = r35
            goto L_0x0179
        L_0x0173:
            java.lang.String r0 = r3.n0(r6)     // Catch:{ all -> 0x0015 }
            r42 = r0
        L_0x0179:
            boolean r0 = r3.isNull(r7)     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0182
            r43 = r35
            goto L_0x0188
        L_0x0182:
            java.lang.String r0 = r3.n0(r7)     // Catch:{ all -> 0x0015 }
            r43 = r0
        L_0x0188:
            long r0 = r3.getLong(r8)     // Catch:{ all -> 0x0015 }
            int r0 = (int) r0     // Catch:{ all -> 0x0015 }
            boolean r1 = r3.isNull(r9)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0196
            r45 = r35
            goto L_0x019c
        L_0x0196:
            java.lang.String r1 = r3.n0(r9)     // Catch:{ all -> 0x0015 }
            r45 = r1
        L_0x019c:
            boolean r1 = r3.isNull(r10)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x01a5
            r46 = r35
            goto L_0x01b0
        L_0x01a5:
            long r1 = r3.getLong(r10)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r1     // Catch:{ all -> 0x0015 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r46 = r1
        L_0x01b0:
            boolean r1 = r3.isNull(r11)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x01b9
            r47 = r35
            goto L_0x01c4
        L_0x01b9:
            long r1 = r3.getLong(r11)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r1     // Catch:{ all -> 0x0015 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r47 = r1
        L_0x01c4:
            boolean r1 = r3.isNull(r12)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x01cd
            r48 = r35
            goto L_0x01d8
        L_0x01cd:
            long r1 = r3.getLong(r12)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r1     // Catch:{ all -> 0x0015 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r48 = r1
        L_0x01d8:
            boolean r1 = r3.isNull(r13)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x01e1
            r49 = r35
            goto L_0x01ec
        L_0x01e1:
            long r1 = r3.getLong(r13)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r1     // Catch:{ all -> 0x0015 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r49 = r1
        L_0x01ec:
            long r50 = r3.getLong(r14)     // Catch:{ all -> 0x0015 }
            boolean r1 = r3.isNull(r15)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x01fb
            r1 = r76
            r52 = r35
            goto L_0x0203
        L_0x01fb:
            java.lang.String r1 = r3.n0(r15)     // Catch:{ all -> 0x0015 }
            r52 = r1
            r1 = r76
        L_0x0203:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x020e
            r1 = r77
            r53 = r35
            goto L_0x021a
        L_0x020e:
            long r1 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r53 = r1
            r1 = r77
        L_0x021a:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0225
            r1 = r78
            r54 = r35
            goto L_0x0231
        L_0x0225:
            long r1 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r54 = r1
            r1 = r78
        L_0x0231:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x023c
            r1 = r16
            r55 = r35
            goto L_0x0244
        L_0x023c:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r55 = r1
            r1 = r16
        L_0x0244:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x024f
            r1 = r17
            r56 = r35
            goto L_0x025c
        L_0x024f:
            long r1 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r1     // Catch:{ all -> 0x0015 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0015 }
            r56 = r1
            r1 = r17
        L_0x025c:
            long r1 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r1     // Catch:{ all -> 0x0015 }
            r2 = 0
            if (r1 == 0) goto L_0x0269
            r1 = r18
            r57 = 1
            goto L_0x026d
        L_0x0269:
            r57 = r2
            r1 = r18
        L_0x026d:
            boolean r5 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x0278
            r1 = r19
            r58 = r35
            goto L_0x0280
        L_0x0278:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r58 = r1
            r1 = r19
        L_0x0280:
            boolean r5 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x028b
            r1 = r20
            r59 = r35
            goto L_0x0293
        L_0x028b:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r59 = r1
            r1 = r20
        L_0x0293:
            boolean r5 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x029e
            r1 = r21
            r60 = r35
            goto L_0x02a6
        L_0x029e:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r60 = r1
            r1 = r21
        L_0x02a6:
            boolean r5 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x02b1
            r1 = r22
            r61 = r35
            goto L_0x02b9
        L_0x02b1:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r61 = r1
            r1 = r22
        L_0x02b9:
            long r62 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            r1 = r23
            boolean r5 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x02ca
            r1 = r24
            r64 = r35
            goto L_0x02d6
        L_0x02ca:
            long r5 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0015 }
            r64 = r1
            r1 = r24
        L_0x02d6:
            boolean r5 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r5 == 0) goto L_0x02e1
            r1 = r25
            r65 = r35
            goto L_0x02ed
        L_0x02e1:
            long r5 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0015 }
            r65 = r1
            r1 = r25
        L_0x02ed:
            long r5 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r5     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x02f9
            r1 = r26
            r66 = 1
            goto L_0x02fd
        L_0x02f9:
            r66 = r2
            r1 = r26
        L_0x02fd:
            long r5 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r5     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0309
            r1 = r27
            r67 = 1
            goto L_0x030d
        L_0x0309:
            r67 = r2
            r1 = r27
        L_0x030d:
            long r5 = r3.getLong(r1)     // Catch:{ all -> 0x0015 }
            int r1 = (int) r5     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0319
            r1 = r28
            r68 = 1
            goto L_0x031d
        L_0x0319:
            r68 = r2
            r1 = r28
        L_0x031d:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0328
            r1 = r29
            r69 = r35
            goto L_0x0330
        L_0x0328:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r69 = r1
            r1 = r29
        L_0x0330:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x033b
            r1 = r30
            r70 = r35
            goto L_0x0343
        L_0x033b:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r70 = r1
            r1 = r30
        L_0x0343:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x034e
            r1 = r31
            r71 = r35
            goto L_0x0356
        L_0x034e:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r71 = r1
            r1 = r31
        L_0x0356:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0361
            r1 = r32
            r72 = r35
            goto L_0x0369
        L_0x0361:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r72 = r1
            r1 = r32
        L_0x0369:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0374
            r1 = r33
            r73 = r35
            goto L_0x037c
        L_0x0374:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r73 = r1
            r1 = r33
        L_0x037c:
            boolean r2 = r3.isNull(r1)     // Catch:{ all -> 0x0015 }
            if (r2 == 0) goto L_0x0385
            r74 = r35
            goto L_0x038b
        L_0x0385:
            java.lang.String r1 = r3.n0(r1)     // Catch:{ all -> 0x0015 }
            r74 = r1
        L_0x038b:
            boolean r1 = r3.isNull(r4)     // Catch:{ all -> 0x0015 }
            if (r1 == 0) goto L_0x0394
        L_0x0391:
            r75 = r35
            goto L_0x0399
        L_0x0394:
            java.lang.String r35 = r3.n0(r4)     // Catch:{ all -> 0x0015 }
            goto L_0x0391
        L_0x0399:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r35 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0015 }
            r36 = r35
            r44 = r0
            r36.<init>(r37, r38, r39, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75)     // Catch:{ all -> 0x0015 }
        L_0x03a2:
            r3.close()
            return r35
        L_0x03a6:
            r3.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.Z(java.lang.String, java.lang.String, java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v0, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v3, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r76v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v4, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: com.transsion.baselib.db.video.UGCVideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r36v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.UGCVideoDetailPlayBean a0(java.lang.String r77, java.lang.String r78, z3.b r79) {
        /*
            r0 = r77
            r1 = r78
            java.lang.String r2 = "SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND ugcVideoId = ? AND (kidId IS NULL OR kidId = '') ORDER BY timeStamp DESC LIMIT 1"
            r3 = r79
            z3.e r2 = r3.D0(r2)
            r3 = 1
            if (r0 != 0) goto L_0x0016
            r2.g(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x0019
        L_0x0013:
            r0 = move-exception
            goto L_0x039a
        L_0x0016:
            r2.j(r3, r0)     // Catch:{ all -> 0x0013 }
        L_0x0019:
            r0 = 2
            if (r1 != 0) goto L_0x0020
            r2.g(r0)     // Catch:{ all -> 0x0013 }
            goto L_0x0023
        L_0x0020:
            r2.j(r0, r1)     // Catch:{ all -> 0x0013 }
        L_0x0023:
            java.lang.String r0 = "collectionId"
            int r0 = androidx.room.util.k.d(r2, r0)     // Catch:{ all -> 0x0013 }
            java.lang.String r1 = "ugcVideoId"
            int r1 = androidx.room.util.k.d(r2, r1)     // Catch:{ all -> 0x0013 }
            java.lang.String r4 = "progress"
            int r4 = androidx.room.util.k.d(r2, r4)     // Catch:{ all -> 0x0013 }
            java.lang.String r5 = "title"
            int r5 = androidx.room.util.k.d(r2, r5)     // Catch:{ all -> 0x0013 }
            java.lang.String r6 = "coverUrl"
            int r6 = androidx.room.util.k.d(r2, r6)     // Catch:{ all -> 0x0013 }
            java.lang.String r7 = "thumbnail"
            int r7 = androidx.room.util.k.d(r2, r7)     // Catch:{ all -> 0x0013 }
            java.lang.String r8 = "position"
            int r8 = androidx.room.util.k.d(r2, r8)     // Catch:{ all -> 0x0013 }
            java.lang.String r9 = "type"
            int r9 = androidx.room.util.k.d(r2, r9)     // Catch:{ all -> 0x0013 }
            java.lang.String r10 = "cateLev1Id"
            int r10 = androidx.room.util.k.d(r2, r10)     // Catch:{ all -> 0x0013 }
            java.lang.String r11 = "cateLev2Id"
            int r11 = androidx.room.util.k.d(r2, r11)     // Catch:{ all -> 0x0013 }
            java.lang.String r12 = "cateLev3Id"
            int r12 = androidx.room.util.k.d(r2, r12)     // Catch:{ all -> 0x0013 }
            java.lang.String r13 = "cateLev4Id"
            int r13 = androidx.room.util.k.d(r2, r13)     // Catch:{ all -> 0x0013 }
            java.lang.String r14 = "timeStamp"
            int r14 = androidx.room.util.k.d(r2, r14)     // Catch:{ all -> 0x0013 }
            java.lang.String r15 = "subtitleSelectId"
            int r15 = androidx.room.util.k.d(r2, r15)     // Catch:{ all -> 0x0013 }
            java.lang.String r3 = "totalDuration"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r77 = r3
            java.lang.String r3 = "subjectDurationSeconds"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r78 = r3
            java.lang.String r3 = "averageHueLight"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r16 = r3
            java.lang.String r3 = "subjectType"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r17 = r3
            java.lang.String r3 = "hasDelete"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r18 = r3
            java.lang.String r3 = "playMode"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r19 = r3
            java.lang.String r3 = "downloadUrl"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r20 = r3
            java.lang.String r3 = "downloadResid"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r21 = r3
            java.lang.String r3 = "downloadFilePath"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r22 = r3
            java.lang.String r3 = "downloadSize"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r23 = r3
            java.lang.String r3 = "lastAdStartTimeStamp"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r24 = r3
            java.lang.String r3 = "lastAdEndTimeStamp"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r25 = r3
            java.lang.String r3 = "rewardPlayed"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r26 = r3
            java.lang.String r3 = "rewardUnlock"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r27 = r3
            java.lang.String r3 = "rewardFree"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r28 = r3
            java.lang.String r3 = "ops"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r29 = r3
            java.lang.String r3 = "uid"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r30 = r3
            java.lang.String r3 = "userName"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r31 = r3
            java.lang.String r3 = "userAvatar"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r32 = r3
            java.lang.String r3 = "description"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r33 = r3
            java.lang.String r3 = "videoStyle"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            r34 = r3
            java.lang.String r3 = "kidId"
            int r3 = androidx.room.util.k.d(r2, r3)     // Catch:{ all -> 0x0013 }
            boolean r35 = r2.A0()     // Catch:{ all -> 0x0013 }
            r36 = 0
            if (r35 == 0) goto L_0x0396
            boolean r35 = r2.isNull(r0)     // Catch:{ all -> 0x0013 }
            if (r35 == 0) goto L_0x0136
            r38 = r36
            goto L_0x013c
        L_0x0136:
            java.lang.String r0 = r2.n0(r0)     // Catch:{ all -> 0x0013 }
            r38 = r0
        L_0x013c:
            boolean r0 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0145
            r39 = r36
            goto L_0x014b
        L_0x0145:
            java.lang.String r0 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r39 = r0
        L_0x014b:
            long r40 = r2.getLong(r4)     // Catch:{ all -> 0x0013 }
            boolean r0 = r2.isNull(r5)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0158
            r42 = r36
            goto L_0x015e
        L_0x0158:
            java.lang.String r0 = r2.n0(r5)     // Catch:{ all -> 0x0013 }
            r42 = r0
        L_0x015e:
            boolean r0 = r2.isNull(r6)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0167
            r43 = r36
            goto L_0x016d
        L_0x0167:
            java.lang.String r0 = r2.n0(r6)     // Catch:{ all -> 0x0013 }
            r43 = r0
        L_0x016d:
            boolean r0 = r2.isNull(r7)     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0176
            r44 = r36
            goto L_0x017c
        L_0x0176:
            java.lang.String r0 = r2.n0(r7)     // Catch:{ all -> 0x0013 }
            r44 = r0
        L_0x017c:
            long r0 = r2.getLong(r8)     // Catch:{ all -> 0x0013 }
            int r0 = (int) r0     // Catch:{ all -> 0x0013 }
            boolean r1 = r2.isNull(r9)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x018a
            r46 = r36
            goto L_0x0190
        L_0x018a:
            java.lang.String r1 = r2.n0(r9)     // Catch:{ all -> 0x0013 }
            r46 = r1
        L_0x0190:
            boolean r1 = r2.isNull(r10)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0199
            r47 = r36
            goto L_0x01a4
        L_0x0199:
            long r4 = r2.getLong(r10)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r47 = r1
        L_0x01a4:
            boolean r1 = r2.isNull(r11)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01ad
            r48 = r36
            goto L_0x01b8
        L_0x01ad:
            long r4 = r2.getLong(r11)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r48 = r1
        L_0x01b8:
            boolean r1 = r2.isNull(r12)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01c1
            r49 = r36
            goto L_0x01cc
        L_0x01c1:
            long r4 = r2.getLong(r12)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r49 = r1
        L_0x01cc:
            boolean r1 = r2.isNull(r13)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01d5
            r50 = r36
            goto L_0x01e0
        L_0x01d5:
            long r4 = r2.getLong(r13)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r50 = r1
        L_0x01e0:
            long r51 = r2.getLong(r14)     // Catch:{ all -> 0x0013 }
            boolean r1 = r2.isNull(r15)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x01ef
            r1 = r77
            r53 = r36
            goto L_0x01f7
        L_0x01ef:
            java.lang.String r1 = r2.n0(r15)     // Catch:{ all -> 0x0013 }
            r53 = r1
            r1 = r77
        L_0x01f7:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0202
            r1 = r78
            r54 = r36
            goto L_0x020e
        L_0x0202:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0013 }
            r54 = r1
            r1 = r78
        L_0x020e:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0219
            r1 = r16
            r55 = r36
            goto L_0x0225
        L_0x0219:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0013 }
            r55 = r1
            r1 = r16
        L_0x0225:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0230
            r1 = r17
            r56 = r36
            goto L_0x0238
        L_0x0230:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r56 = r1
            r1 = r17
        L_0x0238:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0243
            r1 = r18
            r57 = r36
            goto L_0x0250
        L_0x0243:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x0013 }
            r57 = r1
            r1 = r18
        L_0x0250:
            long r4 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r4     // Catch:{ all -> 0x0013 }
            r4 = 0
            if (r1 == 0) goto L_0x025d
            r1 = r19
            r58 = 1
            goto L_0x0261
        L_0x025d:
            r58 = r4
            r1 = r19
        L_0x0261:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x026c
            r1 = r20
            r59 = r36
            goto L_0x0274
        L_0x026c:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r59 = r1
            r1 = r20
        L_0x0274:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x027f
            r1 = r21
            r60 = r36
            goto L_0x0287
        L_0x027f:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r60 = r1
            r1 = r21
        L_0x0287:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x0292
            r1 = r22
            r61 = r36
            goto L_0x029a
        L_0x0292:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r61 = r1
            r1 = r22
        L_0x029a:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02a5
            r1 = r23
            r62 = r36
            goto L_0x02ad
        L_0x02a5:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r62 = r1
            r1 = r23
        L_0x02ad:
            long r63 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            r1 = r24
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02be
            r1 = r25
            r65 = r36
            goto L_0x02ca
        L_0x02be:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0013 }
            r65 = r1
            r1 = r25
        L_0x02ca:
            boolean r5 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r5 == 0) goto L_0x02d5
            r1 = r26
            r66 = r36
            goto L_0x02e1
        L_0x02d5:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x0013 }
            r66 = r1
            r1 = r26
        L_0x02e1:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x02ed
            r1 = r27
            r67 = 1
            goto L_0x02f1
        L_0x02ed:
            r67 = r4
            r1 = r27
        L_0x02f1:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x02fd
            r1 = r28
            r68 = 1
            goto L_0x0301
        L_0x02fd:
            r68 = r4
            r1 = r28
        L_0x0301:
            long r5 = r2.getLong(r1)     // Catch:{ all -> 0x0013 }
            int r1 = (int) r5     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x030d
            r1 = r29
            r69 = 1
            goto L_0x0311
        L_0x030d:
            r69 = r4
            r1 = r29
        L_0x0311:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x031c
            r1 = r30
            r70 = r36
            goto L_0x0324
        L_0x031c:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r70 = r1
            r1 = r30
        L_0x0324:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x032f
            r1 = r31
            r71 = r36
            goto L_0x0337
        L_0x032f:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r71 = r1
            r1 = r31
        L_0x0337:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0342
            r1 = r32
            r72 = r36
            goto L_0x034a
        L_0x0342:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r72 = r1
            r1 = r32
        L_0x034a:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0355
            r1 = r33
            r73 = r36
            goto L_0x035d
        L_0x0355:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r73 = r1
            r1 = r33
        L_0x035d:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0368
            r1 = r34
            r74 = r36
            goto L_0x0370
        L_0x0368:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r74 = r1
            r1 = r34
        L_0x0370:
            boolean r4 = r2.isNull(r1)     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0379
            r75 = r36
            goto L_0x037f
        L_0x0379:
            java.lang.String r1 = r2.n0(r1)     // Catch:{ all -> 0x0013 }
            r75 = r1
        L_0x037f:
            boolean r1 = r2.isNull(r3)     // Catch:{ all -> 0x0013 }
            if (r1 == 0) goto L_0x0388
        L_0x0385:
            r76 = r36
            goto L_0x038d
        L_0x0388:
            java.lang.String r36 = r2.n0(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x0385
        L_0x038d:
            com.transsion.baselib.db.video.UGCVideoDetailPlayBean r36 = new com.transsion.baselib.db.video.UGCVideoDetailPlayBean     // Catch:{ all -> 0x0013 }
            r37 = r36
            r45 = r0
            r37.<init>(r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76)     // Catch:{ all -> 0x0013 }
        L_0x0396:
            r2.close()
            return r36
        L_0x039a:
            r2.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.n0.a0(java.lang.String, java.lang.String, z3.b):com.transsion.baselib.db.video.UGCVideoDetailPlayBean");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List b0(String str, int i11, int i12, z3.b bVar) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i13;
        String str6;
        int i14;
        String str7;
        int i15;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str8;
        int i16;
        Long l11;
        int i17;
        int i18;
        Long valueOf;
        String str9;
        int i19;
        int i20;
        Integer valueOf2;
        int i21;
        boolean z10;
        int i22;
        String str10;
        int i23;
        String str11;
        int i24;
        int i25;
        String str12;
        int i26;
        String str13;
        int i27;
        Long l12;
        int i28;
        int i29;
        Long valueOf3;
        int i30;
        int i31;
        boolean z11;
        int i32;
        boolean z12;
        boolean z13;
        int i33;
        String str14;
        int i34;
        String str15;
        int i35;
        int i36;
        String str16;
        int i37;
        String str17;
        int i38;
        String str18;
        int i39;
        String str19;
        int i40;
        String str20 = str;
        z3.e D0 = bVar.D0("SELECT * FROM ugc_video_detail_play WHERE kidId = ? AND coverUrl IS NOT NULL AND collectionId LIKE 'SINGLE_%' ORDER BY timeStamp DESC LIMIT ? OFFSET ?");
        if (str20 == null) {
            try {
                D0.g(1);
            } catch (Throwable th2) {
                D0.close();
                throw th2;
            }
        } else {
            D0.j(1, str20);
        }
        D0.c(2, (long) i11);
        D0.c(3, (long) i12);
        int d11 = k.d(D0, "collectionId");
        int d12 = k.d(D0, "ugcVideoId");
        int d13 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
        int d14 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
        int d15 = k.d(D0, "coverUrl");
        int d16 = k.d(D0, "thumbnail");
        int d17 = k.d(D0, RequestParameters.POSITION);
        int d18 = k.d(D0, NativeComponentConstants.KEY_COMPONENT_TYPE);
        int d19 = k.d(D0, "cateLev1Id");
        int d20 = k.d(D0, "cateLev2Id");
        int d21 = k.d(D0, "cateLev3Id");
        int d22 = k.d(D0, "cateLev4Id");
        int d23 = k.d(D0, "timeStamp");
        int d24 = k.d(D0, "subtitleSelectId");
        int d25 = k.d(D0, "totalDuration");
        int d26 = k.d(D0, "subjectDurationSeconds");
        int d27 = k.d(D0, "averageHueLight");
        int d28 = k.d(D0, "subjectType");
        int d29 = k.d(D0, "hasDelete");
        int d30 = k.d(D0, "playMode");
        int d31 = k.d(D0, "downloadUrl");
        int d32 = k.d(D0, "downloadResid");
        int d33 = k.d(D0, "downloadFilePath");
        int d34 = k.d(D0, "downloadSize");
        int d35 = k.d(D0, "lastAdStartTimeStamp");
        int d36 = k.d(D0, "lastAdEndTimeStamp");
        int d37 = k.d(D0, "rewardPlayed");
        int d38 = k.d(D0, "rewardUnlock");
        int d39 = k.d(D0, "rewardFree");
        int d40 = k.d(D0, "ops");
        int d41 = k.d(D0, CommonUtils.PARAM_UID);
        int d42 = k.d(D0, "userName");
        int d43 = k.d(D0, "userAvatar");
        int d44 = k.d(D0, TrackingKey.DESCRIPTION);
        int d45 = k.d(D0, "videoStyle");
        int d46 = k.d(D0, "kidId");
        ArrayList arrayList = new ArrayList();
        while (D0.A0()) {
            String str21 = null;
            if (D0.isNull(d11)) {
                str2 = null;
            } else {
                str2 = D0.n0(d11);
            }
            if (D0.isNull(d12)) {
                str3 = null;
            } else {
                str3 = D0.n0(d12);
            }
            long j11 = D0.getLong(d13);
            if (D0.isNull(d14)) {
                str4 = null;
            } else {
                str4 = D0.n0(d14);
            }
            if (D0.isNull(d15)) {
                str5 = null;
            } else {
                str5 = D0.n0(d15);
            }
            if (D0.isNull(d16)) {
                i14 = d12;
                i13 = d13;
                str6 = null;
            } else {
                i13 = d13;
                str6 = D0.n0(d16);
                i14 = d12;
            }
            int i41 = (int) D0.getLong(d17);
            if (D0.isNull(d18)) {
                str7 = null;
            } else {
                str7 = D0.n0(d18);
            }
            if (D0.isNull(d19)) {
                i15 = d14;
                num = null;
            } else {
                i15 = d14;
                num = Integer.valueOf((int) D0.getLong(d19));
            }
            if (D0.isNull(d20)) {
                num2 = null;
            } else {
                num2 = Integer.valueOf((int) D0.getLong(d20));
            }
            if (D0.isNull(d21)) {
                num3 = null;
            } else {
                num3 = Integer.valueOf((int) D0.getLong(d21));
            }
            if (D0.isNull(d22)) {
                num4 = null;
            } else {
                num4 = Integer.valueOf((int) D0.getLong(d22));
            }
            long j12 = D0.getLong(d23);
            if (D0.isNull(d24)) {
                i16 = d25;
                str8 = null;
            } else {
                str8 = D0.n0(d24);
                i16 = d25;
            }
            if (D0.isNull(i16)) {
                i17 = d26;
                l11 = null;
            } else {
                l11 = Long.valueOf(D0.getLong(i16));
                i17 = d26;
            }
            if (D0.isNull(i17)) {
                i18 = d11;
                valueOf = null;
            } else {
                i18 = d11;
                valueOf = Long.valueOf(D0.getLong(i17));
            }
            int i42 = d27;
            if (D0.isNull(i42)) {
                d27 = i42;
                i19 = d28;
                str9 = null;
            } else {
                String n02 = D0.n0(i42);
                d27 = i42;
                i19 = d28;
                str9 = n02;
            }
            if (D0.isNull(i19)) {
                i20 = i16;
                d26 = i17;
                i21 = d29;
                valueOf2 = null;
            } else {
                i20 = i16;
                d26 = i17;
                valueOf2 = Integer.valueOf((int) D0.getLong(i19));
                i21 = d29;
            }
            int i43 = d15;
            if (((int) D0.getLong(i21)) != 0) {
                i22 = d30;
                z10 = true;
            } else {
                i22 = d30;
                z10 = false;
            }
            if (D0.isNull(i22)) {
                i23 = d31;
                str10 = null;
            } else {
                str10 = D0.n0(i22);
                i23 = d31;
            }
            if (D0.isNull(i23)) {
                i24 = i19;
                i25 = d32;
                str11 = null;
            } else {
                str11 = D0.n0(i23);
                i24 = i19;
                i25 = d32;
            }
            if (D0.isNull(i25)) {
                d32 = i25;
                i26 = d33;
                str12 = null;
            } else {
                str12 = D0.n0(i25);
                d32 = i25;
                i26 = d33;
            }
            if (D0.isNull(i26)) {
                d33 = i26;
                i27 = d34;
                str13 = null;
            } else {
                str13 = D0.n0(i26);
                d33 = i26;
                i27 = d34;
            }
            long j13 = D0.getLong(i27);
            d34 = i27;
            int i44 = d35;
            if (D0.isNull(i44)) {
                d35 = i44;
                i28 = d36;
                l12 = null;
            } else {
                l12 = Long.valueOf(D0.getLong(i44));
                d35 = i44;
                i28 = d36;
            }
            if (D0.isNull(i28)) {
                d36 = i28;
                i29 = i22;
                i30 = d37;
                valueOf3 = null;
            } else {
                i29 = i22;
                valueOf3 = Long.valueOf(D0.getLong(i28));
                d36 = i28;
                i30 = d37;
            }
            int i45 = i21;
            if (((int) D0.getLong(i30)) != 0) {
                i31 = d38;
                z11 = true;
            } else {
                i31 = d38;
                z11 = false;
            }
            int i46 = i23;
            if (((int) D0.getLong(i31)) != 0) {
                i32 = d39;
                z12 = true;
            } else {
                i32 = d39;
                z12 = false;
            }
            int i47 = d16;
            if (((int) D0.getLong(i32)) != 0) {
                i33 = d40;
                z13 = true;
            } else {
                i33 = d40;
                z13 = false;
            }
            if (D0.isNull(i33)) {
                i34 = d41;
                str14 = null;
            } else {
                str14 = D0.n0(i33);
                i34 = d41;
            }
            if (D0.isNull(i34)) {
                i35 = i30;
                i36 = d42;
                str15 = null;
            } else {
                str15 = D0.n0(i34);
                i35 = i30;
                i36 = d42;
            }
            if (D0.isNull(i36)) {
                d42 = i36;
                i37 = d43;
                str16 = null;
            } else {
                d42 = i36;
                str16 = D0.n0(i36);
                i37 = d43;
            }
            if (D0.isNull(i37)) {
                d43 = i37;
                i38 = d44;
                str17 = null;
            } else {
                d43 = i37;
                str17 = D0.n0(i37);
                i38 = d44;
            }
            if (D0.isNull(i38)) {
                d44 = i38;
                i39 = d45;
                str18 = null;
            } else {
                d44 = i38;
                str18 = D0.n0(i38);
                i39 = d45;
            }
            if (D0.isNull(i39)) {
                d45 = i39;
                i40 = d46;
                str19 = null;
            } else {
                d45 = i39;
                str19 = D0.n0(i39);
                i40 = d46;
            }
            if (!D0.isNull(i40)) {
                str21 = D0.n0(i40);
            }
            d46 = i40;
            arrayList.add(new UGCVideoDetailPlayBean(str2, str3, j11, str4, str5, str6, i41, str7, num, num2, num3, num4, j12, str8, l11, valueOf, str9, valueOf2, z10, str10, str11, str12, str13, j13, l12, valueOf3, z11, z12, z13, str14, str15, str16, str17, str18, str19, str21));
            d11 = i18;
            d40 = i33;
            d41 = i34;
            d25 = i20;
            d15 = i43;
            d28 = i24;
            d29 = i45;
            d31 = i46;
            d16 = i47;
            d12 = i14;
            d38 = i31;
            d39 = i32;
            d37 = i35;
            d13 = i13;
            d14 = i15;
            d30 = i29;
        }
        D0.close();
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List c0(int i11, int i12, z3.b bVar) {
        String str;
        String str2;
        String str3;
        String str4;
        int i13;
        String str5;
        int i14;
        String str6;
        int i15;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        String str7;
        int i16;
        Long l11;
        int i17;
        Long l12;
        int i18;
        String str8;
        int i19;
        int i20;
        int i21;
        Integer valueOf;
        int i22;
        boolean z10;
        int i23;
        String str9;
        int i24;
        String str10;
        int i25;
        int i26;
        String str11;
        int i27;
        String str12;
        int i28;
        Long l13;
        int i29;
        int i30;
        Long valueOf2;
        int i31;
        int i32;
        boolean z11;
        int i33;
        boolean z12;
        boolean z13;
        int i34;
        String str13;
        int i35;
        String str14;
        int i36;
        String str15;
        int i37;
        String str16;
        int i38;
        String str17;
        int i39;
        String str18;
        int i40;
        z3.e D0 = bVar.D0("SELECT * FROM ugc_video_detail_play WHERE (kidId IS NULL OR kidId = '') AND coverUrl IS NOT NULL AND collectionId LIKE 'SINGLE_%' ORDER BY timeStamp DESC LIMIT ? OFFSET ?");
        try {
            D0.c(1, (long) i11);
            D0.c(2, (long) i12);
            int d11 = k.d(D0, "collectionId");
            int d12 = k.d(D0, "ugcVideoId");
            int d13 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
            int d14 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
            int d15 = k.d(D0, "coverUrl");
            int d16 = k.d(D0, "thumbnail");
            int d17 = k.d(D0, RequestParameters.POSITION);
            int d18 = k.d(D0, NativeComponentConstants.KEY_COMPONENT_TYPE);
            int d19 = k.d(D0, "cateLev1Id");
            int d20 = k.d(D0, "cateLev2Id");
            int d21 = k.d(D0, "cateLev3Id");
            int d22 = k.d(D0, "cateLev4Id");
            int d23 = k.d(D0, "timeStamp");
            int d24 = k.d(D0, "subtitleSelectId");
            int d25 = k.d(D0, "totalDuration");
            int d26 = k.d(D0, "subjectDurationSeconds");
            int d27 = k.d(D0, "averageHueLight");
            int d28 = k.d(D0, "subjectType");
            int d29 = k.d(D0, "hasDelete");
            int d30 = k.d(D0, "playMode");
            int d31 = k.d(D0, "downloadUrl");
            int d32 = k.d(D0, "downloadResid");
            int d33 = k.d(D0, "downloadFilePath");
            int d34 = k.d(D0, "downloadSize");
            int d35 = k.d(D0, "lastAdStartTimeStamp");
            int d36 = k.d(D0, "lastAdEndTimeStamp");
            int d37 = k.d(D0, "rewardPlayed");
            int d38 = k.d(D0, "rewardUnlock");
            int d39 = k.d(D0, "rewardFree");
            int d40 = k.d(D0, "ops");
            int d41 = k.d(D0, CommonUtils.PARAM_UID);
            int d42 = k.d(D0, "userName");
            int d43 = k.d(D0, "userAvatar");
            int d44 = k.d(D0, TrackingKey.DESCRIPTION);
            int d45 = k.d(D0, "videoStyle");
            int d46 = k.d(D0, "kidId");
            ArrayList arrayList = new ArrayList();
            while (D0.A0()) {
                String str19 = null;
                if (D0.isNull(d11)) {
                    str = null;
                } else {
                    str = D0.n0(d11);
                }
                if (D0.isNull(d12)) {
                    str2 = null;
                } else {
                    str2 = D0.n0(d12);
                }
                long j11 = D0.getLong(d13);
                if (D0.isNull(d14)) {
                    str3 = null;
                } else {
                    str3 = D0.n0(d14);
                }
                if (D0.isNull(d15)) {
                    str4 = null;
                } else {
                    str4 = D0.n0(d15);
                }
                if (D0.isNull(d16)) {
                    i14 = d11;
                    i13 = d12;
                    str5 = null;
                } else {
                    i13 = d12;
                    str5 = D0.n0(d16);
                    i14 = d11;
                }
                int i41 = (int) D0.getLong(d17);
                if (D0.isNull(d18)) {
                    str6 = null;
                } else {
                    str6 = D0.n0(d18);
                }
                if (D0.isNull(d19)) {
                    i15 = d13;
                    num = null;
                } else {
                    i15 = d13;
                    num = Integer.valueOf((int) D0.getLong(d19));
                }
                if (D0.isNull(d20)) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf((int) D0.getLong(d20));
                }
                if (D0.isNull(d21)) {
                    num3 = null;
                } else {
                    num3 = Integer.valueOf((int) D0.getLong(d21));
                }
                if (D0.isNull(d22)) {
                    num4 = null;
                } else {
                    num4 = Integer.valueOf((int) D0.getLong(d22));
                }
                long j12 = D0.getLong(d23);
                if (D0.isNull(d24)) {
                    i16 = d25;
                    str7 = null;
                } else {
                    str7 = D0.n0(d24);
                    i16 = d25;
                }
                if (D0.isNull(i16)) {
                    i17 = d26;
                    l11 = null;
                } else {
                    l11 = Long.valueOf(D0.getLong(i16));
                    i17 = d26;
                }
                if (D0.isNull(i17)) {
                    d25 = i16;
                    i18 = d27;
                    l12 = null;
                } else {
                    d25 = i16;
                    i18 = d27;
                    l12 = Long.valueOf(D0.getLong(i17));
                }
                if (D0.isNull(i18)) {
                    d27 = i18;
                    i19 = d28;
                    str8 = null;
                } else {
                    str8 = D0.n0(i18);
                    d27 = i18;
                    i19 = d28;
                }
                if (D0.isNull(i19)) {
                    i20 = i17;
                    i21 = d14;
                    i22 = d29;
                    valueOf = null;
                } else {
                    i20 = i17;
                    i21 = d14;
                    valueOf = Integer.valueOf((int) D0.getLong(i19));
                    i22 = d29;
                }
                int i42 = d15;
                if (((int) D0.getLong(i22)) != 0) {
                    i23 = d30;
                    z10 = true;
                } else {
                    i23 = d30;
                    z10 = false;
                }
                if (D0.isNull(i23)) {
                    i24 = d31;
                    str9 = null;
                } else {
                    str9 = D0.n0(i23);
                    i24 = d31;
                }
                if (D0.isNull(i24)) {
                    i25 = i19;
                    i26 = d32;
                    str10 = null;
                } else {
                    str10 = D0.n0(i24);
                    i25 = i19;
                    i26 = d32;
                }
                if (D0.isNull(i26)) {
                    d32 = i26;
                    i27 = d33;
                    str11 = null;
                } else {
                    str11 = D0.n0(i26);
                    d32 = i26;
                    i27 = d33;
                }
                if (D0.isNull(i27)) {
                    d33 = i27;
                    i28 = d34;
                    str12 = null;
                } else {
                    str12 = D0.n0(i27);
                    d33 = i27;
                    i28 = d34;
                }
                long j13 = D0.getLong(i28);
                d34 = i28;
                int i43 = d35;
                if (D0.isNull(i43)) {
                    d35 = i43;
                    i29 = d36;
                    l13 = null;
                } else {
                    l13 = Long.valueOf(D0.getLong(i43));
                    d35 = i43;
                    i29 = d36;
                }
                if (D0.isNull(i29)) {
                    d36 = i29;
                    i30 = i23;
                    i31 = d37;
                    valueOf2 = null;
                } else {
                    i30 = i23;
                    valueOf2 = Long.valueOf(D0.getLong(i29));
                    d36 = i29;
                    i31 = d37;
                }
                int i44 = i22;
                if (((int) D0.getLong(i31)) != 0) {
                    i32 = d38;
                    z11 = true;
                } else {
                    i32 = d38;
                    z11 = false;
                }
                int i45 = i24;
                int i46 = i31;
                if (((int) D0.getLong(i32)) != 0) {
                    i33 = d39;
                    z12 = true;
                } else {
                    i33 = d39;
                    z12 = false;
                }
                int i47 = i32;
                if (((int) D0.getLong(i33)) != 0) {
                    i34 = d40;
                    z13 = true;
                } else {
                    i34 = d40;
                    z13 = false;
                }
                if (D0.isNull(i34)) {
                    i35 = d41;
                    str13 = null;
                } else {
                    str13 = D0.n0(i34);
                    i35 = d41;
                }
                if (D0.isNull(i35)) {
                    d40 = i34;
                    i36 = d42;
                    str14 = null;
                } else {
                    d40 = i34;
                    str14 = D0.n0(i35);
                    i36 = d42;
                }
                if (D0.isNull(i36)) {
                    d42 = i36;
                    i37 = d43;
                    str15 = null;
                } else {
                    d42 = i36;
                    str15 = D0.n0(i36);
                    i37 = d43;
                }
                if (D0.isNull(i37)) {
                    d43 = i37;
                    i38 = d44;
                    str16 = null;
                } else {
                    d43 = i37;
                    str16 = D0.n0(i37);
                    i38 = d44;
                }
                if (D0.isNull(i38)) {
                    d44 = i38;
                    i39 = d45;
                    str17 = null;
                } else {
                    d44 = i38;
                    str17 = D0.n0(i38);
                    i39 = d45;
                }
                if (D0.isNull(i39)) {
                    d45 = i39;
                    i40 = d46;
                    str18 = null;
                } else {
                    d45 = i39;
                    str18 = D0.n0(i39);
                    i40 = d46;
                }
                if (!D0.isNull(i40)) {
                    str19 = D0.n0(i40);
                }
                d46 = i40;
                arrayList.add(new UGCVideoDetailPlayBean(str, str2, j11, str3, str4, str5, i41, str6, num, num2, num3, num4, j12, str7, l11, l12, str8, valueOf, z10, str9, str10, str11, str12, j13, l13, valueOf2, z11, z12, z13, str13, str14, str15, str16, str17, str18, str19));
                d41 = i35;
                d11 = i14;
                d12 = i13;
                d13 = i15;
                d30 = i30;
                int i48 = i33;
                d14 = i21;
                d26 = i20;
                d28 = i25;
                d31 = i45;
                d38 = i47;
                d39 = i48;
                int i49 = i44;
                d37 = i46;
                d15 = i42;
                d29 = i49;
            }
            return arrayList;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit d0(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, z3.b bVar) {
        this.f52446b.d(bVar, uGCVideoDetailPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit e0(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, z3.b bVar) {
        this.f52448d.c(bVar, uGCVideoDetailPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit f0(long j11, String str, long j12, int i11, String str2, z3.b bVar) {
        z3.e D0 = bVar.D0("UPDATE UGC_VIDEO_DETAIL_PLAY SET progress = ?, ugcVideoId= ?, timeStamp =?, position = ? WHERE collectionId = ? ");
        try {
            D0.c(1, j11);
            if (str == null) {
                D0.g(2);
            } else {
                D0.j(2, str);
            }
            D0.c(3, j12);
            D0.c(4, (long) i11);
            if (str2 == null) {
                D0.g(5);
            } else {
                D0.j(5, str2);
            }
            D0.A0();
            Unit unit = Unit.f74408a;
            D0.close();
            return unit;
        } catch (Throwable th2) {
            D0.close();
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit g0(String str, String str2, z3.b bVar) {
        z3.e D0 = bVar.D0("UPDATE UGC_VIDEO_DETAIL_PLAY SET subtitleSelectId = ? WHERE collectionId = ? ");
        if (str == null) {
            try {
                D0.g(1);
            } catch (Throwable th2) {
                D0.close();
                throw th2;
            }
        } else {
            D0.j(1, str);
        }
        if (str2 == null) {
            D0.g(2);
        } else {
            D0.j(2, str2);
        }
        D0.A0();
        Unit unit = Unit.f74408a;
        D0.close();
        return unit;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit h0(long j11, String str, String str2, z3.b bVar) {
        z3.e D0 = bVar.D0("UPDATE UGC_VIDEO_DETAIL_PLAY SET totalDuration = ?, ugcVideoId= ? WHERE collectionId = ? ");
        try {
            D0.c(1, j11);
            if (str == null) {
                D0.g(2);
            } else {
                D0.j(2, str);
            }
            if (str2 == null) {
                D0.g(3);
            } else {
                D0.j(3, str2);
            }
            D0.A0();
            Unit unit = Unit.f74408a;
            D0.close();
            return unit;
        } catch (Throwable th2) {
            D0.close();
            throw th2;
        }
    }

    public Object a(Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, false, true, new b0(), continuation);
    }

    public Object b(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, false, true, new a0(str2, str), continuation);
    }

    public Object c(String str, Continuation continuation) {
        return UGCVideoDetailPlayDao.DefaultImpls.b(this, str, continuation);
    }

    public Object d(int i11, int i12, Continuation continuation) {
        return UGCVideoDetailPlayDao.DefaultImpls.c(this, i11, i12, continuation);
    }

    public Object e(String str, String str2, long j11, long j12, int i11, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, false, true, new m0(j12, str2, j11, i11, str), continuation);
    }

    public Object f(int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new e0(i12, i11), continuation);
    }

    public Object g(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new x(str), continuation);
    }

    public Object h(String str, String str2, long j11, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, false, true, new y(j11, str2, str), continuation);
    }

    public Object i(int i11, int i12, String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new v(str, i12, i11), continuation);
    }

    public Object j(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, false, true, new z(str), continuation);
    }

    public Object k(String str, String str2, long j11, long j12, Continuation continuation) {
        return UGCVideoDetailPlayDao.DefaultImpls.e(this, str, str2, j11, j12, continuation);
    }

    public Object l(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new l0(str, str2), continuation);
    }

    public Object m(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new w(str), continuation);
    }

    public Object n(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        return UGCVideoDetailPlayDao.DefaultImpls.d(this, uGCVideoDetailPlayBean, continuation);
    }

    public Object o(int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new h0(i12, i11), continuation);
    }

    public Object p(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        uGCVideoDetailPlayBean.getClass();
        return androidx.room.util.b.f(this.f52445a, false, true, new f0(this, uGCVideoDetailPlayBean), continuation);
    }

    public Object q(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new d0(str, str2), continuation);
    }

    public Object r(String str, Continuation continuation) {
        return UGCVideoDetailPlayDao.DefaultImpls.a(this, str, continuation);
    }

    public Object s(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new i0(str2, str), continuation);
    }

    public Object t(String str, String str2, String str3, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new c0(str, str2, str3), continuation);
    }

    public Object u(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new j0(str), continuation);
    }

    public Object v(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        uGCVideoDetailPlayBean.getClass();
        return androidx.room.util.b.f(this.f52445a, false, true, new g0(this, uGCVideoDetailPlayBean), continuation);
    }

    public Object w(int i11, int i12, String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52445a, true, false, new k0(str, i12, i11), continuation);
    }
}
