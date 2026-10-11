package com.transsion.baselib.db.video;

import androidx.core.app.NotificationCompat;
import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class d1 implements VideoDetailPlayDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52390a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52391b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final ij.b f52392c = new ij.b();

    /* renamed from: d  reason: collision with root package name */
    private final e f52393d;

    /* renamed from: e  reason: collision with root package name */
    private final e f52394e;

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `video_detail_play` (`subjectId`,`id`,`ep`,`se`,`progress`,`title`,`coverUrl`,`thumbnail`,`videoUrl`,`timeStamp`,`subtitleSelectId`,`totalDuration`,`subjectDurationSeconds`,`averageHueLight`,`subjectType`,`hasDelete`,`playMode`,`downloadUrl`,`downloadFilePath`,`downloadSize`,`dubs`,`lastAdStartTimeStamp`,`lastAdEndTimeStamp`,`rewardPlayed`,`rewardUnlock`,`rewardFree`,`ops`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, VideoDetailPlayBean videoDetailPlayBean) {
            if (videoDetailPlayBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, videoDetailPlayBean.getSubjectId());
            }
            if (videoDetailPlayBean.getId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, videoDetailPlayBean.getId());
            }
            eVar.c(3, (long) videoDetailPlayBean.getEp());
            eVar.c(4, (long) videoDetailPlayBean.getSe());
            eVar.c(5, videoDetailPlayBean.getProgress());
            if (videoDetailPlayBean.getTitle() == null) {
                eVar.g(6);
            } else {
                eVar.j(6, videoDetailPlayBean.getTitle());
            }
            if (videoDetailPlayBean.getCoverUrl() == null) {
                eVar.g(7);
            } else {
                eVar.j(7, videoDetailPlayBean.getCoverUrl());
            }
            if (videoDetailPlayBean.getThumbnail() == null) {
                eVar.g(8);
            } else {
                eVar.j(8, videoDetailPlayBean.getThumbnail());
            }
            if (videoDetailPlayBean.getVideoUrl() == null) {
                eVar.g(9);
            } else {
                eVar.j(9, videoDetailPlayBean.getVideoUrl());
            }
            eVar.c(10, videoDetailPlayBean.getTimeStamp());
            if (videoDetailPlayBean.getSubtitleSelectId() == null) {
                eVar.g(11);
            } else {
                eVar.j(11, videoDetailPlayBean.getSubtitleSelectId());
            }
            if (videoDetailPlayBean.getTotalDuration() == null) {
                eVar.g(12);
            } else {
                eVar.c(12, videoDetailPlayBean.getTotalDuration().longValue());
            }
            if (videoDetailPlayBean.getSubjectDurationSeconds() == null) {
                eVar.g(13);
            } else {
                eVar.c(13, videoDetailPlayBean.getSubjectDurationSeconds().longValue());
            }
            if (videoDetailPlayBean.getAverageHueLight() == null) {
                eVar.g(14);
            } else {
                eVar.j(14, videoDetailPlayBean.getAverageHueLight());
            }
            if (videoDetailPlayBean.getSubjectType() == null) {
                eVar.g(15);
            } else {
                eVar.c(15, (long) videoDetailPlayBean.getSubjectType().intValue());
            }
            eVar.c(16, videoDetailPlayBean.getHasDelete() ? 1 : 0);
            if (videoDetailPlayBean.getPlayMode() == null) {
                eVar.g(17);
            } else {
                eVar.j(17, videoDetailPlayBean.getPlayMode());
            }
            if (videoDetailPlayBean.getDownloadUrl() == null) {
                eVar.g(18);
            } else {
                eVar.j(18, videoDetailPlayBean.getDownloadUrl());
            }
            if (videoDetailPlayBean.getDownloadFilePath() == null) {
                eVar.g(19);
            } else {
                eVar.j(19, videoDetailPlayBean.getDownloadFilePath());
            }
            eVar.c(20, videoDetailPlayBean.getDownloadSize());
            String a11 = d1.this.f52392c.a(videoDetailPlayBean.getDubs());
            if (a11 == null) {
                eVar.g(21);
            } else {
                eVar.j(21, a11);
            }
            if (videoDetailPlayBean.getLastAdStartTimeStamp() == null) {
                eVar.g(22);
            } else {
                eVar.c(22, videoDetailPlayBean.getLastAdStartTimeStamp().longValue());
            }
            if (videoDetailPlayBean.getLastAdEndTimeStamp() == null) {
                eVar.g(23);
            } else {
                eVar.c(23, videoDetailPlayBean.getLastAdEndTimeStamp().longValue());
            }
            eVar.c(24, videoDetailPlayBean.getRewardPlayed() ? 1 : 0);
            eVar.c(25, videoDetailPlayBean.getRewardUnlock() ? 1 : 0);
            eVar.c(26, videoDetailPlayBean.getRewardFree() ? 1 : 0);
            if (videoDetailPlayBean.getOps() == null) {
                eVar.g(27);
            } else {
                eVar.j(27, videoDetailPlayBean.getOps());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `video_detail_play` WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, VideoDetailPlayBean videoDetailPlayBean) {
            if (videoDetailPlayBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, videoDetailPlayBean.getSubjectId());
            }
            eVar.c(2, (long) videoDetailPlayBean.getEp());
            eVar.c(3, (long) videoDetailPlayBean.getSe());
        }
    }

    /* compiled from: source */
    class c extends e {
        c() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `video_detail_play` SET `subjectId` = ?,`id` = ?,`ep` = ?,`se` = ?,`progress` = ?,`title` = ?,`coverUrl` = ?,`thumbnail` = ?,`videoUrl` = ?,`timeStamp` = ?,`subtitleSelectId` = ?,`totalDuration` = ?,`subjectDurationSeconds` = ?,`averageHueLight` = ?,`subjectType` = ?,`hasDelete` = ?,`playMode` = ?,`downloadUrl` = ?,`downloadFilePath` = ?,`downloadSize` = ?,`dubs` = ?,`lastAdStartTimeStamp` = ?,`lastAdEndTimeStamp` = ?,`rewardPlayed` = ?,`rewardUnlock` = ?,`rewardFree` = ?,`ops` = ? WHERE `subjectId` = ? AND `ep` = ? AND `se` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, VideoDetailPlayBean videoDetailPlayBean) {
            if (videoDetailPlayBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, videoDetailPlayBean.getSubjectId());
            }
            if (videoDetailPlayBean.getId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, videoDetailPlayBean.getId());
            }
            eVar.c(3, (long) videoDetailPlayBean.getEp());
            eVar.c(4, (long) videoDetailPlayBean.getSe());
            eVar.c(5, videoDetailPlayBean.getProgress());
            if (videoDetailPlayBean.getTitle() == null) {
                eVar.g(6);
            } else {
                eVar.j(6, videoDetailPlayBean.getTitle());
            }
            if (videoDetailPlayBean.getCoverUrl() == null) {
                eVar.g(7);
            } else {
                eVar.j(7, videoDetailPlayBean.getCoverUrl());
            }
            if (videoDetailPlayBean.getThumbnail() == null) {
                eVar.g(8);
            } else {
                eVar.j(8, videoDetailPlayBean.getThumbnail());
            }
            if (videoDetailPlayBean.getVideoUrl() == null) {
                eVar.g(9);
            } else {
                eVar.j(9, videoDetailPlayBean.getVideoUrl());
            }
            eVar.c(10, videoDetailPlayBean.getTimeStamp());
            if (videoDetailPlayBean.getSubtitleSelectId() == null) {
                eVar.g(11);
            } else {
                eVar.j(11, videoDetailPlayBean.getSubtitleSelectId());
            }
            if (videoDetailPlayBean.getTotalDuration() == null) {
                eVar.g(12);
            } else {
                eVar.c(12, videoDetailPlayBean.getTotalDuration().longValue());
            }
            if (videoDetailPlayBean.getSubjectDurationSeconds() == null) {
                eVar.g(13);
            } else {
                eVar.c(13, videoDetailPlayBean.getSubjectDurationSeconds().longValue());
            }
            if (videoDetailPlayBean.getAverageHueLight() == null) {
                eVar.g(14);
            } else {
                eVar.j(14, videoDetailPlayBean.getAverageHueLight());
            }
            if (videoDetailPlayBean.getSubjectType() == null) {
                eVar.g(15);
            } else {
                eVar.c(15, (long) videoDetailPlayBean.getSubjectType().intValue());
            }
            eVar.c(16, videoDetailPlayBean.getHasDelete() ? 1 : 0);
            if (videoDetailPlayBean.getPlayMode() == null) {
                eVar.g(17);
            } else {
                eVar.j(17, videoDetailPlayBean.getPlayMode());
            }
            if (videoDetailPlayBean.getDownloadUrl() == null) {
                eVar.g(18);
            } else {
                eVar.j(18, videoDetailPlayBean.getDownloadUrl());
            }
            if (videoDetailPlayBean.getDownloadFilePath() == null) {
                eVar.g(19);
            } else {
                eVar.j(19, videoDetailPlayBean.getDownloadFilePath());
            }
            eVar.c(20, videoDetailPlayBean.getDownloadSize());
            String a11 = d1.this.f52392c.a(videoDetailPlayBean.getDubs());
            if (a11 == null) {
                eVar.g(21);
            } else {
                eVar.j(21, a11);
            }
            if (videoDetailPlayBean.getLastAdStartTimeStamp() == null) {
                eVar.g(22);
            } else {
                eVar.c(22, videoDetailPlayBean.getLastAdStartTimeStamp().longValue());
            }
            if (videoDetailPlayBean.getLastAdEndTimeStamp() == null) {
                eVar.g(23);
            } else {
                eVar.c(23, videoDetailPlayBean.getLastAdEndTimeStamp().longValue());
            }
            eVar.c(24, videoDetailPlayBean.getRewardPlayed() ? 1 : 0);
            eVar.c(25, videoDetailPlayBean.getRewardUnlock() ? 1 : 0);
            eVar.c(26, videoDetailPlayBean.getRewardFree() ? 1 : 0);
            if (videoDetailPlayBean.getOps() == null) {
                eVar.g(27);
            } else {
                eVar.j(27, videoDetailPlayBean.getOps());
            }
            if (videoDetailPlayBean.getSubjectId() == null) {
                eVar.g(28);
            } else {
                eVar.j(28, videoDetailPlayBean.getSubjectId());
            }
            eVar.c(29, (long) videoDetailPlayBean.getEp());
            eVar.c(30, (long) videoDetailPlayBean.getSe());
        }
    }

    public d1(RoomDatabase roomDatabase) {
        this.f52390a = roomDatabase;
        this.f52391b = new a();
        this.f52393d = new b();
        this.f52394e = new c();
    }

    public static List E() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit F(VideoDetailPlayBean videoDetailPlayBean, z3.b bVar) {
        this.f52393d.c(bVar, videoDetailPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit G(z3.b bVar) {
        z3.e D0 = bVar.D0("DELETE FROM VIDEO_DETAIL_PLAY");
        try {
            D0.A0();
            return Unit.f74408a;
        } finally {
            D0.close();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v0, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v4, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r28v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ com.transsion.baselib.db.video.VideoDetailPlayBean H(java.lang.String r61, z3.b r62) {
        /*
            r60 = this;
            r0 = r61
            java.lang.String r1 = "SELECT * FROM VIDEO_DETAIL_PLAY WHERE subjectId = ? ORDER BY timeStamp DESC LIMIT 1"
            r2 = r62
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0016
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0019
        L_0x0011:
            r0 = move-exception
            r6 = r60
            goto L_0x028c
        L_0x0016:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0019:
            java.lang.String r0 = "subjectId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "id"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "ep"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "se"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "progress"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "title"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "coverUrl"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "thumbnail"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "videoUrl"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "timeStamp"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "subtitleSelectId"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "totalDuration"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "subjectDurationSeconds"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            java.lang.String r15 = "averageHueLight"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "subjectType"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r61 = r2
            java.lang.String r2 = "hasDelete"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r16 = r2
            java.lang.String r2 = "playMode"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r17 = r2
            java.lang.String r2 = "downloadUrl"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r18 = r2
            java.lang.String r2 = "downloadFilePath"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r19 = r2
            java.lang.String r2 = "downloadSize"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r20 = r2
            java.lang.String r2 = "dubs"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r21 = r2
            java.lang.String r2 = "lastAdStartTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r22 = r2
            java.lang.String r2 = "lastAdEndTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r23 = r2
            java.lang.String r2 = "rewardPlayed"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r24 = r2
            java.lang.String r2 = "rewardUnlock"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r25 = r2
            java.lang.String r2 = "rewardFree"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r26 = r2
            java.lang.String r2 = "ops"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            boolean r27 = r1.A0()     // Catch:{ all -> 0x0011 }
            r28 = 0
            if (r27 == 0) goto L_0x0286
            boolean r27 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r27 == 0) goto L_0x00e4
            r30 = r28
            goto L_0x00ea
        L_0x00e4:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r30 = r0
        L_0x00ea:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x00f3
            r31 = r28
            goto L_0x00f9
        L_0x00f3:
            java.lang.String r0 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r31 = r0
        L_0x00f9:
            long r3 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            long r3 = r1.getLong(r5)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            long r34 = r1.getLong(r6)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0110
            r36 = r28
            goto L_0x0116
        L_0x0110:
            java.lang.String r4 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r36 = r4
        L_0x0116:
            boolean r4 = r1.isNull(r8)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x011f
            r37 = r28
            goto L_0x0125
        L_0x011f:
            java.lang.String r4 = r1.n0(r8)     // Catch:{ all -> 0x0011 }
            r37 = r4
        L_0x0125:
            boolean r4 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x012e
            r38 = r28
            goto L_0x0134
        L_0x012e:
            java.lang.String r4 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r38 = r4
        L_0x0134:
            boolean r4 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x013d
            r39 = r28
            goto L_0x0143
        L_0x013d:
            java.lang.String r4 = r1.n0(r10)     // Catch:{ all -> 0x0011 }
            r39 = r4
        L_0x0143:
            long r40 = r1.getLong(r11)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0150
            r42 = r28
            goto L_0x0156
        L_0x0150:
            java.lang.String r4 = r1.n0(r12)     // Catch:{ all -> 0x0011 }
            r42 = r4
        L_0x0156:
            boolean r4 = r1.isNull(r13)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x015f
            r43 = r28
            goto L_0x0169
        L_0x015f:
            long r4 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r43 = r4
        L_0x0169:
            boolean r4 = r1.isNull(r14)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0172
            r44 = r28
            goto L_0x017c
        L_0x0172:
            long r4 = r1.getLong(r14)     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r44 = r4
        L_0x017c:
            boolean r4 = r1.isNull(r15)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0187
            r4 = r61
            r45 = r28
            goto L_0x018f
        L_0x0187:
            java.lang.String r4 = r1.n0(r15)     // Catch:{ all -> 0x0011 }
            r45 = r4
            r4 = r61
        L_0x018f:
            boolean r5 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x019a
            r4 = r16
            r46 = r28
            goto L_0x01a7
        L_0x019a:
            long r4 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r4 = (int) r4     // Catch:{ all -> 0x0011 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r46 = r4
            r4 = r16
        L_0x01a7:
            long r4 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r4 = (int) r4     // Catch:{ all -> 0x0011 }
            r5 = 0
            if (r4 == 0) goto L_0x01b4
            r4 = r17
            r47 = 1
            goto L_0x01b8
        L_0x01b4:
            r47 = r5
            r4 = r17
        L_0x01b8:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01c3
            r4 = r18
            r48 = r28
            goto L_0x01cb
        L_0x01c3:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r48 = r4
            r4 = r18
        L_0x01cb:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01d6
            r4 = r19
            r49 = r28
            goto L_0x01de
        L_0x01d6:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r49 = r4
            r4 = r19
        L_0x01de:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01e9
            r4 = r20
            r50 = r28
            goto L_0x01f1
        L_0x01e9:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r50 = r4
            r4 = r20
        L_0x01f1:
            long r51 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            r4 = r21
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x0202
            r6 = r60
            r4 = r28
            goto L_0x0208
        L_0x0202:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r6 = r60
        L_0x0208:
            ij.b r7 = r6.f52392c     // Catch:{ all -> 0x0284 }
            java.util.ArrayList r53 = r7.b(r4)     // Catch:{ all -> 0x0284 }
            r4 = r22
            boolean r7 = r1.isNull(r4)     // Catch:{ all -> 0x0284 }
            if (r7 == 0) goto L_0x021b
            r4 = r23
            r54 = r28
            goto L_0x0227
        L_0x021b:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0284 }
            r54 = r4
            r4 = r23
        L_0x0227:
            boolean r7 = r1.isNull(r4)     // Catch:{ all -> 0x0284 }
            if (r7 == 0) goto L_0x0232
            r4 = r24
            r55 = r28
            goto L_0x023e
        L_0x0232:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0284 }
            r55 = r4
            r4 = r24
        L_0x023e:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            int r4 = (int) r7     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x024a
            r4 = r25
            r56 = 1
            goto L_0x024e
        L_0x024a:
            r56 = r5
            r4 = r25
        L_0x024e:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            int r4 = (int) r7     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x025a
            r4 = r26
            r57 = 1
            goto L_0x025e
        L_0x025a:
            r57 = r5
            r4 = r26
        L_0x025e:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            int r4 = (int) r7     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x0268
            r58 = 1
            goto L_0x026a
        L_0x0268:
            r58 = r5
        L_0x026a:
            boolean r4 = r1.isNull(r2)     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x0273
        L_0x0270:
            r59 = r28
            goto L_0x0278
        L_0x0273:
            java.lang.String r28 = r1.n0(r2)     // Catch:{ all -> 0x0284 }
            goto L_0x0270
        L_0x0278:
            com.transsion.baselib.db.video.VideoDetailPlayBean r28 = new com.transsion.baselib.db.video.VideoDetailPlayBean     // Catch:{ all -> 0x0284 }
            r29 = r28
            r32 = r0
            r33 = r3
            r29.<init>(r30, r31, r32, r33, r34, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r53, r54, r55, r56, r57, r58, r59)     // Catch:{ all -> 0x0284 }
            goto L_0x0288
        L_0x0284:
            r0 = move-exception
            goto L_0x028c
        L_0x0286:
            r6 = r60
        L_0x0288:
            r1.close()
            return r28
        L_0x028c:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.d1.H(java.lang.String, z3.b):com.transsion.baselib.db.video.VideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v0, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v3, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r57v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v4, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r26v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ com.transsion.baselib.db.video.VideoDetailPlayBean I(int r59, int r60, java.lang.String r61, z3.b r62) {
        /*
            r58 = this;
            r0 = r61
            java.lang.String r1 = "SELECT * FROM VIDEO_DETAIL_PLAY WHERE se = ? AND ep = ? AND subjectId = ? ORDER BY timeStamp DESC LIMIT 1"
            r2 = r62
            z3.e r1 = r2.D0(r1)
            r2 = r59
            long r2 = (long) r2
            r4 = 1
            r1.c(r4, r2)     // Catch:{ all -> 0x001f }
            r2 = 2
            r3 = r60
            long r5 = (long) r3     // Catch:{ all -> 0x001f }
            r1.c(r2, r5)     // Catch:{ all -> 0x001f }
            r2 = 3
            if (r0 != 0) goto L_0x0024
            r1.g(r2)     // Catch:{ all -> 0x001f }
            goto L_0x0027
        L_0x001f:
            r0 = move-exception
            r6 = r58
            goto L_0x029a
        L_0x0024:
            r1.j(r2, r0)     // Catch:{ all -> 0x001f }
        L_0x0027:
            java.lang.String r0 = "subjectId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x001f }
            java.lang.String r2 = "id"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x001f }
            java.lang.String r3 = "ep"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x001f }
            java.lang.String r5 = "se"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x001f }
            java.lang.String r6 = "progress"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x001f }
            java.lang.String r7 = "title"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x001f }
            java.lang.String r8 = "coverUrl"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x001f }
            java.lang.String r9 = "thumbnail"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x001f }
            java.lang.String r10 = "videoUrl"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x001f }
            java.lang.String r11 = "timeStamp"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x001f }
            java.lang.String r12 = "subtitleSelectId"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x001f }
            java.lang.String r13 = "totalDuration"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x001f }
            java.lang.String r14 = "subjectDurationSeconds"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x001f }
            java.lang.String r15 = "averageHueLight"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x001f }
            java.lang.String r4 = "subjectType"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r60 = r4
            java.lang.String r4 = "hasDelete"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r61 = r4
            java.lang.String r4 = "playMode"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r62 = r4
            java.lang.String r4 = "downloadUrl"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r16 = r4
            java.lang.String r4 = "downloadFilePath"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r17 = r4
            java.lang.String r4 = "downloadSize"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r18 = r4
            java.lang.String r4 = "dubs"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r19 = r4
            java.lang.String r4 = "lastAdStartTimeStamp"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r20 = r4
            java.lang.String r4 = "lastAdEndTimeStamp"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r21 = r4
            java.lang.String r4 = "rewardPlayed"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r22 = r4
            java.lang.String r4 = "rewardUnlock"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r23 = r4
            java.lang.String r4 = "rewardFree"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            r24 = r4
            java.lang.String r4 = "ops"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x001f }
            boolean r25 = r1.A0()     // Catch:{ all -> 0x001f }
            r26 = 0
            if (r25 == 0) goto L_0x0294
            boolean r25 = r1.isNull(r0)     // Catch:{ all -> 0x001f }
            if (r25 == 0) goto L_0x00f2
            r28 = r26
            goto L_0x00f8
        L_0x00f2:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x001f }
            r28 = r0
        L_0x00f8:
            boolean r0 = r1.isNull(r2)     // Catch:{ all -> 0x001f }
            if (r0 == 0) goto L_0x0101
            r29 = r26
            goto L_0x0107
        L_0x0101:
            java.lang.String r0 = r1.n0(r2)     // Catch:{ all -> 0x001f }
            r29 = r0
        L_0x0107:
            long r2 = r1.getLong(r3)     // Catch:{ all -> 0x001f }
            int r0 = (int) r2     // Catch:{ all -> 0x001f }
            long r2 = r1.getLong(r5)     // Catch:{ all -> 0x001f }
            int r2 = (int) r2     // Catch:{ all -> 0x001f }
            long r32 = r1.getLong(r6)     // Catch:{ all -> 0x001f }
            boolean r3 = r1.isNull(r7)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x011e
            r34 = r26
            goto L_0x0124
        L_0x011e:
            java.lang.String r3 = r1.n0(r7)     // Catch:{ all -> 0x001f }
            r34 = r3
        L_0x0124:
            boolean r3 = r1.isNull(r8)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x012d
            r35 = r26
            goto L_0x0133
        L_0x012d:
            java.lang.String r3 = r1.n0(r8)     // Catch:{ all -> 0x001f }
            r35 = r3
        L_0x0133:
            boolean r3 = r1.isNull(r9)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x013c
            r36 = r26
            goto L_0x0142
        L_0x013c:
            java.lang.String r3 = r1.n0(r9)     // Catch:{ all -> 0x001f }
            r36 = r3
        L_0x0142:
            boolean r3 = r1.isNull(r10)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x014b
            r37 = r26
            goto L_0x0151
        L_0x014b:
            java.lang.String r3 = r1.n0(r10)     // Catch:{ all -> 0x001f }
            r37 = r3
        L_0x0151:
            long r38 = r1.getLong(r11)     // Catch:{ all -> 0x001f }
            boolean r3 = r1.isNull(r12)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x015e
            r40 = r26
            goto L_0x0164
        L_0x015e:
            java.lang.String r3 = r1.n0(r12)     // Catch:{ all -> 0x001f }
            r40 = r3
        L_0x0164:
            boolean r3 = r1.isNull(r13)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x016d
            r41 = r26
            goto L_0x0177
        L_0x016d:
            long r5 = r1.getLong(r13)     // Catch:{ all -> 0x001f }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x001f }
            r41 = r3
        L_0x0177:
            boolean r3 = r1.isNull(r14)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x0180
            r42 = r26
            goto L_0x018a
        L_0x0180:
            long r5 = r1.getLong(r14)     // Catch:{ all -> 0x001f }
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x001f }
            r42 = r3
        L_0x018a:
            boolean r3 = r1.isNull(r15)     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x0195
            r3 = r60
            r43 = r26
            goto L_0x019d
        L_0x0195:
            java.lang.String r3 = r1.n0(r15)     // Catch:{ all -> 0x001f }
            r43 = r3
            r3 = r60
        L_0x019d:
            boolean r5 = r1.isNull(r3)     // Catch:{ all -> 0x001f }
            if (r5 == 0) goto L_0x01a8
            r3 = r61
            r44 = r26
            goto L_0x01b5
        L_0x01a8:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x001f }
            int r3 = (int) r5     // Catch:{ all -> 0x001f }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x001f }
            r44 = r3
            r3 = r61
        L_0x01b5:
            long r5 = r1.getLong(r3)     // Catch:{ all -> 0x001f }
            int r3 = (int) r5     // Catch:{ all -> 0x001f }
            r5 = 0
            if (r3 == 0) goto L_0x01c2
            r3 = r62
            r45 = 1
            goto L_0x01c6
        L_0x01c2:
            r3 = r62
            r45 = r5
        L_0x01c6:
            boolean r6 = r1.isNull(r3)     // Catch:{ all -> 0x001f }
            if (r6 == 0) goto L_0x01d1
            r3 = r16
            r46 = r26
            goto L_0x01d9
        L_0x01d1:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x001f }
            r46 = r3
            r3 = r16
        L_0x01d9:
            boolean r6 = r1.isNull(r3)     // Catch:{ all -> 0x001f }
            if (r6 == 0) goto L_0x01e4
            r3 = r17
            r47 = r26
            goto L_0x01ec
        L_0x01e4:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x001f }
            r47 = r3
            r3 = r17
        L_0x01ec:
            boolean r6 = r1.isNull(r3)     // Catch:{ all -> 0x001f }
            if (r6 == 0) goto L_0x01f7
            r3 = r18
            r48 = r26
            goto L_0x01ff
        L_0x01f7:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x001f }
            r48 = r3
            r3 = r18
        L_0x01ff:
            long r49 = r1.getLong(r3)     // Catch:{ all -> 0x001f }
            r3 = r19
            boolean r6 = r1.isNull(r3)     // Catch:{ all -> 0x001f }
            if (r6 == 0) goto L_0x0210
            r6 = r58
            r3 = r26
            goto L_0x0216
        L_0x0210:
            java.lang.String r3 = r1.n0(r3)     // Catch:{ all -> 0x001f }
            r6 = r58
        L_0x0216:
            ij.b r7 = r6.f52392c     // Catch:{ all -> 0x0292 }
            java.util.ArrayList r51 = r7.b(r3)     // Catch:{ all -> 0x0292 }
            r3 = r20
            boolean r7 = r1.isNull(r3)     // Catch:{ all -> 0x0292 }
            if (r7 == 0) goto L_0x0229
            r3 = r21
            r52 = r26
            goto L_0x0235
        L_0x0229:
            long r7 = r1.getLong(r3)     // Catch:{ all -> 0x0292 }
            java.lang.Long r3 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0292 }
            r52 = r3
            r3 = r21
        L_0x0235:
            boolean r7 = r1.isNull(r3)     // Catch:{ all -> 0x0292 }
            if (r7 == 0) goto L_0x0240
            r3 = r22
            r53 = r26
            goto L_0x024c
        L_0x0240:
            long r7 = r1.getLong(r3)     // Catch:{ all -> 0x0292 }
            java.lang.Long r3 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0292 }
            r53 = r3
            r3 = r22
        L_0x024c:
            long r7 = r1.getLong(r3)     // Catch:{ all -> 0x0292 }
            int r3 = (int) r7     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x0258
            r3 = r23
            r54 = 1
            goto L_0x025c
        L_0x0258:
            r54 = r5
            r3 = r23
        L_0x025c:
            long r7 = r1.getLong(r3)     // Catch:{ all -> 0x0292 }
            int r3 = (int) r7     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x0268
            r3 = r24
            r55 = 1
            goto L_0x026c
        L_0x0268:
            r55 = r5
            r3 = r24
        L_0x026c:
            long r7 = r1.getLong(r3)     // Catch:{ all -> 0x0292 }
            int r3 = (int) r7     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x0276
            r56 = 1
            goto L_0x0278
        L_0x0276:
            r56 = r5
        L_0x0278:
            boolean r3 = r1.isNull(r4)     // Catch:{ all -> 0x0292 }
            if (r3 == 0) goto L_0x0281
        L_0x027e:
            r57 = r26
            goto L_0x0286
        L_0x0281:
            java.lang.String r26 = r1.n0(r4)     // Catch:{ all -> 0x0292 }
            goto L_0x027e
        L_0x0286:
            com.transsion.baselib.db.video.VideoDetailPlayBean r26 = new com.transsion.baselib.db.video.VideoDetailPlayBean     // Catch:{ all -> 0x0292 }
            r27 = r26
            r30 = r0
            r31 = r2
            r27.<init>(r28, r29, r30, r31, r32, r34, r35, r36, r37, r38, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r51, r52, r53, r54, r55, r56, r57)     // Catch:{ all -> 0x0292 }
            goto L_0x0296
        L_0x0292:
            r0 = move-exception
            goto L_0x029a
        L_0x0294:
            r6 = r58
        L_0x0296:
            r1.close()
            return r26
        L_0x029a:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.d1.I(int, int, java.lang.String, z3.b):com.transsion.baselib.db.video.VideoDetailPlayBean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v0, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v3, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r57v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v4, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r27v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r26v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ com.transsion.baselib.db.video.VideoDetailPlayBean J(java.lang.String r59, int r60, int r61, z3.b r62) {
        /*
            r58 = this;
            r0 = r59
            java.lang.String r1 = "SELECT * FROM VIDEO_DETAIL_PLAY WHERE subjectId = ? AND se = ? AND ep = ?"
            r2 = r62
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0016
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0019
        L_0x0011:
            r0 = move-exception
            r6 = r58
            goto L_0x029a
        L_0x0016:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0019:
            r0 = 2
            r3 = r60
            long r3 = (long) r3     // Catch:{ all -> 0x0011 }
            r1.c(r0, r3)     // Catch:{ all -> 0x0011 }
            r0 = 3
            r3 = r61
            long r3 = (long) r3     // Catch:{ all -> 0x0011 }
            r1.c(r0, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r0 = "subjectId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "id"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "ep"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "se"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "progress"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "title"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "coverUrl"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "thumbnail"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "videoUrl"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "timeStamp"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "subtitleSelectId"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "totalDuration"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "subjectDurationSeconds"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            java.lang.String r15 = "averageHueLight"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "subjectType"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r59 = r2
            java.lang.String r2 = "hasDelete"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r60 = r2
            java.lang.String r2 = "playMode"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r61 = r2
            java.lang.String r2 = "downloadUrl"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r16 = r2
            java.lang.String r2 = "downloadFilePath"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r17 = r2
            java.lang.String r2 = "downloadSize"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r18 = r2
            java.lang.String r2 = "dubs"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r19 = r2
            java.lang.String r2 = "lastAdStartTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r20 = r2
            java.lang.String r2 = "lastAdEndTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r21 = r2
            java.lang.String r2 = "rewardPlayed"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r22 = r2
            java.lang.String r2 = "rewardUnlock"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r23 = r2
            java.lang.String r2 = "rewardFree"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r24 = r2
            java.lang.String r2 = "ops"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            boolean r25 = r1.A0()     // Catch:{ all -> 0x0011 }
            r26 = 0
            if (r25 == 0) goto L_0x0294
            boolean r25 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r25 == 0) goto L_0x00f2
            r28 = r26
            goto L_0x00f8
        L_0x00f2:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r28 = r0
        L_0x00f8:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0101
            r29 = r26
            goto L_0x0107
        L_0x0101:
            java.lang.String r0 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r29 = r0
        L_0x0107:
            long r3 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            long r3 = r1.getLong(r5)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            long r32 = r1.getLong(r6)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x011e
            r34 = r26
            goto L_0x0124
        L_0x011e:
            java.lang.String r4 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r34 = r4
        L_0x0124:
            boolean r4 = r1.isNull(r8)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x012d
            r35 = r26
            goto L_0x0133
        L_0x012d:
            java.lang.String r4 = r1.n0(r8)     // Catch:{ all -> 0x0011 }
            r35 = r4
        L_0x0133:
            boolean r4 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x013c
            r36 = r26
            goto L_0x0142
        L_0x013c:
            java.lang.String r4 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r36 = r4
        L_0x0142:
            boolean r4 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x014b
            r37 = r26
            goto L_0x0151
        L_0x014b:
            java.lang.String r4 = r1.n0(r10)     // Catch:{ all -> 0x0011 }
            r37 = r4
        L_0x0151:
            long r38 = r1.getLong(r11)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x015e
            r40 = r26
            goto L_0x0164
        L_0x015e:
            java.lang.String r4 = r1.n0(r12)     // Catch:{ all -> 0x0011 }
            r40 = r4
        L_0x0164:
            boolean r4 = r1.isNull(r13)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x016d
            r41 = r26
            goto L_0x0177
        L_0x016d:
            long r4 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r41 = r4
        L_0x0177:
            boolean r4 = r1.isNull(r14)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0180
            r42 = r26
            goto L_0x018a
        L_0x0180:
            long r4 = r1.getLong(r14)     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r42 = r4
        L_0x018a:
            boolean r4 = r1.isNull(r15)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0195
            r4 = r59
            r43 = r26
            goto L_0x019d
        L_0x0195:
            java.lang.String r4 = r1.n0(r15)     // Catch:{ all -> 0x0011 }
            r43 = r4
            r4 = r59
        L_0x019d:
            boolean r5 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x01a8
            r4 = r60
            r44 = r26
            goto L_0x01b5
        L_0x01a8:
            long r4 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r4 = (int) r4     // Catch:{ all -> 0x0011 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r44 = r4
            r4 = r60
        L_0x01b5:
            long r4 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r4 = (int) r4     // Catch:{ all -> 0x0011 }
            r5 = 0
            if (r4 == 0) goto L_0x01c2
            r4 = r61
            r45 = 1
            goto L_0x01c6
        L_0x01c2:
            r4 = r61
            r45 = r5
        L_0x01c6:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01d1
            r4 = r16
            r46 = r26
            goto L_0x01d9
        L_0x01d1:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r46 = r4
            r4 = r16
        L_0x01d9:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01e4
            r4 = r17
            r47 = r26
            goto L_0x01ec
        L_0x01e4:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r47 = r4
            r4 = r17
        L_0x01ec:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01f7
            r4 = r18
            r48 = r26
            goto L_0x01ff
        L_0x01f7:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r48 = r4
            r4 = r18
        L_0x01ff:
            long r49 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            r4 = r19
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x0210
            r6 = r58
            r4 = r26
            goto L_0x0216
        L_0x0210:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r6 = r58
        L_0x0216:
            ij.b r7 = r6.f52392c     // Catch:{ all -> 0x0292 }
            java.util.ArrayList r51 = r7.b(r4)     // Catch:{ all -> 0x0292 }
            r4 = r20
            boolean r7 = r1.isNull(r4)     // Catch:{ all -> 0x0292 }
            if (r7 == 0) goto L_0x0229
            r4 = r21
            r52 = r26
            goto L_0x0235
        L_0x0229:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0292 }
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0292 }
            r52 = r4
            r4 = r21
        L_0x0235:
            boolean r7 = r1.isNull(r4)     // Catch:{ all -> 0x0292 }
            if (r7 == 0) goto L_0x0240
            r4 = r22
            r53 = r26
            goto L_0x024c
        L_0x0240:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0292 }
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0292 }
            r53 = r4
            r4 = r22
        L_0x024c:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0292 }
            int r4 = (int) r7     // Catch:{ all -> 0x0292 }
            if (r4 == 0) goto L_0x0258
            r4 = r23
            r54 = 1
            goto L_0x025c
        L_0x0258:
            r54 = r5
            r4 = r23
        L_0x025c:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0292 }
            int r4 = (int) r7     // Catch:{ all -> 0x0292 }
            if (r4 == 0) goto L_0x0268
            r4 = r24
            r55 = 1
            goto L_0x026c
        L_0x0268:
            r55 = r5
            r4 = r24
        L_0x026c:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0292 }
            int r4 = (int) r7     // Catch:{ all -> 0x0292 }
            if (r4 == 0) goto L_0x0276
            r56 = 1
            goto L_0x0278
        L_0x0276:
            r56 = r5
        L_0x0278:
            boolean r4 = r1.isNull(r2)     // Catch:{ all -> 0x0292 }
            if (r4 == 0) goto L_0x0281
        L_0x027e:
            r57 = r26
            goto L_0x0286
        L_0x0281:
            java.lang.String r26 = r1.n0(r2)     // Catch:{ all -> 0x0292 }
            goto L_0x027e
        L_0x0286:
            com.transsion.baselib.db.video.VideoDetailPlayBean r26 = new com.transsion.baselib.db.video.VideoDetailPlayBean     // Catch:{ all -> 0x0292 }
            r27 = r26
            r30 = r0
            r31 = r3
            r27.<init>(r28, r29, r30, r31, r32, r34, r35, r36, r37, r38, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r51, r52, r53, r54, r55, r56, r57)     // Catch:{ all -> 0x0292 }
            goto L_0x0296
        L_0x0292:
            r0 = move-exception
            goto L_0x029a
        L_0x0294:
            r6 = r58
        L_0x0296:
            r1.close()
            return r26
        L_0x029a:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.d1.J(java.lang.String, int, int, z3.b):com.transsion.baselib.db.video.VideoDetailPlayBean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List K(String str, z3.b bVar) {
        String str2;
        ArrayList arrayList;
        String str3;
        int i11;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Long l11;
        Long l12;
        String str9;
        int i12;
        int i13;
        int i14;
        Integer valueOf;
        int i15;
        boolean z10;
        int i16;
        String str10;
        int i17;
        String str11;
        int i18;
        int i19;
        String str12;
        int i20;
        int i21;
        int i22;
        String n02;
        int i23;
        Long l13;
        int i24;
        Long l14;
        int i25;
        boolean z11;
        int i26;
        boolean z12;
        int i27;
        boolean z13;
        int i28;
        String str13 = str;
        z3.e D0 = bVar.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE subjectId = ? ORDER BY timeStamp DESC");
        if (str13 == null) {
            try {
                D0.g(1);
            } catch (Throwable th2) {
                D0.close();
                throw th2;
            }
        } else {
            D0.j(1, str13);
        }
        int d11 = k.d(D0, "subjectId");
        int d12 = k.d(D0, "id");
        int d13 = k.d(D0, "ep");
        int d14 = k.d(D0, "se");
        int d15 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
        int d16 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
        int d17 = k.d(D0, "coverUrl");
        int d18 = k.d(D0, "thumbnail");
        int d19 = k.d(D0, "videoUrl");
        int d20 = k.d(D0, "timeStamp");
        int d21 = k.d(D0, "subtitleSelectId");
        int d22 = k.d(D0, "totalDuration");
        int d23 = k.d(D0, "subjectDurationSeconds");
        int d24 = k.d(D0, "averageHueLight");
        int d25 = k.d(D0, "subjectType");
        int d26 = k.d(D0, "hasDelete");
        int d27 = k.d(D0, "playMode");
        int d28 = k.d(D0, "downloadUrl");
        int d29 = k.d(D0, "downloadFilePath");
        int d30 = k.d(D0, "downloadSize");
        int d31 = k.d(D0, "dubs");
        int d32 = k.d(D0, "lastAdStartTimeStamp");
        int d33 = k.d(D0, "lastAdEndTimeStamp");
        int d34 = k.d(D0, "rewardPlayed");
        int d35 = k.d(D0, "rewardUnlock");
        int d36 = k.d(D0, "rewardFree");
        int d37 = k.d(D0, "ops");
        ArrayList arrayList2 = new ArrayList();
        while (D0.A0()) {
            String str14 = null;
            if (D0.isNull(d11)) {
                str2 = null;
            } else {
                str2 = D0.n0(d11);
            }
            if (D0.isNull(d12)) {
                arrayList = arrayList2;
                i11 = d12;
                str3 = null;
            } else {
                arrayList = arrayList2;
                str3 = D0.n0(d12);
                i11 = d12;
            }
            int i29 = (int) D0.getLong(d13);
            int i30 = d13;
            int i31 = (int) D0.getLong(d14);
            long j11 = D0.getLong(d15);
            if (D0.isNull(d16)) {
                str4 = null;
            } else {
                str4 = D0.n0(d16);
            }
            if (D0.isNull(d17)) {
                str5 = null;
            } else {
                str5 = D0.n0(d17);
            }
            if (D0.isNull(d18)) {
                str6 = null;
            } else {
                str6 = D0.n0(d18);
            }
            if (D0.isNull(d19)) {
                str7 = null;
            } else {
                str7 = D0.n0(d19);
            }
            long j12 = D0.getLong(d20);
            if (D0.isNull(d21)) {
                str8 = null;
            } else {
                str8 = D0.n0(d21);
            }
            if (D0.isNull(d22)) {
                l11 = null;
            } else {
                l11 = Long.valueOf(D0.getLong(d22));
            }
            if (D0.isNull(d23)) {
                l12 = null;
            } else {
                l12 = Long.valueOf(D0.getLong(d23));
            }
            if (D0.isNull(d24)) {
                i12 = d25;
                str9 = null;
            } else {
                str9 = D0.n0(d24);
                i12 = d25;
            }
            if (D0.isNull(i12)) {
                i13 = d14;
                i14 = d15;
                i15 = d26;
                valueOf = null;
            } else {
                i13 = d14;
                i14 = d15;
                valueOf = Integer.valueOf((int) D0.getLong(i12));
                i15 = d26;
            }
            int i32 = d16;
            if (((int) D0.getLong(i15)) != 0) {
                i16 = d27;
                z10 = true;
            } else {
                i16 = d27;
                z10 = false;
            }
            if (D0.isNull(i16)) {
                i17 = d28;
                str10 = null;
            } else {
                str10 = D0.n0(i16);
                i17 = d28;
            }
            if (D0.isNull(i17)) {
                i18 = d11;
                i19 = d29;
                str11 = null;
            } else {
                str11 = D0.n0(i17);
                i18 = d11;
                i19 = d29;
            }
            if (D0.isNull(i19)) {
                d29 = i19;
                i20 = d30;
                str12 = null;
            } else {
                str12 = D0.n0(i19);
                d29 = i19;
                i20 = d30;
            }
            long j13 = D0.getLong(i20);
            d30 = i20;
            int i33 = d31;
            if (D0.isNull(i33)) {
                i21 = i33;
                i23 = i12;
                i22 = i15;
                n02 = null;
            } else {
                i21 = i33;
                i22 = i15;
                n02 = D0.n0(i33);
                i23 = i12;
            }
            ArrayList b11 = this.f52392c.b(n02);
            int i34 = d32;
            if (D0.isNull(i34)) {
                i24 = d33;
                l13 = null;
            } else {
                l13 = Long.valueOf(D0.getLong(i34));
                i24 = d33;
            }
            if (D0.isNull(i24)) {
                d32 = i34;
                d33 = i24;
                i25 = d34;
                l14 = null;
            } else {
                d33 = i24;
                l14 = Long.valueOf(D0.getLong(i24));
                d32 = i34;
                i25 = d34;
            }
            int i35 = i16;
            if (((int) D0.getLong(i25)) != 0) {
                i26 = d35;
                z11 = true;
            } else {
                i26 = d35;
                z11 = false;
            }
            int i36 = i17;
            if (((int) D0.getLong(i26)) != 0) {
                i27 = d36;
                z12 = true;
            } else {
                i27 = d36;
                z12 = false;
            }
            if (((int) D0.getLong(i27)) != 0) {
                i28 = d37;
                z13 = true;
            } else {
                i28 = d37;
                z13 = false;
            }
            if (!D0.isNull(i28)) {
                str14 = D0.n0(i28);
            }
            arrayList2 = arrayList;
            arrayList2.add(new VideoDetailPlayBean(str2, str3, i29, i31, j11, str4, str5, str6, str7, j12, str8, l11, l12, str9, valueOf, z10, str10, str11, str12, j13, b11, l13, l14, z11, z12, z13, str14));
            d36 = i27;
            d37 = i28;
            d16 = i32;
            d27 = i35;
            d12 = i11;
            d15 = i14;
            d26 = i22;
            d14 = i13;
            d34 = i25;
            d11 = i18;
            d25 = i23;
            d28 = i36;
            d31 = i21;
            d35 = i26;
            d13 = i30;
        }
        D0.close();
        return arrayList2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v0, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r59v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v4, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v1, resolved type: com.transsion.baselib.db.video.VideoDetailPlayBean} */
    /* JADX WARNING: type inference failed for: r28v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ com.transsion.baselib.db.video.VideoDetailPlayBean L(java.lang.String r61, z3.b r62) {
        /*
            r60 = this;
            r0 = r61
            java.lang.String r1 = "SELECT * FROM VIDEO_DETAIL_PLAY WHERE dubs LIKE '%' || ? || '%' ORDER BY timeStamp DESC LIMIT 1"
            r2 = r62
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0016
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0019
        L_0x0011:
            r0 = move-exception
            r6 = r60
            goto L_0x028c
        L_0x0016:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0019:
            java.lang.String r0 = "subjectId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "id"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "ep"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "se"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "progress"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "title"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "coverUrl"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "thumbnail"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "videoUrl"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "timeStamp"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "subtitleSelectId"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "totalDuration"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "subjectDurationSeconds"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            java.lang.String r15 = "averageHueLight"
            int r15 = androidx.room.util.k.d(r1, r15)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "subjectType"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r61 = r2
            java.lang.String r2 = "hasDelete"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r16 = r2
            java.lang.String r2 = "playMode"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r17 = r2
            java.lang.String r2 = "downloadUrl"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r18 = r2
            java.lang.String r2 = "downloadFilePath"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r19 = r2
            java.lang.String r2 = "downloadSize"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r20 = r2
            java.lang.String r2 = "dubs"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r21 = r2
            java.lang.String r2 = "lastAdStartTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r22 = r2
            java.lang.String r2 = "lastAdEndTimeStamp"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r23 = r2
            java.lang.String r2 = "rewardPlayed"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r24 = r2
            java.lang.String r2 = "rewardUnlock"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r25 = r2
            java.lang.String r2 = "rewardFree"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            r26 = r2
            java.lang.String r2 = "ops"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            boolean r27 = r1.A0()     // Catch:{ all -> 0x0011 }
            r28 = 0
            if (r27 == 0) goto L_0x0286
            boolean r27 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r27 == 0) goto L_0x00e4
            r30 = r28
            goto L_0x00ea
        L_0x00e4:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r30 = r0
        L_0x00ea:
            boolean r0 = r1.isNull(r3)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x00f3
            r31 = r28
            goto L_0x00f9
        L_0x00f3:
            java.lang.String r0 = r1.n0(r3)     // Catch:{ all -> 0x0011 }
            r31 = r0
        L_0x00f9:
            long r3 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r3     // Catch:{ all -> 0x0011 }
            long r3 = r1.getLong(r5)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            long r34 = r1.getLong(r6)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0110
            r36 = r28
            goto L_0x0116
        L_0x0110:
            java.lang.String r4 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r36 = r4
        L_0x0116:
            boolean r4 = r1.isNull(r8)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x011f
            r37 = r28
            goto L_0x0125
        L_0x011f:
            java.lang.String r4 = r1.n0(r8)     // Catch:{ all -> 0x0011 }
            r37 = r4
        L_0x0125:
            boolean r4 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x012e
            r38 = r28
            goto L_0x0134
        L_0x012e:
            java.lang.String r4 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r38 = r4
        L_0x0134:
            boolean r4 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x013d
            r39 = r28
            goto L_0x0143
        L_0x013d:
            java.lang.String r4 = r1.n0(r10)     // Catch:{ all -> 0x0011 }
            r39 = r4
        L_0x0143:
            long r40 = r1.getLong(r11)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0150
            r42 = r28
            goto L_0x0156
        L_0x0150:
            java.lang.String r4 = r1.n0(r12)     // Catch:{ all -> 0x0011 }
            r42 = r4
        L_0x0156:
            boolean r4 = r1.isNull(r13)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x015f
            r43 = r28
            goto L_0x0169
        L_0x015f:
            long r4 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r43 = r4
        L_0x0169:
            boolean r4 = r1.isNull(r14)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0172
            r44 = r28
            goto L_0x017c
        L_0x0172:
            long r4 = r1.getLong(r14)     // Catch:{ all -> 0x0011 }
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r44 = r4
        L_0x017c:
            boolean r4 = r1.isNull(r15)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x0187
            r4 = r61
            r45 = r28
            goto L_0x018f
        L_0x0187:
            java.lang.String r4 = r1.n0(r15)     // Catch:{ all -> 0x0011 }
            r45 = r4
            r4 = r61
        L_0x018f:
            boolean r5 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r5 == 0) goto L_0x019a
            r4 = r16
            r46 = r28
            goto L_0x01a7
        L_0x019a:
            long r4 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r4 = (int) r4     // Catch:{ all -> 0x0011 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0011 }
            r46 = r4
            r4 = r16
        L_0x01a7:
            long r4 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r4 = (int) r4     // Catch:{ all -> 0x0011 }
            r5 = 0
            if (r4 == 0) goto L_0x01b4
            r4 = r17
            r47 = 1
            goto L_0x01b8
        L_0x01b4:
            r47 = r5
            r4 = r17
        L_0x01b8:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01c3
            r4 = r18
            r48 = r28
            goto L_0x01cb
        L_0x01c3:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r48 = r4
            r4 = r18
        L_0x01cb:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01d6
            r4 = r19
            r49 = r28
            goto L_0x01de
        L_0x01d6:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r49 = r4
            r4 = r19
        L_0x01de:
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x01e9
            r4 = r20
            r50 = r28
            goto L_0x01f1
        L_0x01e9:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r50 = r4
            r4 = r20
        L_0x01f1:
            long r51 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            r4 = r21
            boolean r6 = r1.isNull(r4)     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x0202
            r6 = r60
            r4 = r28
            goto L_0x0208
        L_0x0202:
            java.lang.String r4 = r1.n0(r4)     // Catch:{ all -> 0x0011 }
            r6 = r60
        L_0x0208:
            ij.b r7 = r6.f52392c     // Catch:{ all -> 0x0284 }
            java.util.ArrayList r53 = r7.b(r4)     // Catch:{ all -> 0x0284 }
            r4 = r22
            boolean r7 = r1.isNull(r4)     // Catch:{ all -> 0x0284 }
            if (r7 == 0) goto L_0x021b
            r4 = r23
            r54 = r28
            goto L_0x0227
        L_0x021b:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0284 }
            r54 = r4
            r4 = r23
        L_0x0227:
            boolean r7 = r1.isNull(r4)     // Catch:{ all -> 0x0284 }
            if (r7 == 0) goto L_0x0232
            r4 = r24
            r55 = r28
            goto L_0x023e
        L_0x0232:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            java.lang.Long r4 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x0284 }
            r55 = r4
            r4 = r24
        L_0x023e:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            int r4 = (int) r7     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x024a
            r4 = r25
            r56 = 1
            goto L_0x024e
        L_0x024a:
            r56 = r5
            r4 = r25
        L_0x024e:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            int r4 = (int) r7     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x025a
            r4 = r26
            r57 = 1
            goto L_0x025e
        L_0x025a:
            r57 = r5
            r4 = r26
        L_0x025e:
            long r7 = r1.getLong(r4)     // Catch:{ all -> 0x0284 }
            int r4 = (int) r7     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x0268
            r58 = 1
            goto L_0x026a
        L_0x0268:
            r58 = r5
        L_0x026a:
            boolean r4 = r1.isNull(r2)     // Catch:{ all -> 0x0284 }
            if (r4 == 0) goto L_0x0273
        L_0x0270:
            r59 = r28
            goto L_0x0278
        L_0x0273:
            java.lang.String r28 = r1.n0(r2)     // Catch:{ all -> 0x0284 }
            goto L_0x0270
        L_0x0278:
            com.transsion.baselib.db.video.VideoDetailPlayBean r28 = new com.transsion.baselib.db.video.VideoDetailPlayBean     // Catch:{ all -> 0x0284 }
            r29 = r28
            r32 = r0
            r33 = r3
            r29.<init>(r30, r31, r32, r33, r34, r36, r37, r38, r39, r40, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r53, r54, r55, r56, r57, r58, r59)     // Catch:{ all -> 0x0284 }
            goto L_0x0288
        L_0x0284:
            r0 = move-exception
            goto L_0x028c
        L_0x0286:
            r6 = r60
        L_0x0288:
            r1.close()
            return r28
        L_0x028c:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.d1.L(java.lang.String, z3.b):com.transsion.baselib.db.video.VideoDetailPlayBean");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List M(int i11, int i12, z3.b bVar) {
        String str;
        int i13;
        String str2;
        int i14;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Long l11;
        Long l12;
        String str8;
        int i15;
        int i16;
        int i17;
        Integer valueOf;
        boolean z10;
        int i18;
        String str9;
        int i19;
        String str10;
        int i20;
        int i21;
        String str11;
        int i22;
        int i23;
        int i24;
        String n02;
        int i25;
        Long l13;
        int i26;
        Long l14;
        int i27;
        boolean z11;
        int i28;
        boolean z12;
        int i29;
        boolean z13;
        int i30;
        z3.e D0 = bVar.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL AND rowid IN (SELECT rowid FROM (SELECT rowid, subjectId, MAX(timeStamp) as maxTimeStamp FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL GROUP BY subjectId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?;");
        try {
            D0.c(1, (long) i11);
            D0.c(2, (long) i12);
            int d11 = k.d(D0, "subjectId");
            int d12 = k.d(D0, "id");
            int d13 = k.d(D0, "ep");
            int d14 = k.d(D0, "se");
            int d15 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
            int d16 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
            int d17 = k.d(D0, "coverUrl");
            int d18 = k.d(D0, "thumbnail");
            int d19 = k.d(D0, "videoUrl");
            int d20 = k.d(D0, "timeStamp");
            int d21 = k.d(D0, "subtitleSelectId");
            int d22 = k.d(D0, "totalDuration");
            int d23 = k.d(D0, "subjectDurationSeconds");
            int d24 = k.d(D0, "averageHueLight");
            int d25 = k.d(D0, "subjectType");
            int d26 = k.d(D0, "hasDelete");
            int d27 = k.d(D0, "playMode");
            int d28 = k.d(D0, "downloadUrl");
            int d29 = k.d(D0, "downloadFilePath");
            int d30 = k.d(D0, "downloadSize");
            int d31 = k.d(D0, "dubs");
            int d32 = k.d(D0, "lastAdStartTimeStamp");
            int d33 = k.d(D0, "lastAdEndTimeStamp");
            int d34 = k.d(D0, "rewardPlayed");
            int d35 = k.d(D0, "rewardUnlock");
            int d36 = k.d(D0, "rewardFree");
            int d37 = k.d(D0, "ops");
            ArrayList arrayList = new ArrayList();
            while (D0.A0()) {
                String str12 = null;
                if (D0.isNull(d11)) {
                    str = null;
                } else {
                    str = D0.n0(d11);
                }
                if (D0.isNull(d12)) {
                    i14 = d11;
                    i13 = d12;
                    str2 = null;
                } else {
                    i13 = d12;
                    str2 = D0.n0(d12);
                    i14 = d11;
                }
                int i31 = (int) D0.getLong(d13);
                int i32 = d13;
                int i33 = (int) D0.getLong(d14);
                long j11 = D0.getLong(d15);
                if (D0.isNull(d16)) {
                    str3 = null;
                } else {
                    str3 = D0.n0(d16);
                }
                if (D0.isNull(d17)) {
                    str4 = null;
                } else {
                    str4 = D0.n0(d17);
                }
                if (D0.isNull(d18)) {
                    str5 = null;
                } else {
                    str5 = D0.n0(d18);
                }
                if (D0.isNull(d19)) {
                    str6 = null;
                } else {
                    str6 = D0.n0(d19);
                }
                long j12 = D0.getLong(d20);
                if (D0.isNull(d21)) {
                    str7 = null;
                } else {
                    str7 = D0.n0(d21);
                }
                if (D0.isNull(d22)) {
                    l11 = null;
                } else {
                    l11 = Long.valueOf(D0.getLong(d22));
                }
                if (D0.isNull(d23)) {
                    l12 = null;
                } else {
                    l12 = Long.valueOf(D0.getLong(d23));
                }
                if (D0.isNull(d24)) {
                    i15 = d25;
                    str8 = null;
                } else {
                    str8 = D0.n0(d24);
                    i15 = d25;
                }
                if (D0.isNull(i15)) {
                    i16 = d14;
                    i17 = d15;
                    valueOf = null;
                } else {
                    i16 = d14;
                    i17 = d15;
                    valueOf = Integer.valueOf((int) D0.getLong(i15));
                }
                int i34 = d26;
                int i35 = d16;
                if (((int) D0.getLong(i34)) != 0) {
                    i18 = d27;
                    z10 = true;
                } else {
                    i18 = d27;
                    z10 = false;
                }
                if (D0.isNull(i18)) {
                    i19 = d28;
                    str9 = null;
                } else {
                    str9 = D0.n0(i18);
                    i19 = d28;
                }
                if (D0.isNull(i19)) {
                    i20 = i15;
                    i21 = d29;
                    str10 = null;
                } else {
                    str10 = D0.n0(i19);
                    i20 = i15;
                    i21 = d29;
                }
                if (D0.isNull(i21)) {
                    d29 = i21;
                    i22 = d30;
                    str11 = null;
                } else {
                    str11 = D0.n0(i21);
                    d29 = i21;
                    i22 = d30;
                }
                long j13 = D0.getLong(i22);
                d30 = i22;
                int i36 = d31;
                if (D0.isNull(i36)) {
                    i23 = i36;
                    i25 = i34;
                    i24 = i18;
                    n02 = null;
                } else {
                    i23 = i36;
                    i24 = i18;
                    n02 = D0.n0(i36);
                    i25 = i34;
                }
                ArrayList b11 = this.f52392c.b(n02);
                int i37 = d32;
                if (D0.isNull(i37)) {
                    i26 = d33;
                    l13 = null;
                } else {
                    l13 = Long.valueOf(D0.getLong(i37));
                    i26 = d33;
                }
                if (D0.isNull(i26)) {
                    d32 = i37;
                    d33 = i26;
                    i27 = d34;
                    l14 = null;
                } else {
                    d33 = i26;
                    l14 = Long.valueOf(D0.getLong(i26));
                    d32 = i37;
                    i27 = d34;
                }
                int i38 = i19;
                if (((int) D0.getLong(i27)) != 0) {
                    i28 = d35;
                    z11 = true;
                } else {
                    i28 = d35;
                    z11 = false;
                }
                int i39 = i27;
                d35 = i28;
                if (((int) D0.getLong(i28)) != 0) {
                    i29 = d36;
                    z12 = true;
                } else {
                    i29 = d36;
                    z12 = false;
                }
                if (((int) D0.getLong(i29)) != 0) {
                    i30 = d37;
                    z13 = true;
                } else {
                    i30 = d37;
                    z13 = false;
                }
                if (!D0.isNull(i30)) {
                    str12 = D0.n0(i30);
                }
                arrayList.add(new VideoDetailPlayBean(str, str2, i31, i33, j11, str3, str4, str5, str6, j12, str7, l11, l12, str8, valueOf, z10, str9, str10, str11, j13, b11, l13, l14, z11, z12, z13, str12));
                d14 = i16;
                d37 = i30;
                d36 = i29;
                d25 = i20;
                d28 = i38;
                d11 = i14;
                d12 = i13;
                d13 = i32;
                d15 = i17;
                d27 = i24;
                d34 = i39;
                d16 = i35;
                d26 = i25;
                d31 = i23;
            }
            return arrayList;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Long N(String str, z3.b bVar) {
        z3.e D0 = bVar.D0("SELECT SUM(progress) AS totalProgress FROM VIDEO_DETAIL_PLAY WHERE subjectId = ?");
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
        Long l11 = null;
        if (D0.A0()) {
            if (!D0.isNull(0)) {
                l11 = Long.valueOf(D0.getLong(0));
            }
        }
        D0.close();
        return l11;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List O(int i11, int i12, int i13, z3.b bVar) {
        String str;
        int i14;
        String str2;
        int i15;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Long l11;
        Long l12;
        String str8;
        int i16;
        int i17;
        int i18;
        Integer valueOf;
        boolean z10;
        int i19;
        String str9;
        int i20;
        String str10;
        int i21;
        int i22;
        String str11;
        int i23;
        int i24;
        int i25;
        String n02;
        int i26;
        Long l13;
        int i27;
        Long l14;
        int i28;
        boolean z11;
        int i29;
        boolean z12;
        int i30;
        boolean z13;
        int i31;
        z3.e D0 = bVar.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL AND subjectType=? AND subjectDurationSeconds > 0 AND rowid IN (SELECT rowid FROM (SELECT rowid, subjectId, MAX(timeStamp) as maxTimeStamp FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL GROUP BY subjectId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?;");
        try {
            D0.c(1, (long) i11);
            D0.c(2, (long) i12);
            D0.c(3, (long) i13);
            int d11 = k.d(D0, "subjectId");
            int d12 = k.d(D0, "id");
            int d13 = k.d(D0, "ep");
            int d14 = k.d(D0, "se");
            int d15 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
            int d16 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
            int d17 = k.d(D0, "coverUrl");
            int d18 = k.d(D0, "thumbnail");
            int d19 = k.d(D0, "videoUrl");
            int d20 = k.d(D0, "timeStamp");
            int d21 = k.d(D0, "subtitleSelectId");
            int d22 = k.d(D0, "totalDuration");
            int d23 = k.d(D0, "subjectDurationSeconds");
            int d24 = k.d(D0, "averageHueLight");
            int d25 = k.d(D0, "subjectType");
            int d26 = k.d(D0, "hasDelete");
            int d27 = k.d(D0, "playMode");
            int d28 = k.d(D0, "downloadUrl");
            int d29 = k.d(D0, "downloadFilePath");
            int d30 = k.d(D0, "downloadSize");
            int d31 = k.d(D0, "dubs");
            int d32 = k.d(D0, "lastAdStartTimeStamp");
            int d33 = k.d(D0, "lastAdEndTimeStamp");
            int d34 = k.d(D0, "rewardPlayed");
            int d35 = k.d(D0, "rewardUnlock");
            int d36 = k.d(D0, "rewardFree");
            int d37 = k.d(D0, "ops");
            ArrayList arrayList = new ArrayList();
            while (D0.A0()) {
                String str12 = null;
                if (D0.isNull(d11)) {
                    str = null;
                } else {
                    str = D0.n0(d11);
                }
                if (D0.isNull(d12)) {
                    i15 = d11;
                    i14 = d12;
                    str2 = null;
                } else {
                    i14 = d12;
                    str2 = D0.n0(d12);
                    i15 = d11;
                }
                int i32 = (int) D0.getLong(d13);
                int i33 = d13;
                int i34 = (int) D0.getLong(d14);
                long j11 = D0.getLong(d15);
                if (D0.isNull(d16)) {
                    str3 = null;
                } else {
                    str3 = D0.n0(d16);
                }
                if (D0.isNull(d17)) {
                    str4 = null;
                } else {
                    str4 = D0.n0(d17);
                }
                if (D0.isNull(d18)) {
                    str5 = null;
                } else {
                    str5 = D0.n0(d18);
                }
                if (D0.isNull(d19)) {
                    str6 = null;
                } else {
                    str6 = D0.n0(d19);
                }
                long j12 = D0.getLong(d20);
                if (D0.isNull(d21)) {
                    str7 = null;
                } else {
                    str7 = D0.n0(d21);
                }
                if (D0.isNull(d22)) {
                    l11 = null;
                } else {
                    l11 = Long.valueOf(D0.getLong(d22));
                }
                if (D0.isNull(d23)) {
                    l12 = null;
                } else {
                    l12 = Long.valueOf(D0.getLong(d23));
                }
                if (D0.isNull(d24)) {
                    i16 = d25;
                    str8 = null;
                } else {
                    str8 = D0.n0(d24);
                    i16 = d25;
                }
                if (D0.isNull(i16)) {
                    i17 = d14;
                    i18 = d15;
                    valueOf = null;
                } else {
                    i17 = d14;
                    i18 = d15;
                    valueOf = Integer.valueOf((int) D0.getLong(i16));
                }
                int i35 = d26;
                int i36 = d16;
                if (((int) D0.getLong(i35)) != 0) {
                    i19 = d27;
                    z10 = true;
                } else {
                    i19 = d27;
                    z10 = false;
                }
                if (D0.isNull(i19)) {
                    i20 = d28;
                    str9 = null;
                } else {
                    i20 = d28;
                    str9 = D0.n0(i19);
                }
                if (D0.isNull(i20)) {
                    i21 = i16;
                    i22 = d29;
                    str10 = null;
                } else {
                    str10 = D0.n0(i20);
                    i21 = i16;
                    i22 = d29;
                }
                if (D0.isNull(i22)) {
                    d29 = i22;
                    i23 = d30;
                    str11 = null;
                } else {
                    str11 = D0.n0(i22);
                    d29 = i22;
                    i23 = d30;
                }
                long j13 = D0.getLong(i23);
                d30 = i23;
                int i37 = d31;
                if (D0.isNull(i37)) {
                    i24 = i37;
                    i26 = i35;
                    i25 = i19;
                    n02 = null;
                } else {
                    i24 = i37;
                    i25 = i19;
                    n02 = D0.n0(i37);
                    i26 = i35;
                }
                ArrayList b11 = this.f52392c.b(n02);
                int i38 = d32;
                if (D0.isNull(i38)) {
                    i27 = d33;
                    l13 = null;
                } else {
                    l13 = Long.valueOf(D0.getLong(i38));
                    i27 = d33;
                }
                if (D0.isNull(i27)) {
                    d32 = i38;
                    d33 = i27;
                    i28 = d34;
                    l14 = null;
                } else {
                    d33 = i27;
                    l14 = Long.valueOf(D0.getLong(i27));
                    d32 = i38;
                    i28 = d34;
                }
                int i39 = i20;
                if (((int) D0.getLong(i28)) != 0) {
                    i29 = d35;
                    z11 = true;
                } else {
                    i29 = d35;
                    z11 = false;
                }
                int i40 = i28;
                d35 = i29;
                if (((int) D0.getLong(i29)) != 0) {
                    i30 = d36;
                    z12 = true;
                } else {
                    i30 = d36;
                    z12 = false;
                }
                if (((int) D0.getLong(i30)) != 0) {
                    i31 = d37;
                    z13 = true;
                } else {
                    i31 = d37;
                    z13 = false;
                }
                if (!D0.isNull(i31)) {
                    str12 = D0.n0(i31);
                }
                arrayList.add(new VideoDetailPlayBean(str, str2, i32, i34, j11, str3, str4, str5, str6, j12, str7, l11, l12, str8, valueOf, z10, str9, str10, str11, j13, b11, l13, l14, z11, z12, z13, str12));
                d14 = i17;
                d37 = i31;
                d36 = i30;
                d25 = i21;
                d28 = i39;
                d11 = i15;
                d12 = i14;
                d13 = i33;
                d15 = i18;
                d27 = i25;
                d34 = i40;
                d16 = i36;
                d26 = i26;
                d31 = i24;
            }
            return arrayList;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit P(VideoDetailPlayBean videoDetailPlayBean, z3.b bVar) {
        this.f52391b.d(bVar, videoDetailPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit Q(VideoDetailPlayBean videoDetailPlayBean, z3.b bVar) {
        this.f52394e.c(bVar, videoDetailPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit R(String str, String str2, z3.b bVar) {
        z3.e D0 = bVar.D0("UPDATE VIDEO_DETAIL_PLAY SET subtitleSelectId = ? WHERE subjectId = ? ");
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

    public Object a(Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, false, true, new c1(), continuation);
    }

    public Object b(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, false, true, new t0(str2, str), continuation);
    }

    public Object c(String str, Continuation continuation) {
        return VideoDetailPlayDao.DefaultImpls.a(this, str, continuation);
    }

    public Object d(int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new w0(this, i12, i11), continuation);
    }

    public Object e(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new a1(this, str), continuation);
    }

    public Object f(String str, int i11, int i12, long j11, long j12, Continuation continuation) {
        return VideoDetailPlayDao.DefaultImpls.c(this, str, i11, i12, j11, j12, continuation);
    }

    public Object g(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new z0(str), continuation);
    }

    public Object h(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        videoDetailPlayBean.getClass();
        return androidx.room.util.b.f(this.f52390a, false, true, new s0(this, videoDetailPlayBean), continuation);
    }

    public Object i(int i11, int i12, int i13, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new v0(this, i13, i12, i11), continuation);
    }

    public Object j(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new r0(this, str), continuation);
    }

    public Object k(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        videoDetailPlayBean.getClass();
        return androidx.room.util.b.f(this.f52390a, false, true, new x0(this, videoDetailPlayBean), continuation);
    }

    public Object l(String str, int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new y0(this, i11, i12, str), continuation);
    }

    public Object m(String str, int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new u0(this, str, i11, i12), continuation);
    }

    public Object n(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52390a, true, false, new b1(this, str), continuation);
    }

    public Object o(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        videoDetailPlayBean.getClass();
        return androidx.room.util.b.f(this.f52390a, false, true, new q0(this, videoDetailPlayBean), continuation);
    }

    public Object p(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        return VideoDetailPlayDao.DefaultImpls.b(this, videoDetailPlayBean, continuation);
    }
}
