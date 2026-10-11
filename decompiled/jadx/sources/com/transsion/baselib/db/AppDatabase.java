package com.transsion.baselib.db;

import android.content.Context;
import androidx.room.RoomDatabase;
import com.cloud.config.utils.CommonUtils;
import com.hisavana.common.tracking.TrackingKey;
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.baselib.db.place.PlaceDao;
import com.transsion.baselib.db.video.IShortTvFavoriteStateDao;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H&¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H&¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H&¢\u0006\u0004\b2\u00103J\u000f\u00105\u001a\u000204H&¢\u0006\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/transsion/baselib/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Ljj/a;", "o1", "()Ljj/a;", "Llj/c;", "p1", "()Llj/c;", "Lrj/a;", "w1", "()Lrj/a;", "Llj/v0;", "z1", "()Llj/v0;", "Llj/n0;", "q1", "()Llj/n0;", "Lcom/transsion/baselib/db/video/e1;", "E1", "()Lcom/transsion/baselib/db/video/e1;", "Lcom/transsion/baselib/db/video/ShortTVPlayDao;", "x1", "()Lcom/transsion/baselib/db/video/ShortTVPlayDao;", "Llj/d1;", "A1", "()Llj/d1;", "Lcom/transsion/baselib/db/video/IShortTvFavoriteStateDao;", "y1", "()Lcom/transsion/baselib/db/video/IShortTvFavoriteStateDao;", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "D1", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "v1", "()Lcom/transsion/baselib/db/video/PlaybackRecordDao;", "Loj/a;", "t1", "()Loj/a;", "Lcom/transsion/baselib/db/place/PlaceDao;", "u1", "()Lcom/transsion/baselib/db/place/PlaceDao;", "Lcom/transsion/baselib/db/video/UGCVideoDetailPlayDao;", "C1", "()Lcom/transsion/baselib/db/video/UGCVideoDetailPlayDao;", "Lcom/transsion/baselib/db/video/UGCCollectionVideoGroupDao;", "B1", "()Lcom/transsion/baselib/db/video/UGCCollectionVideoGroupDao;", "Lcom/transsion/baselib/db/member/MemberResolutionDao;", "s1", "()Lcom/transsion/baselib/db/member/MemberResolutionDao;", "Lmj/a;", "r1", "()Lmj/a;", "p", "g1", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class AppDatabase extends RoomDatabase {
    /* access modifiers changed from: private */
    public static final a A = new a();
    /* access modifiers changed from: private */
    public static final b B = new b();
    /* access modifiers changed from: private */
    public static final c C = new c();
    /* access modifiers changed from: private */
    public static final d D = new d();
    /* access modifiers changed from: private */
    public static final e E = new e();
    /* access modifiers changed from: private */
    public static final f F = new f();
    /* access modifiers changed from: private */
    public static final g G = new g();
    /* access modifiers changed from: private */
    public static final h H = new h();
    /* access modifiers changed from: private */
    public static final i I = new i();
    /* access modifiers changed from: private */
    public static final j J = new j();
    /* access modifiers changed from: private */
    public static final l K = new l();
    /* access modifiers changed from: private */
    public static final m L = new m();
    /* access modifiers changed from: private */
    public static final n M = new n();
    /* access modifiers changed from: private */
    public static final o N = new o();
    /* access modifiers changed from: private */
    public static final p O = new p();
    /* access modifiers changed from: private */
    public static final q P = new q();
    /* access modifiers changed from: private */
    public static final r Q = new r();
    /* access modifiers changed from: private */
    public static final s R = new s();
    /* access modifiers changed from: private */
    public static final t S = new t();
    /* access modifiers changed from: private */
    public static final u T = new u();
    /* access modifiers changed from: private */
    public static final w U = new w();
    /* access modifiers changed from: private */
    public static final x V = new x();
    /* access modifiers changed from: private */
    public static final y W = new y();
    /* access modifiers changed from: private */

    /* renamed from: X  reason: collision with root package name */
    public static final z f1600X = new z();
    /* access modifiers changed from: private */
    public static final a0 Y = new a0();
    /* access modifiers changed from: private */
    public static final b0 Z = new b0();
    /* access modifiers changed from: private */

    /* renamed from: a0  reason: collision with root package name */
    public static final c0 f1601a0 = new c0();
    /* access modifiers changed from: private */

    /* renamed from: b0  reason: collision with root package name */
    public static final d0 f1602b0 = new d0();
    /* access modifiers changed from: private */

    /* renamed from: c0  reason: collision with root package name */
    public static final e0 f1603c0 = new e0();
    /* access modifiers changed from: private */

    /* renamed from: d0  reason: collision with root package name */
    public static final f0 f1604d0 = new f0();
    /* access modifiers changed from: private */

    /* renamed from: e0  reason: collision with root package name */
    public static final h0 f1605e0 = new h0();
    /* access modifiers changed from: private */

    /* renamed from: f0  reason: collision with root package name */
    public static final i0 f1606f0 = new i0();
    /* access modifiers changed from: private */

    /* renamed from: g0  reason: collision with root package name */
    public static final j0 f1607g0 = new j0();
    /* access modifiers changed from: private */

    /* renamed from: h0  reason: collision with root package name */
    public static final k0 f1608h0 = new k0();
    /* access modifiers changed from: private */

    /* renamed from: i0  reason: collision with root package name */
    public static final l0 f1609i0 = new l0();
    /* access modifiers changed from: private */

    /* renamed from: j0  reason: collision with root package name */
    public static final m0 f1610j0 = new m0();
    /* access modifiers changed from: private */

    /* renamed from: k0  reason: collision with root package name */
    public static final n0 f1611k0 = new n0();
    /* access modifiers changed from: private */

    /* renamed from: l0  reason: collision with root package name */
    public static final o0 f1612l0 = new o0();
    /* access modifiers changed from: private */

    /* renamed from: m0  reason: collision with root package name */
    public static final p0 f1613m0 = new p0();
    /* access modifiers changed from: private */

    /* renamed from: n0  reason: collision with root package name */
    public static final q0 f1614n0 = new q0();
    /* access modifiers changed from: private */

    /* renamed from: o0  reason: collision with root package name */
    public static final s0 f1615o0 = new s0();

    /* renamed from: p  reason: collision with root package name */
    public static final g1 f1616p = new g1((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: p0  reason: collision with root package name */
    public static final t0 f1617p0 = new t0();
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static volatile AppDatabase f1618q;
    /* access modifiers changed from: private */

    /* renamed from: q0  reason: collision with root package name */
    public static final u0 f1619q0 = new u0();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final k f1620r = new k();
    /* access modifiers changed from: private */

    /* renamed from: r0  reason: collision with root package name */
    public static final v0 f1621r0 = new v0();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final v f1622s = new v();
    /* access modifiers changed from: private */

    /* renamed from: s0  reason: collision with root package name */
    public static final w0 f1623s0 = new w0();
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final g0 f1624t = new g0();
    /* access modifiers changed from: private */

    /* renamed from: t0  reason: collision with root package name */
    public static final x0 f1625t0 = new x0();
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static final r0 f1626u = new r0();
    /* access modifiers changed from: private */

    /* renamed from: u0  reason: collision with root package name */
    public static final y0 f1627u0 = new y0();
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public static final b1 f1628v = new b1();
    /* access modifiers changed from: private */

    /* renamed from: v0  reason: collision with root package name */
    public static final z0 f1629v0 = new z0();
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final c1 f1630w = new c1();
    /* access modifiers changed from: private */

    /* renamed from: w0  reason: collision with root package name */
    public static final a1 f1631w0 = new a1();
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public static final d1 f1632x = new d1();
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public static final e1 f1633y = new e1();
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public static final f1 f1634z = new f1();

    /* compiled from: source */
    public static final class a extends y3.c {
        a() {
            super(10, 11);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS DOWNLOAD_THREAD_RANGE (`threadId` INTEGER NOT NULL, `rangeId` INTEGER NOT NULL, `resourceId` TEXT, `start` INTEGER NOT NULL, `end` INTEGER NOT NULL, `progress` INTEGER NOT NULL, PRIMARY KEY(`threadId`, `rangeId`))");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD subjectName TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD lastPlayTimeStamp INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD fileType INTEGER NOT NULL DEFAULT 1");
        }
    }

    /* compiled from: source */
    public static final class a0 extends y3.c {
        a0() {
            super(34, 35);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS VIDEO_DETAIL_PLAY (`subjectId` TEXT NOT NULL, `id` TEXT NOT NULL, `ep` INTEGER NOT NULL, `se` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `title` TEXT, `coverUrl` TEXT, `thumbnail` TEXT, `videoUrl` TEXT, `timeStamp` INTEGER NOT NULL, PRIMARY KEY(`subjectId`))");
        }
    }

    /* compiled from: source */
    public static final class a1 extends y3.c {
        a1() {
            super(58, 59);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("CREATE TABLE IF NOT EXISTS playback_record_table (\n    subjectId TEXT NOT NULL,\n    ep INTEGER NOT NULL,\n    se INTEGER NOT NULL,\n    lastAdStartTimeStamp INTEGER NOT NULL DEFAULT 0,\n    lastAdEndTimeStamp INTEGER NOT NULL DEFAULT 0,\n    rewardUnlock INTEGER NOT NULL DEFAULT 0,\n    PRIMARY KEY(subjectId, ep, se)\n)");
        }
    }

    /* compiled from: source */
    public static final class b extends y3.c {
        b() {
            super(11, 12);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE AUDIO ADD subjectTitle TEXT");
            dVar.E("ALTER TABLE AUDIO ADD se INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE AUDIO ADD ep INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class b0 extends y3.c {
        b0() {
            super(35, 36);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD subtitleSelectId TEXT");
        }
    }

    /* compiled from: source */
    public static final class b1 extends y3.c {
        b1() {
            super(5, 6);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS `DOWNLOAD_SUBTITLE_TABLE` (`resourceId` TEXT NOT NULL, `postId` TEXT, `url` TEXT, `path` TEXT, `lan` TEXT, `lanName` TEXT NOT NULL, `size` INTEGER,`delayDuration` INTEGER, `status` INTEGER NOT NULL, PRIMARY KEY(`resourceId`))");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD episode INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class c extends y3.c {
        c() {
            super(12, 13);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD ep INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD se INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD videoWidth INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD videoHeight INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class c0 extends y3.c {
        c0() {
            super(36, 37);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD adShowLevel TEXT");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD filterClientVersion TEXT");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD adPlanCreateTime TEXT");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD appStarDesc TEXT");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD appSizeDesc TEXT");
        }
    }

    /* compiled from: source */
    public static final class c1 extends y3.c {
        c1() {
            super(6, 7);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD pageFrom TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD lastPageFrom TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD subjectId TEXT");
        }
    }

    /* compiled from: source */
    public static final class d extends y3.c {
        d() {
            super(13, 14);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD totalEpisode INTEGER NOT NULL DEFAULT 1");
        }
    }

    /* compiled from: source */
    public static final class d0 extends y3.c {
        d0() {
            super(37, 38);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD averageHueLight TEXT");
            dVar.E("CREATE TABLE IF NOT EXISTS VIDEO_DETAIL_PLAY_NEW (`subjectId` TEXT NOT NULL, `id` TEXT NOT NULL, `ep` INTEGER NOT NULL, `se` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `title` TEXT, `coverUrl` TEXT, `thumbnail` TEXT, `videoUrl` TEXT, `timeStamp` INTEGER NOT NULL, `subtitleSelectId` TEXT, `totalDuration` INTEGER DEFAULT 0, `averageHueLight` TEXT, `subjectType` INTEGER, `hasDelete` INTEGER NOT NULL DEFAULT 0, `playMode` TEXT NOT NULL DEFAULT `2`, `downloadUrl` TEXT, `downloadFilePath` TEXT, `downloadSize` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`subjectId`, `ep`, `se`))");
            dVar.E("INSERT OR IGNORE INTO `VIDEO_DETAIL_PLAY_NEW` (subjectId, id, ep, se, progress, title, coverUrl, thumbnail, videoUrl, timeStamp, subtitleSelectId) SELECT subjectId, id, ep, se, progress, title, coverUrl, thumbnail, videoUrl, timeStamp, subtitleSelectId FROM `VIDEO_DETAIL_PLAY`");
            dVar.E("INSERT OR IGNORE INTO `VIDEO_DETAIL_PLAY_NEW` (subjectId, id, ep, se, progress, title, coverUrl, thumbnail, videoUrl, timeStamp, subtitleSelectId, totalDuration, averageHueLight, subjectType, hasDelete, playMode, downloadUrl, downloadFilePath, downloadSize) SELECT subjectId, resourceId, ep, se, progress, subjectName, cover, thumbnail, url, lastPlayTimeStamp, subtitleSelectId, duration, averageHueLight, subjectType, 0, 1, url, path, size FROM `download_table` WHERE (type in (2,3,5)) AND fileType = 1 AND lastPlayTimeStamp > 0 ORDER BY updateTimeStamp DESC");
            dVar.E("DROP TABLE VIDEO_DETAIL_PLAY");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY_NEW RENAME TO VIDEO_DETAIL_PLAY");
        }
    }

    /* compiled from: source */
    public static final class d1 extends y3.c {
        d1() {
            super(7, 8);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS PERMANENT_MSG (`id` INTEGER NOT NULL, `deep_link_list` TEXT, `desc` TEXT, `image_list` TEXT, `message_id` TEXT, `style` TEXT, `title` TEXT, PRIMARY KEY(`id`))");
            dVar.E("CREATE TABLE IF NOT EXISTS MSG (`id` INTEGER NOT NULL, `deep_link` TEXT, `desc` TEXT, `image_list` TEXT, `message_id` TEXT, `style` TEXT, `title` TEXT, `source` TEXT, `type` TEXT, `receive_time` INTEGER, `msg_status` INTEGER NOT NULL, `show_time` INTEGER, `force_show` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        }
    }

    /* compiled from: source */
    public static final class e extends y3.c {
        e() {
            super(14, 15);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD downloadErrorCount INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD subtitleStarted INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class e0 extends y3.c {
        e0() {
            super(38, 39);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD genre TEXT");
        }
    }

    /* compiled from: source */
    public static final class e1 extends y3.c {
        e1() {
            super(8, 9);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE MSG ADD `has_screen_on` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class f extends y3.c {
        f() {
            super(15, 16);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD resolution INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class f0 extends y3.c {
        f0() {
            super(39, 40);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD COLUMN dubs TEXT");
        }
    }

    /* compiled from: source */
    public static final class f1 extends y3.c {
        f1() {
            super(9, 10);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS CONSUME_BEAN (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `updateTimeStamp` INTEGER NOT NULL,`dataType` INTEGER NOT NULL,`appVersion` INTEGER NOT NULL, `consumeJson` TEXT)");
        }
    }

    /* compiled from: source */
    public static final class g extends y3.c {
        g() {
            super(16, 17);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD multiresolution INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class g0 extends y3.c {
        g0() {
            super(3, 4);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD resourceId TEXT");
        }
    }

    /* compiled from: source */
    public static final class g1 {

        /* compiled from: source */
        public static final class a extends RoomDatabase.b {
            a() {
            }

            public void a(a4.d dVar) {
                Intrinsics.h(dVar, "db");
                super.a(dVar);
                a.C0299a aVar = lg.a.f27369a;
                String path = dVar.getPath();
                a.C0299a.f(aVar, "database", "onCreate db_name is=" + path, false, 4, (Object) null);
            }
        }

        public /* synthetic */ g1(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final AppDatabase a(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            RoomDatabase.a c11 = androidx.room.q.a(applicationContext, AppDatabase.class, "oneroom-db").c();
            return (AppDatabase) c11.b(AppDatabase.f1620r, AppDatabase.f1622s, AppDatabase.f1624t, AppDatabase.f1626u, AppDatabase.f1628v, AppDatabase.f1630w, AppDatabase.f1632x, AppDatabase.f1633y, AppDatabase.f1634z, AppDatabase.A, AppDatabase.B, AppDatabase.C, AppDatabase.D, AppDatabase.E, AppDatabase.F, AppDatabase.G, AppDatabase.H, AppDatabase.I, AppDatabase.J, AppDatabase.K, AppDatabase.L, AppDatabase.M, AppDatabase.N, AppDatabase.O, AppDatabase.P, AppDatabase.Q, AppDatabase.R, AppDatabase.S, AppDatabase.T, AppDatabase.U, AppDatabase.V, AppDatabase.W, AppDatabase.f1600X, AppDatabase.Y, AppDatabase.Z, AppDatabase.f1601a0, AppDatabase.f1602b0, AppDatabase.f1603c0, AppDatabase.f1604d0, AppDatabase.f1605e0, AppDatabase.f1606f0, AppDatabase.f1607g0, AppDatabase.f1608h0, AppDatabase.f1609i0, AppDatabase.f1610j0, AppDatabase.f1611k0, AppDatabase.f1612l0, AppDatabase.f1613m0, AppDatabase.f1614n0, AppDatabase.f1615o0, AppDatabase.f1617p0, AppDatabase.f1619q0, AppDatabase.f1621r0, AppDatabase.f1623s0, AppDatabase.f1625t0, AppDatabase.f1627u0, AppDatabase.f1629v0, AppDatabase.f1631w0).a(new a()).d();
        }

        public final AppDatabase b(Context context) {
            Intrinsics.h(context, "context");
            AppDatabase g02 = AppDatabase.f1618q;
            if (g02 == null) {
                synchronized (this) {
                    g02 = AppDatabase.f1618q;
                    if (g02 == null) {
                        AppDatabase a11 = AppDatabase.f1616p.a(context);
                        AppDatabase.f1618q = a11;
                        g02 = a11;
                    }
                }
            }
            return g02;
        }

        private g1() {
        }
    }

    /* compiled from: source */
    public static final class h extends y3.c {
        h() {
            super(17, 18);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD resourcePosition INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class h0 extends y3.c {
        h0() {
            super(40, 41);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD subjectDurationSeconds INTEGER DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD subjectDurationSeconds INTEGER DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class i extends y3.c {
        i() {
            super(18, 19);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD uploadBy TEXT ");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD sourceUrl TEXT ");
        }
    }

    /* compiled from: source */
    public static final class i0 extends y3.c {
        i0() {
            super(41, 42);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD lastAdStartTimeStamp INTEGER");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD lastAdEndTimeStamp INTEGER");
        }
    }

    /* compiled from: source */
    public static final class j extends y3.c {
        j() {
            super(19, 20);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE MSG ADD built_in INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class j0 extends y3.c {
        j0() {
            super(42, 43);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN currentDubLanCode TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN currentDubLanName TEXT");
        }
    }

    /* compiled from: source */
    public static final class k extends y3.c {
        k() {
            super(1, 2);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN postId TEXT");
            dVar.E("ALTER TABLE AUDIO ADD COLUMN ops TEXT");
        }
    }

    /* compiled from: source */
    public static final class k0 extends y3.c {
        k0() {
            super(43, 44);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS MUSIC_LIKED (`subjectId` TEXT NOT NULL, `title` TEXT, `coverUrl` TEXT, `countryName` TEXT, `genre` TEXT, `releaseDate` TEXT, `durationSeconds` INTEGER NOT NULL DEFAULT 0, `singerName` TEXT, `singerAvatar` TEXT, `path` TEXT, `timeStamp` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`subjectId`))");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD ops TEXT");
        }
    }

    /* compiled from: source */
    public static final class l extends y3.c {
        l() {
            super(20, 21);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS VIDEO_LAND_AD (`resourceId` TEXT NOT NULL, `startAdDayKey` INTEGER NOT NULL, `endAdDayKey` INTEGER NOT NULL, PRIMARY KEY(`resourceId`))");
        }
    }

    /* compiled from: source */
    public static final class l0 extends y3.c {
        l0() {
            super(44, 45);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN restrictLevel TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN releaseDate TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN countryName TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN subtitles TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN imdbRate TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN seNum INTEGER");
        }
    }

    /* compiled from: source */
    public static final class m extends y3.c {
        m() {
            super(21, 22);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD urlCreateAt INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD subtitleSelectId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD subtitleName TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD type INTEGER NOT NULL DEFAULT 1");
            dVar.E("CREATE TABLE IF NOT EXISTS SUBTITLE_LANGUAGE_MAP_TABLE (`lan` TEXT NOT NULL, `lanName` TEXT NOT NULL, `inSearch` INTEGER NOT NULL, PRIMARY KEY(`lan`))");
        }
    }

    /* compiled from: source */
    public static final class m0 extends y3.c {
        m0() {
            super(45, 46);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS `place_list` (`latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `name` TEXT, `address` TEXT, `distance` TEXT, PRIMARY KEY(`latitude`, `longitude`))");
        }
    }

    /* compiled from: source */
    public static final class n extends y3.c {
        n() {
            super(22, 23);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE MSG ADD permanent_msg_status INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class n0 extends y3.c {
        n0() {
            super(46, 47);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN lastAdStartTimeStamp INTEGER");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN lastAdEndTimeStamp INTEGER");
        }
    }

    /* compiled from: source */
    public static final class o extends y3.c {
        o() {
            super(23, 24);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD taskId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD sessionTime INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class o0 extends y3.c {
        o0() {
            super(47, 48);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD COLUMN rewardPlayed INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD COLUMN rewardUnlock INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD COLUMN rewardFree INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class p extends y3.c {
        p() {
            super(24, 25);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD reportStatus INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD downloadHeaderSize INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class p0 extends y3.c {
        p0() {
            super(48, 49);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE SHORT_TV_PLAY ADD subtitleSelectId TEXT");
        }
    }

    /* compiled from: source */
    public static final class q extends y3.c {
        q() {
            super(25, 26);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD fileCharsetName TEXT");
        }
    }

    /* compiled from: source */
    public static final class q0 extends y3.c {
        q0() {
            super(49, 50);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE VIDEO_DETAIL_PLAY ADD ops TEXT");
        }
    }

    /* compiled from: source */
    public static final class r extends y3.c {
        r() {
            super(26, 27);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD rootPath TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD rootPathType INTEGER NOT NULL DEFAULT 1");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD thumbnail TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD isTransferFailed INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD isClosedTransferFailed INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class r0 extends y3.c {
        r0() {
            super(4, 5);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE AUDIO ADD COLUMN resourceId TEXT");
            dVar.E("ALTER TABLE AUDIO ADD COLUMN postId TEXT");
            dVar.E("ALTER TABLE AUDIO ADD COLUMN subjectId TEXT");
            dVar.E("ALTER TABLE AUDIO ADD COLUMN groupId TEXT");
        }
    }

    /* compiled from: source */
    public static final class s extends y3.c {
        s() {
            super(27, 28);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD subjectId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD ep INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD se INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE DOWNLOAD_SUBTITLE_TABLE ADD resolution INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class s0 extends y3.c {
        s0() {
            super(50, 51);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoCollectionId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoPosition INTEGER");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoType TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoName TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoCollectionName TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN subtitleIdType TEXT");
            dVar.E("CREATE TABLE IF NOT EXISTS `ugc_collection_video_group` (`collectionId` TEXT NOT NULL, `ugcVideoIds` TEXT NOT NULL, PRIMARY KEY(`collectionId`))");
            dVar.E("CREATE TABLE IF NOT EXISTS `ugc_video_detail_play` (`collectionId` TEXT NOT NULL, `ugcVideoId` TEXT NOT NULL, `progress` INTEGER NOT NULL, `title` TEXT, `coverUrl` TEXT, `thumbnail` TEXT, `position` INTEGER NOT NULL, `type` TEXT, `timeStamp` INTEGER NOT NULL, `subtitleSelectId` TEXT, `totalDuration` INTEGER, `subjectDurationSeconds` INTEGER, `averageHueLight` TEXT, `subjectType` INTEGER, `hasDelete` INTEGER NOT NULL, `playMode` TEXT NOT NULL, `downloadUrl` TEXT, `downloadResid` TEXT, `downloadFilePath` TEXT, `downloadSize` INTEGER NOT NULL, `lastAdStartTimeStamp` INTEGER, `lastAdEndTimeStamp` INTEGER, `rewardPlayed` INTEGER NOT NULL, `rewardUnlock` INTEGER NOT NULL, `rewardFree` INTEGER NOT NULL,`ops` TEXT,  PRIMARY KEY(`collectionId`))");
        }
    }

    /* compiled from: source */
    public static final class t extends y3.c {
        t() {
            super(28, 29);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE SUBTITLE_LANGUAGE_MAP_TABLE ADD lanIOS3 TEXT");
        }
    }

    /* compiled from: source */
    public static final class t0 extends y3.c {
        t0() {
            super(51, 52);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoTrackId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoParentVideoId TEXT");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoParentTrackId TEXT");
        }
    }

    /* compiled from: source */
    public static final class u extends y3.c {
        u() {
            super(29, 30);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS SHORT_TV_PLAY (`subjectId` TEXT NOT NULL, `id` TEXT NOT NULL, `ep` INTEGER NOT NULL, `se` INTEGER NOT NULL, `totalEp` INTEGER NOT NULL, `progress` INTEGER NOT NULL, `title` TEXT, `description` TEXT, `coverUrl` TEXT, `thumbnail` TEXT, `videoId` TEXT, `videoUrl` TEXT, `timeStamp` INTEGER NOT NULL, PRIMARY KEY(`subjectId`))");
        }
    }

    /* compiled from: source */
    public static final class u0 extends y3.c {
        u0() {
            super(52, 53);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoEpTitle TEXT");
        }
    }

    /* compiled from: source */
    public static final class v extends y3.c {
        v() {
            super(2, 3);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD isRead INTEGER NOT NULL DEFAULT 1");
        }
    }

    /* compiled from: source */
    public static final class v0 extends y3.c {
        v0() {
            super(53, 54);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("CREATE TABLE IF NOT EXISTS member_resolution (\n    subjectId TEXT NOT NULL,\n    ep INTEGER NOT NULL,\n    se INTEGER NOT NULL,\n    vipResolutionTip INTEGER DEFAULT 0,\n    isUnlock INTEGER DEFAULT 0,\n    PRIMARY KEY(subjectId, ep, se)\n)");
        }
    }

    /* compiled from: source */
    public static final class w extends y3.c {
        w() {
            super(30, 31);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS NON_AD_PLANS (`id` TEXT NOT NULL, `version` TEXT, `name` TEXT, `startTime` TEXT, `endTime` TEXT, `extraConfig` TEXT, `displayTimes` INTEGER, `showedTimes` INTEGER, `showDate` TEXT, `advertiserName` TEXT, `advertiserAvatar` TEXT, `advertiserAvatarPath` TEXT, `brand` TEXT, `denyBrand` TEXT, `model` TEXT, `denyModel` TEXT, `country` TEXT, `scenes` TEXT, `adMaterialList` TEXT, PRIMARY KEY(`id`))");
            dVar.E("CREATE TABLE IF NOT EXISTS LOCAL_MCC (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `Country` TEXT NOT NULL, `Mcc` TEXT NOT NULL, `Iso` TEXT NOT NULL, `CountryCode` TEXT NOT NULL)");
        }
    }

    /* compiled from: source */
    public static final class w0 extends y3.c {
        w0() {
            super(54, 55);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD ugcVideoIsVertical INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN uid TEXT");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN userName TEXT");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN userAvatar TEXT");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN description TEXT");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN videoStyle TEXT");
        }
    }

    /* compiled from: source */
    public static final class x extends y3.c {
        x() {
            super(31, 32);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD adPlanUpdateTime TEXT");
            dVar.E("ALTER TABLE NON_AD_PLANS ADD sort INTEGER");
        }
    }

    /* compiled from: source */
    public static final class x0 extends y3.c {
        x0() {
            super(55, 56);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            if (!ij.a.b(dVar, "DOWNLOAD_TABLE", "ugcVideoIsVertical")) {
                dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoIsVertical INTEGER NOT NULL DEFAULT 0");
            }
            if (!ij.a.b(dVar, "DOWNLOAD_TABLE", "originData")) {
                dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN originData TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", CommonUtils.PARAM_UID)) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN uid TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", "userName")) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN userName TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", "userAvatar")) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN userAvatar TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", TrackingKey.DESCRIPTION)) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN description TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", "videoStyle")) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN videoStyle TEXT");
            }
            dVar.E("CREATE TABLE IF NOT EXISTS home_preferences_interval_time (\n    id TEXT NOT NULL,\n    showTime INTEGER NOT NULL,\n    closeTime INTEGER NOT NULL,\n    chooseTime INTEGER NOT NULL,\n    showIntervalSeconds INTEGER NOT NULL,\n    closeIntervalSeconds INTEGER NOT NULL,\n    chooseIntervalSeconds INTEGER NOT NULL,\n    PRIMARY KEY(id)\n)");
        }
    }

    /* compiled from: source */
    public static final class y extends y3.c {
        y() {
            super(32, 33);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD subjectType INTEGER NOT NULL DEFAULT 1");
        }
    }

    /* compiled from: source */
    public static final class y0 extends y3.c {
        y0() {
            super(56, 57);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            if (!ij.a.b(dVar, "DOWNLOAD_TABLE", "ugcVideoIsVertical")) {
                dVar.E("ALTER TABLE DOWNLOAD_TABLE ADD COLUMN ugcVideoIsVertical INTEGER NOT NULL DEFAULT 0");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", CommonUtils.PARAM_UID)) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN uid TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", "userName")) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN userName TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", "userAvatar")) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN userAvatar TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", TrackingKey.DESCRIPTION)) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN description TEXT");
            }
            if (!ij.a.b(dVar, "ugc_video_detail_play", "videoStyle")) {
                dVar.E("ALTER TABLE " + "ugc_video_detail_play" + " ADD COLUMN videoStyle TEXT");
            }
            dVar.E("ALTER TABLE download_table ADD COLUMN ugcCateLev1Id INTEGER");
            dVar.E("ALTER TABLE download_table ADD COLUMN ugcCateLev2Id INTEGER");
            dVar.E("ALTER TABLE download_table ADD COLUMN ugcCateLev3Id INTEGER");
            dVar.E("ALTER TABLE download_table ADD COLUMN ugcCateLev4Id INTEGER");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev1Id INTEGER");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev2Id INTEGER");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev3Id INTEGER");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN cateLev4Id INTEGER");
        }
    }

    /* compiled from: source */
    public static final class z extends y3.c {
        z() {
            super(33, 34);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("CREATE TABLE IF NOT EXISTS ShortTvFavoriteState (`subjectId` TEXT NOT NULL, `favoriteNum` TEXT, `hasFavorite` INTEGER not null default 0,`favoriteTime` TEXT, PRIMARY KEY(`subjectId`))");
        }
    }

    /* compiled from: source */
    public static final class z0 extends y3.c {
        z0() {
            super(57, 58);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE download_table ADD COLUMN kidId TEXT");
            dVar.E("ALTER TABLE ugc_video_detail_play ADD COLUMN kidId TEXT");
        }
    }

    public abstract lj.d1 A1();

    public abstract UGCCollectionVideoGroupDao B1();

    public abstract UGCVideoDetailPlayDao C1();

    public abstract VideoDetailPlayDao D1();

    public abstract com.transsion.baselib.db.video.e1 E1();

    public abstract jj.a o1();

    public abstract lj.c p1();

    public abstract lj.n0 q1();

    public abstract mj.a r1();

    public abstract MemberResolutionDao s1();

    public abstract oj.a t1();

    public abstract PlaceDao u1();

    public abstract PlaybackRecordDao v1();

    public abstract rj.a w1();

    public abstract ShortTVPlayDao x1();

    public abstract IShortTvFavoriteStateDao y1();

    public abstract lj.v0 z1();
}
