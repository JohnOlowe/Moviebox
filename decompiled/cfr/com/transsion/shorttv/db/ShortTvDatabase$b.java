/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import android.content.Context;
import androidx.room.RoomDatabase$a;
import androidx.room.RoomDatabase$b;
import androidx.room.q;
import com.transsion.shorttv.db.ShortTvDatabase;
import com.transsion.shorttv.db.ShortTvDatabase$b$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class ShortTvDatabase$b {
    private ShortTvDatabase$b() {
    }

    public /* synthetic */ ShortTvDatabase$b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final ShortTvDatabase a(Context object) {
        object = ((Context)object).getApplicationContext();
        Intrinsics.g(object, "getApplicationContext(...)");
        object = q.a((Context)object, ShortTvDatabase.class, "or-short-tv-db").c();
        Object object2 = this.c();
        c[] cArray = new c[]{object2};
        object = ((RoomDatabase$a)object).b(cArray);
        object2 = new ShortTvDatabase$b$a();
        return (ShortTvDatabase)((RoomDatabase$a)object).a((RoomDatabase$b)object2).d();
    }

    public final ShortTvDatabase b(Context object) {
        Object object2;
        block9: {
            Intrinsics.h(object, "context");
            object2 = ShortTvDatabase.g0();
            if (object2 == null) {
                synchronized (this) {
                    Throwable throwable2;
                    block8: {
                        block7: {
                            try {
                                object2 = ShortTvDatabase.g0();
                                if (object2 != null) break block7;
                            }
                            catch (Throwable throwable2) {
                                break block8;
                            }
                            object2 = ShortTvDatabase.p;
                            object = super.a((Context)object);
                            ShortTvDatabase.i0((ShortTvDatabase)object);
                            object2 = object;
                        }
                        break block9;
                    }
                    throw throwable2;
                }
            }
        }
        return object2;
    }

    public final c c() {
        return ShortTvDatabase.h0();
    }
}

