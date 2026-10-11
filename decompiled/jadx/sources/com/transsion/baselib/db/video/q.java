package com.transsion.baselib.db.video;

import androidx.core.app.NotificationCompat;
import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* compiled from: source */
public final class q implements ShortTVPlayDao {

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f52457a;

    /* renamed from: b  reason: collision with root package name */
    private final g f52458b = new a();

    /* renamed from: c  reason: collision with root package name */
    private final e f52459c = new b();

    /* renamed from: d  reason: collision with root package name */
    private final e f52460d = new c();

    /* compiled from: source */
    class a extends g {
        a() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "INSERT OR REPLACE INTO `short_tv_play` (`subjectId`,`id`,`ep`,`se`,`totalEp`,`progress`,`title`,`description`,`coverUrl`,`thumbnail`,`videoId`,`videoUrl`,`timeStamp`,`subtitleSelectId`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* access modifiers changed from: protected */
        /* renamed from: f */
        public void a(z3.e eVar, ShortTVPlayBean shortTVPlayBean) {
            if (shortTVPlayBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTVPlayBean.getSubjectId());
            }
            if (shortTVPlayBean.getId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, shortTVPlayBean.getId());
            }
            eVar.c(3, (long) shortTVPlayBean.getEp());
            eVar.c(4, (long) shortTVPlayBean.getSe());
            eVar.c(5, (long) shortTVPlayBean.getTotalEp());
            eVar.c(6, shortTVPlayBean.getProgress());
            if (shortTVPlayBean.getTitle() == null) {
                eVar.g(7);
            } else {
                eVar.j(7, shortTVPlayBean.getTitle());
            }
            if (shortTVPlayBean.getDescription() == null) {
                eVar.g(8);
            } else {
                eVar.j(8, shortTVPlayBean.getDescription());
            }
            if (shortTVPlayBean.getCoverUrl() == null) {
                eVar.g(9);
            } else {
                eVar.j(9, shortTVPlayBean.getCoverUrl());
            }
            if (shortTVPlayBean.getThumbnail() == null) {
                eVar.g(10);
            } else {
                eVar.j(10, shortTVPlayBean.getThumbnail());
            }
            if (shortTVPlayBean.getVideoId() == null) {
                eVar.g(11);
            } else {
                eVar.j(11, shortTVPlayBean.getVideoId());
            }
            if (shortTVPlayBean.getVideoUrl() == null) {
                eVar.g(12);
            } else {
                eVar.j(12, shortTVPlayBean.getVideoUrl());
            }
            eVar.c(13, shortTVPlayBean.getTimeStamp());
            if (shortTVPlayBean.getSubtitleSelectId() == null) {
                eVar.g(14);
            } else {
                eVar.j(14, shortTVPlayBean.getSubtitleSelectId());
            }
        }
    }

    /* compiled from: source */
    class b extends e {
        b() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "DELETE FROM `short_tv_play` WHERE `subjectId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, ShortTVPlayBean shortTVPlayBean) {
            if (shortTVPlayBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTVPlayBean.getSubjectId());
            }
        }
    }

    /* compiled from: source */
    class c extends e {
        c() {
        }

        /* access modifiers changed from: protected */
        public String b() {
            return "UPDATE OR ABORT `short_tv_play` SET `subjectId` = ?,`id` = ?,`ep` = ?,`se` = ?,`totalEp` = ?,`progress` = ?,`title` = ?,`description` = ?,`coverUrl` = ?,`thumbnail` = ?,`videoId` = ?,`videoUrl` = ?,`timeStamp` = ?,`subtitleSelectId` = ? WHERE `subjectId` = ?";
        }

        /* access modifiers changed from: protected */
        /* renamed from: d */
        public void a(z3.e eVar, ShortTVPlayBean shortTVPlayBean) {
            if (shortTVPlayBean.getSubjectId() == null) {
                eVar.g(1);
            } else {
                eVar.j(1, shortTVPlayBean.getSubjectId());
            }
            if (shortTVPlayBean.getId() == null) {
                eVar.g(2);
            } else {
                eVar.j(2, shortTVPlayBean.getId());
            }
            eVar.c(3, (long) shortTVPlayBean.getEp());
            eVar.c(4, (long) shortTVPlayBean.getSe());
            eVar.c(5, (long) shortTVPlayBean.getTotalEp());
            eVar.c(6, shortTVPlayBean.getProgress());
            if (shortTVPlayBean.getTitle() == null) {
                eVar.g(7);
            } else {
                eVar.j(7, shortTVPlayBean.getTitle());
            }
            if (shortTVPlayBean.getDescription() == null) {
                eVar.g(8);
            } else {
                eVar.j(8, shortTVPlayBean.getDescription());
            }
            if (shortTVPlayBean.getCoverUrl() == null) {
                eVar.g(9);
            } else {
                eVar.j(9, shortTVPlayBean.getCoverUrl());
            }
            if (shortTVPlayBean.getThumbnail() == null) {
                eVar.g(10);
            } else {
                eVar.j(10, shortTVPlayBean.getThumbnail());
            }
            if (shortTVPlayBean.getVideoId() == null) {
                eVar.g(11);
            } else {
                eVar.j(11, shortTVPlayBean.getVideoId());
            }
            if (shortTVPlayBean.getVideoUrl() == null) {
                eVar.g(12);
            } else {
                eVar.j(12, shortTVPlayBean.getVideoUrl());
            }
            eVar.c(13, shortTVPlayBean.getTimeStamp());
            if (shortTVPlayBean.getSubtitleSelectId() == null) {
                eVar.g(14);
            } else {
                eVar.j(14, shortTVPlayBean.getSubtitleSelectId());
            }
            if (shortTVPlayBean.getSubjectId() == null) {
                eVar.g(15);
            } else {
                eVar.j(15, shortTVPlayBean.getSubjectId());
            }
        }
    }

    public q(RoomDatabase roomDatabase) {
        this.f52457a = roomDatabase;
    }

    public static List r() {
        return Collections.emptyList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit s(ShortTVPlayBean shortTVPlayBean, z3.b bVar) {
        this.f52459c.c(bVar, shortTVPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit t(z3.b bVar) {
        z3.e D0 = bVar.D0("DELETE FROM SHORT_TV_PLAY");
        try {
            D0.A0();
            return Unit.f74408a;
        } finally {
            D0.close();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v0, resolved type: com.transsion.baselib.db.video.ShortTVPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v1, resolved type: com.transsion.baselib.db.video.ShortTVPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v3, resolved type: com.transsion.baselib.db.video.ShortTVPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v4, resolved type: com.transsion.baselib.db.video.ShortTVPlayBean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: com.transsion.baselib.db.video.ShortTVPlayBean} */
    /* JADX WARNING: type inference failed for: r16v2, types: [java.lang.String] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ com.transsion.baselib.db.video.ShortTVPlayBean u(java.lang.String r34, z3.b r35) {
        /*
            r0 = r34
            java.lang.String r1 = "SELECT * FROM SHORT_TV_PLAY WHERE subjectId = ?"
            r2 = r35
            z3.e r1 = r2.D0(r1)
            r2 = 1
            if (r0 != 0) goto L_0x0014
            r1.g(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0017
        L_0x0011:
            r0 = move-exception
            goto L_0x0121
        L_0x0014:
            r1.j(r2, r0)     // Catch:{ all -> 0x0011 }
        L_0x0017:
            java.lang.String r0 = "subjectId"
            int r0 = androidx.room.util.k.d(r1, r0)     // Catch:{ all -> 0x0011 }
            java.lang.String r2 = "id"
            int r2 = androidx.room.util.k.d(r1, r2)     // Catch:{ all -> 0x0011 }
            java.lang.String r3 = "ep"
            int r3 = androidx.room.util.k.d(r1, r3)     // Catch:{ all -> 0x0011 }
            java.lang.String r4 = "se"
            int r4 = androidx.room.util.k.d(r1, r4)     // Catch:{ all -> 0x0011 }
            java.lang.String r5 = "totalEp"
            int r5 = androidx.room.util.k.d(r1, r5)     // Catch:{ all -> 0x0011 }
            java.lang.String r6 = "progress"
            int r6 = androidx.room.util.k.d(r1, r6)     // Catch:{ all -> 0x0011 }
            java.lang.String r7 = "title"
            int r7 = androidx.room.util.k.d(r1, r7)     // Catch:{ all -> 0x0011 }
            java.lang.String r8 = "description"
            int r8 = androidx.room.util.k.d(r1, r8)     // Catch:{ all -> 0x0011 }
            java.lang.String r9 = "coverUrl"
            int r9 = androidx.room.util.k.d(r1, r9)     // Catch:{ all -> 0x0011 }
            java.lang.String r10 = "thumbnail"
            int r10 = androidx.room.util.k.d(r1, r10)     // Catch:{ all -> 0x0011 }
            java.lang.String r11 = "videoId"
            int r11 = androidx.room.util.k.d(r1, r11)     // Catch:{ all -> 0x0011 }
            java.lang.String r12 = "videoUrl"
            int r12 = androidx.room.util.k.d(r1, r12)     // Catch:{ all -> 0x0011 }
            java.lang.String r13 = "timeStamp"
            int r13 = androidx.room.util.k.d(r1, r13)     // Catch:{ all -> 0x0011 }
            java.lang.String r14 = "subtitleSelectId"
            int r14 = androidx.room.util.k.d(r1, r14)     // Catch:{ all -> 0x0011 }
            boolean r15 = r1.A0()     // Catch:{ all -> 0x0011 }
            r16 = 0
            if (r15 == 0) goto L_0x011d
            boolean r15 = r1.isNull(r0)     // Catch:{ all -> 0x0011 }
            if (r15 == 0) goto L_0x007c
            r18 = r16
            goto L_0x0082
        L_0x007c:
            java.lang.String r0 = r1.n0(r0)     // Catch:{ all -> 0x0011 }
            r18 = r0
        L_0x0082:
            boolean r0 = r1.isNull(r2)     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x008b
            r19 = r16
            goto L_0x0091
        L_0x008b:
            java.lang.String r0 = r1.n0(r2)     // Catch:{ all -> 0x0011 }
            r19 = r0
        L_0x0091:
            long r2 = r1.getLong(r3)     // Catch:{ all -> 0x0011 }
            int r0 = (int) r2     // Catch:{ all -> 0x0011 }
            long r2 = r1.getLong(r4)     // Catch:{ all -> 0x0011 }
            int r2 = (int) r2     // Catch:{ all -> 0x0011 }
            long r3 = r1.getLong(r5)     // Catch:{ all -> 0x0011 }
            int r3 = (int) r3     // Catch:{ all -> 0x0011 }
            long r23 = r1.getLong(r6)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r7)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x00ad
            r25 = r16
            goto L_0x00b3
        L_0x00ad:
            java.lang.String r4 = r1.n0(r7)     // Catch:{ all -> 0x0011 }
            r25 = r4
        L_0x00b3:
            boolean r4 = r1.isNull(r8)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x00bc
            r26 = r16
            goto L_0x00c2
        L_0x00bc:
            java.lang.String r4 = r1.n0(r8)     // Catch:{ all -> 0x0011 }
            r26 = r4
        L_0x00c2:
            boolean r4 = r1.isNull(r9)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x00cb
            r27 = r16
            goto L_0x00d1
        L_0x00cb:
            java.lang.String r4 = r1.n0(r9)     // Catch:{ all -> 0x0011 }
            r27 = r4
        L_0x00d1:
            boolean r4 = r1.isNull(r10)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x00da
            r28 = r16
            goto L_0x00e0
        L_0x00da:
            java.lang.String r4 = r1.n0(r10)     // Catch:{ all -> 0x0011 }
            r28 = r4
        L_0x00e0:
            boolean r4 = r1.isNull(r11)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x00e9
            r29 = r16
            goto L_0x00ef
        L_0x00e9:
            java.lang.String r4 = r1.n0(r11)     // Catch:{ all -> 0x0011 }
            r29 = r4
        L_0x00ef:
            boolean r4 = r1.isNull(r12)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x00f8
            r30 = r16
            goto L_0x00fe
        L_0x00f8:
            java.lang.String r4 = r1.n0(r12)     // Catch:{ all -> 0x0011 }
            r30 = r4
        L_0x00fe:
            long r31 = r1.getLong(r13)     // Catch:{ all -> 0x0011 }
            boolean r4 = r1.isNull(r14)     // Catch:{ all -> 0x0011 }
            if (r4 == 0) goto L_0x010b
        L_0x0108:
            r33 = r16
            goto L_0x0110
        L_0x010b:
            java.lang.String r16 = r1.n0(r14)     // Catch:{ all -> 0x0011 }
            goto L_0x0108
        L_0x0110:
            com.transsion.baselib.db.video.ShortTVPlayBean r16 = new com.transsion.baselib.db.video.ShortTVPlayBean     // Catch:{ all -> 0x0011 }
            r17 = r16
            r20 = r0
            r21 = r2
            r22 = r3
            r17.<init>(r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30, r31, r33)     // Catch:{ all -> 0x0011 }
        L_0x011d:
            r1.close()
            return r16
        L_0x0121:
            r1.close()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.q.u(java.lang.String, z3.b):com.transsion.baselib.db.video.ShortTVPlayBean");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List v(int i11, int i12, z3.b bVar) {
        String str;
        ArrayList arrayList;
        int i13;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        z3.e D0 = bVar.D0("SELECT * FROM SHORT_TV_PLAY WHERE coverUrl IS NOT NULL AND rowid IN (SELECT rowid FROM (SELECT rowid, subjectId, MAX(timeStamp) as maxTimeStamp FROM SHORT_TV_PLAY WHERE coverUrl IS NOT NULL GROUP BY subjectId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?;");
        try {
            D0.c(1, (long) i11);
            D0.c(2, (long) i12);
            int d11 = k.d(D0, "subjectId");
            int d12 = k.d(D0, "id");
            int d13 = k.d(D0, "ep");
            int d14 = k.d(D0, "se");
            int d15 = k.d(D0, "totalEp");
            int d16 = k.d(D0, NotificationCompat.CATEGORY_PROGRESS);
            int d17 = k.d(D0, CampaignEx.JSON_KEY_TITLE);
            int d18 = k.d(D0, TrackingKey.DESCRIPTION);
            int d19 = k.d(D0, "coverUrl");
            int d20 = k.d(D0, "thumbnail");
            int d21 = k.d(D0, "videoId");
            int d22 = k.d(D0, "videoUrl");
            int d23 = k.d(D0, "timeStamp");
            int d24 = k.d(D0, "subtitleSelectId");
            ArrayList arrayList2 = new ArrayList();
            while (D0.A0()) {
                String str9 = null;
                if (D0.isNull(d11)) {
                    str = null;
                } else {
                    str = D0.n0(d11);
                }
                if (D0.isNull(d12)) {
                    i13 = d24;
                    arrayList = arrayList2;
                    str2 = null;
                } else {
                    i13 = d24;
                    arrayList = arrayList2;
                    str2 = D0.n0(d12);
                }
                int i14 = (int) D0.getLong(d13);
                int i15 = d12;
                int i16 = d13;
                int i17 = (int) D0.getLong(d14);
                int i18 = d14;
                int i19 = (int) D0.getLong(d15);
                long j11 = D0.getLong(d16);
                if (D0.isNull(d17)) {
                    str3 = null;
                } else {
                    str3 = D0.n0(d17);
                }
                if (D0.isNull(d18)) {
                    str4 = null;
                } else {
                    str4 = D0.n0(d18);
                }
                if (D0.isNull(d19)) {
                    str5 = null;
                } else {
                    str5 = D0.n0(d19);
                }
                if (D0.isNull(d20)) {
                    str6 = null;
                } else {
                    str6 = D0.n0(d20);
                }
                if (D0.isNull(d21)) {
                    str7 = null;
                } else {
                    str7 = D0.n0(d21);
                }
                if (D0.isNull(d22)) {
                    str8 = null;
                } else {
                    str8 = D0.n0(d22);
                }
                long j12 = D0.getLong(d23);
                int i20 = i13;
                if (!D0.isNull(i20)) {
                    str9 = D0.n0(i20);
                }
                int i21 = d11;
                ArrayList arrayList3 = arrayList;
                arrayList3.add(new ShortTVPlayBean(str, str2, i14, i17, i19, j11, str3, str4, str5, str6, str7, str8, j12, str9));
                d11 = i21;
                d24 = i20;
                d13 = i16;
                d14 = i18;
                arrayList2 = arrayList3;
                d12 = i15;
            }
            return arrayList2;
        } finally {
            D0.close();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Unit w(ShortTVPlayBean shortTVPlayBean, z3.b bVar) {
        this.f52458b.d(bVar, shortTVPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit x(long j11, int i11, String str, z3.b bVar) {
        z3.e D0 = bVar.D0("UPDATE SHORT_TV_PLAY SET progress = ?, ep = ? WHERE subjectId = ?");
        try {
            D0.c(1, j11);
            D0.c(2, (long) i11);
            if (str == null) {
                D0.g(3);
            } else {
                D0.j(3, str);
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
    public /* synthetic */ Unit y(ShortTVPlayBean shortTVPlayBean, z3.b bVar) {
        this.f52460d.c(bVar, shortTVPlayBean);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Unit z(String str, String str2, z3.b bVar) {
        z3.e D0 = bVar.D0("UPDATE SHORT_TV_PLAY SET subtitleSelectId = ? WHERE subjectId = ? ");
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
        return androidx.room.util.b.f(this.f52457a, false, true, new n(), continuation);
    }

    public Object b(String str, String str2, Continuation continuation) {
        return androidx.room.util.b.f(this.f52457a, false, true, new o(str2, str), continuation);
    }

    public Object d(int i11, int i12, Continuation continuation) {
        return androidx.room.util.b.f(this.f52457a, true, false, new i(i12, i11), continuation);
    }

    public Object e(String str, Continuation continuation) {
        return androidx.room.util.b.f(this.f52457a, true, false, new k(str), continuation);
    }

    public Object f(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        shortTVPlayBean.getClass();
        return androidx.room.util.b.f(this.f52457a, false, true, new j(this, shortTVPlayBean), continuation);
    }

    public Object g(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        return ShortTVPlayDao.DefaultImpls.a(this, shortTVPlayBean, continuation);
    }

    public Object h(String str, int i11, long j11, Continuation continuation) {
        return androidx.room.util.b.f(this.f52457a, false, true, new p(j11, i11, str), continuation);
    }

    public Object i(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        shortTVPlayBean.getClass();
        return androidx.room.util.b.f(this.f52457a, false, true, new l(this, shortTVPlayBean), continuation);
    }

    public Object j(ShortTVPlayBean shortTVPlayBean, Continuation continuation) {
        shortTVPlayBean.getClass();
        return androidx.room.util.b.f(this.f52457a, false, true, new m(this, shortTVPlayBean), continuation);
    }
}
