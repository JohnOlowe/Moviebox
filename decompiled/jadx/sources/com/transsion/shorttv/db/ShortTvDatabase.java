package com.transsion.shorttv.db;

import a4.d;
import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.q;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/transsion/shorttv/db/ShortTvDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "Lcom/transsion/shorttv/db/ShortTvFavoriteDao;", "k0", "()Lcom/transsion/shorttv/db/ShortTvFavoriteDao;", "Lcom/transsion/shorttv/db/ShortTvAdUnlockDao;", "j0", "()Lcom/transsion/shorttv/db/ShortTvAdUnlockDao;", "p", "b", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class ShortTvDatabase extends RoomDatabase {

    /* renamed from: p  reason: collision with root package name */
    public static final b f65214p = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static final c f65215q = new a();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static volatile ShortTvDatabase f65216r;

    /* compiled from: source */
    public static final class a extends c {
        a() {
            super(1, 2);
        }

        public void a(d dVar) {
            Intrinsics.h(dVar, "db");
            dVar.E("CREATE TABLE IF NOT EXISTS `short_tv_ad_unlock_state` (`subjectId` TEXT NOT NULL, `unlockedEps` TEXT NOT NULL, PRIMARY KEY(`subjectId`))");
        }
    }

    /* compiled from: source */
    public static final class b {

        /* compiled from: source */
        public static final class a extends RoomDatabase.b {
            a() {
            }

            public void a(d dVar) {
                Intrinsics.h(dVar, "db");
                super.a(dVar);
            }

            public void e(d dVar) {
                Intrinsics.h(dVar, "db");
                super.e(dVar);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ShortTvDatabase a(Context context) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            return (ShortTvDatabase) q.a(applicationContext, ShortTvDatabase.class, "or-short-tv-db").c().b(c()).a(new a()).d();
        }

        public final ShortTvDatabase b(Context context) {
            Intrinsics.h(context, "context");
            ShortTvDatabase g02 = ShortTvDatabase.f65216r;
            if (g02 == null) {
                synchronized (this) {
                    g02 = ShortTvDatabase.f65216r;
                    if (g02 == null) {
                        ShortTvDatabase a11 = ShortTvDatabase.f65214p.a(context);
                        ShortTvDatabase.f65216r = a11;
                        g02 = a11;
                    }
                }
            }
            return g02;
        }

        public final c c() {
            return ShortTvDatabase.f65215q;
        }

        private b() {
        }
    }

    public abstract ShortTvAdUnlockDao j0();

    public abstract ShortTvFavoriteDao k0();
}
