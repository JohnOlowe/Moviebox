package com.transsion.subtitle_download.db;

import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/transsion/subtitle_download/db/SubtitleDownloadDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lmu/a;", "l0", "()Lmu/a;", "p", "d", "SubtitleDownload_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class SubtitleDownloadDatabase extends RoomDatabase {

    /* renamed from: p  reason: collision with root package name */
    public static final d f67139p = new d((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static volatile SubtitleDownloadDatabase f67140q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final a f67141r = new a();
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final b f67142s = new b();
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final c f67143t = new c();

    /* compiled from: source */
    public static final class a extends y3.c {
        a() {
            super(1, 2);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN failCount INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: source */
    public static final class b extends y3.c {
        b() {
            super(2, 3);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN ugcVideoId TEXT");
            dVar.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN ugcVideoCollectionId TEXT");
        }
    }

    /* compiled from: source */
    public static final class c extends y3.c {
        c() {
            super(3, 4);
        }

        public void a(a4.d dVar) {
            Intrinsics.h(dVar, "database");
            dVar.E("ALTER TABLE ST_DOWNLOAD_TABLE ADD COLUMN ops TEXT");
        }
    }

    /* compiled from: source */
    public static final class d {

        /* compiled from: source */
        public static final class a extends RoomDatabase.b {
            a() {
            }

            public void a(a4.d dVar) {
                Intrinsics.h(dVar, "db");
                super.a(dVar);
                com.transsion.subtitle_download.utils.b bVar = com.transsion.subtitle_download.utils.b.f67179a;
                String path = dVar.getPath();
                bVar.b("SubtitleDownloadDataBase --> getInstance() --> buildDatabase() --> onCreate() --> db_name is = " + path);
            }

            public void e(a4.d dVar) {
                Intrinsics.h(dVar, "db");
                super.e(dVar);
                com.transsion.subtitle_download.utils.b.f67179a.b("SubtitleDownloadDataBase --> getInstance() --> buildDatabase() --> onOpen()");
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SubtitleDownloadDatabase a(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            return (SubtitleDownloadDatabase) q.a(applicationContext, SubtitleDownloadDatabase.class, "oneroom-subtitle-db").c().b(SubtitleDownloadDatabase.f67141r, SubtitleDownloadDatabase.f67142s, SubtitleDownloadDatabase.f67143t).a(new a()).d();
        }

        public final SubtitleDownloadDatabase b(Context context) {
            Intrinsics.h(context, "context");
            SubtitleDownloadDatabase g02 = SubtitleDownloadDatabase.f67140q;
            if (g02 == null) {
                synchronized (this) {
                    g02 = SubtitleDownloadDatabase.f67140q;
                    if (g02 == null) {
                        SubtitleDownloadDatabase a11 = SubtitleDownloadDatabase.f67139p.a(context);
                        SubtitleDownloadDatabase.f67140q = a11;
                        g02 = a11;
                    }
                }
            }
            return g02;
        }

        private d() {
        }
    }

    public abstract mu.a l0();
}
