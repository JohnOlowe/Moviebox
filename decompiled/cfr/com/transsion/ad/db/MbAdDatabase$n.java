/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import android.content.Context;
import androidx.room.RoomDatabase$a;
import androidx.room.RoomDatabase$b;
import androidx.room.q;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.MbAdDatabase$a;
import com.transsion.ad.db.MbAdDatabase$b;
import com.transsion.ad.db.MbAdDatabase$c;
import com.transsion.ad.db.MbAdDatabase$d;
import com.transsion.ad.db.MbAdDatabase$f;
import com.transsion.ad.db.MbAdDatabase$g;
import com.transsion.ad.db.MbAdDatabase$h;
import com.transsion.ad.db.MbAdDatabase$i;
import com.transsion.ad.db.MbAdDatabase$j;
import com.transsion.ad.db.MbAdDatabase$k;
import com.transsion.ad.db.MbAdDatabase$l;
import com.transsion.ad.db.MbAdDatabase$m;
import com.transsion.ad.db.MbAdDatabase$n$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class MbAdDatabase$n {
    private MbAdDatabase$n() {
    }

    public /* synthetic */ MbAdDatabase$n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final MbAdDatabase a(Context context) {
        Object object = context.getApplicationContext();
        Intrinsics.g(object, "getApplicationContext(...)");
        object = q.a((Context)object, MbAdDatabase.class, "mb-ad-plans-db");
        Object object2 = MbAdDatabase.l0();
        MbAdDatabase$f mbAdDatabase$f = MbAdDatabase.m0();
        MbAdDatabase$g mbAdDatabase$g = MbAdDatabase.n0();
        MbAdDatabase$h mbAdDatabase$h = MbAdDatabase.o0();
        MbAdDatabase$i mbAdDatabase$i = MbAdDatabase.p0();
        MbAdDatabase$j mbAdDatabase$j = MbAdDatabase.q0();
        MbAdDatabase$k mbAdDatabase$k = MbAdDatabase.r0();
        MbAdDatabase$l mbAdDatabase$l = MbAdDatabase.s0();
        MbAdDatabase$m mbAdDatabase$m = MbAdDatabase.t0();
        MbAdDatabase$a mbAdDatabase$a = MbAdDatabase.h0();
        MbAdDatabase$b mbAdDatabase$b = MbAdDatabase.i0();
        MbAdDatabase$c mbAdDatabase$c = MbAdDatabase.j0();
        MbAdDatabase$d mbAdDatabase$d = MbAdDatabase.k0();
        c[] cArray = new c[]{object2, mbAdDatabase$f, mbAdDatabase$g, mbAdDatabase$h, mbAdDatabase$i, mbAdDatabase$j, mbAdDatabase$k, mbAdDatabase$l, mbAdDatabase$m, mbAdDatabase$a, mbAdDatabase$b, mbAdDatabase$c, mbAdDatabase$d};
        object = ((RoomDatabase$a)object).b(cArray);
        object2 = new MbAdDatabase$n$a();
        return (MbAdDatabase)((RoomDatabase$a)object).a((RoomDatabase$b)object2).d();
    }

    public final MbAdDatabase b(Context object) {
        Object object2;
        block9: {
            Intrinsics.h(object, "context");
            object2 = MbAdDatabase.g0();
            if (object2 == null) {
                synchronized (this) {
                    Throwable throwable2;
                    block8: {
                        block7: {
                            try {
                                object2 = MbAdDatabase.g0();
                                if (object2 != null) break block7;
                            }
                            catch (Throwable throwable2) {
                                break block8;
                            }
                            object2 = MbAdDatabase.p;
                            object = super.a((Context)object);
                            MbAdDatabase.u0((MbAdDatabase)object);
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
}

