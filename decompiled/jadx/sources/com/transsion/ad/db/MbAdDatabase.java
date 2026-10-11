package com.transsion.ad.db;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.q;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/transsion/ad/db/MbAdDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lli/b;", "z0", "()Lli/b;", "Lki/a;", "y0", "()Lki/a;", "Lmi/l;", "A0", "()Lmi/l;", "Lcom/transsion/ad/db/pslink/a;", "x0", "()Lcom/transsion/ad/db/pslink/a;", "Lmi/a;", "w0", "()Lmi/a;", "Lcom/transsion/ad/db/scene/AdSceneLimitDao;", "v0", "()Lcom/transsion/ad/db/scene/AdSceneLimitDao;", "p", "n", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class MbAdDatabase extends RoomDatabase {
    /* access modifiers changed from: private */
    public static final a A = new a();
    /* access modifiers changed from: private */
    public static final b B = new b();
    /* access modifiers changed from: private */
    public static final c C = new c();
    /* access modifiers changed from: private */
    public static final d D = new d();

    /* renamed from: p  reason: collision with root package name */
    public static final n f51428p = new n((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static volatile MbAdDatabase f51429q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final e f51430r = new e();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final f f51431s = new f();
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final g f51432t = new g();
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static final h f51433u = new h();
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public static final i f51434v = new i();
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final j f51435w = new j();
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public static final k f51436x = new k();
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public static final l f51437y = new l();
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public static final m f51438z = new m();

    /* compiled from: source */
    public static final class a extends y3.c {
        a() {
            super(10, 11);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE mb_ad_db_plans ADD COLUMN countryCode TEXT");
        }
    }

    /* compiled from: source */
    public static final class b extends y3.c {
        b() {
            super(11, 12);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("CREATE TABLE IF NOT EXISTS app_installed (\n    packageName TEXT PRIMARY KEY NOT NULL,\n    source TEXT,\n    appName TEXT,\n    versionName TEXT,\n    versionCode TEXT,\n    horizontalImageUrl TEXT,\n    eCPM REAL,\n    installTime INTEGER,\n    lastOpenTime INTEGER\n)");
        }
    }

    /* compiled from: source */
    public static final class c extends y3.c {
        c() {
            super(12, 13);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("CREATE TABLE IF NOT EXISTS ad_scene_limit_table (\n    sceneId TEXT NOT NULL PRIMARY KEY,\n    lastDisplayAdDate TEXT NOT NULL,\n    lastDisplayAdTimestamp INTEGER NOT NULL DEFAULT 0,\n    displayTimes INTEGER NOT NULL DEFAULT 0\n)");
        }
    }

    /* compiled from: source */
    public static final class d extends y3.c {
        d() {
            super(13, 14);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN isOffer INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class e extends y3.c {
        e() {
            super(1, 2);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN dispatchTimeStart TEXT");
            dVar.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN dispatchTimeEnd TEXT");
        }
    }

    /* compiled from: source */
    public static final class f extends y3.c {
        f() {
            super(2, 3);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("CREATE TABLE IF NOT EXISTS LOCAL_MCC (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `Country` TEXT NOT NULL, `Mcc` TEXT NOT NULL, `Iso` TEXT NOT NULL, `CountryCode` TEXT NOT NULL)");
        }
    }

    /* compiled from: source */
    public static final class g extends y3.c {
        g() {
            super(3, 4);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN adSource TEXT");
            dVar.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN extAdSlot TEXT");
            dVar.E("CREATE TABLE IF NOT EXISTS ps_link_ad (`id` INTEGER NOT NULL,`nonId` TEXT NOT NULL, `adSource` TEXT NOT NULL, `extAdSlot` TEXT NOT NULL, `rank` INTEGER NOT NULL, `psPlanId` TEXT, `psLinkAdInfoStr` TEXT, `psInfoJson` TEXT, PRIMARY KEY(`id`))");
            dVar.E("ALTER TABLE MB_AD_DB_PLANS ADD COLUMN extImage TEXT");
        }
    }

    /* compiled from: source */
    public static final class h extends y3.c {
        h() {
            super(4, 5);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE mb_ad_db_plans ADD COLUMN bidEcpmCent REAL");
            dVar.E("ALTER TABLE mb_ad_db_plans ADD COLUMN ecpmCent INTEGER");
        }
    }

    /* compiled from: source */
    public static final class i extends y3.c {
        i() {
            super(5, 6);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN updateTimestamp INTEGER");
            dVar.E("CREATE TABLE IF NOT EXISTS `attribution_points` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `psId` TEXT NOT NULL, `failCount` INTEGER NOT NULL, `reportUrl` TEXT NOT NULL, `type` TEXT NOT NULL, `updateTimestamp` INTEGER NOT NULL)");
        }
    }

    /* compiled from: source */
    public static final class j extends y3.c {
        j() {
            super(6, 7);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE mb_ad_db_plans ADD COLUMN isValid INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class k extends y3.c {
        k() {
            super(7, 8);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN showMax INTEGER");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN clickMax INTEGER");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN showHours TEXT");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN showedTimes INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN clickedTimes INTEGER NOT NULL DEFAULT 0");
            dVar.E("ALTER TABLE ps_link_ad ADD COLUMN showDate TEXT");
        }
    }

    /* compiled from: source */
    public static final class l extends y3.c {
        l() {
            super(8, 9);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE mb_ad_db_plans ADD COLUMN h5LinkPreload INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class m extends y3.c {
        m() {
            super(9, 10);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("ALTER TABLE mb_ad_db_plans ADD COLUMN h5LinkOpenByCct INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class n {

        /* compiled from: source */
        public static final class a extends RoomDatabase.b {
            a() {
            }

            public void a(a4.d dVar) {
                Intrinsics.h(dVar, "db");
                super.a(dVar);
                oi.a aVar = oi.a.f62864a;
                String g11 = Reflection.b(MbAdDatabase.class).g();
                String path = dVar.getPath();
                oi.a.c(aVar, g11 + " --> getInstance() --> buildDatabase() --> onCreate() --> db.path = " + path, 0, false, 6, (Object) null);
            }

            public void e(a4.d dVar) {
                Intrinsics.h(dVar, "db");
                super.e(dVar);
                oi.a aVar = oi.a.f62864a;
                String g11 = Reflection.b(MbAdDatabase.class).g();
                oi.a.c(aVar, g11 + " --> getInstance() --> buildDatabase() --> onOpen()", 0, false, 6, (Object) null);
            }
        }

        public /* synthetic */ n(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MbAdDatabase a(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            return (MbAdDatabase) q.a(applicationContext, MbAdDatabase.class, "mb-ad-plans-db").b(MbAdDatabase.f51430r, MbAdDatabase.f51431s, MbAdDatabase.f51432t, MbAdDatabase.f51433u, MbAdDatabase.f51434v, MbAdDatabase.f51435w, MbAdDatabase.f51436x, MbAdDatabase.f51437y, MbAdDatabase.f51438z, MbAdDatabase.A, MbAdDatabase.B, MbAdDatabase.C, MbAdDatabase.D).a(new a()).d();
        }

        public final MbAdDatabase b(Context context) {
            Intrinsics.h(context, "context");
            MbAdDatabase g02 = MbAdDatabase.f51429q;
            if (g02 == null) {
                synchronized (this) {
                    g02 = MbAdDatabase.f51429q;
                    if (g02 == null) {
                        MbAdDatabase a11 = MbAdDatabase.f51428p.a(context);
                        MbAdDatabase.f51429q = a11;
                        g02 = a11;
                    }
                }
            }
            return g02;
        }

        private n() {
        }
    }

    public abstract mi.l A0();

    public abstract AdSceneLimitDao v0();

    public abstract mi.a w0();

    public abstract com.transsion.ad.db.pslink.a x0();

    public abstract ki.a y0();

    public abstract li.b z0();
}
