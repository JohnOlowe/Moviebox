/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import android.content.Context;
import androidx.room.RoomDatabase$a;
import androidx.room.RoomDatabase$b;
import androidx.room.q;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$a;
import com.transsion.baselib.db.AppDatabase$a0;
import com.transsion.baselib.db.AppDatabase$a1;
import com.transsion.baselib.db.AppDatabase$b;
import com.transsion.baselib.db.AppDatabase$b0;
import com.transsion.baselib.db.AppDatabase$b1;
import com.transsion.baselib.db.AppDatabase$c;
import com.transsion.baselib.db.AppDatabase$c0;
import com.transsion.baselib.db.AppDatabase$c1;
import com.transsion.baselib.db.AppDatabase$d;
import com.transsion.baselib.db.AppDatabase$d0;
import com.transsion.baselib.db.AppDatabase$d1;
import com.transsion.baselib.db.AppDatabase$e;
import com.transsion.baselib.db.AppDatabase$e0;
import com.transsion.baselib.db.AppDatabase$e1;
import com.transsion.baselib.db.AppDatabase$f;
import com.transsion.baselib.db.AppDatabase$f0;
import com.transsion.baselib.db.AppDatabase$f1;
import com.transsion.baselib.db.AppDatabase$g;
import com.transsion.baselib.db.AppDatabase$g0;
import com.transsion.baselib.db.AppDatabase$g1$a;
import com.transsion.baselib.db.AppDatabase$h;
import com.transsion.baselib.db.AppDatabase$h0;
import com.transsion.baselib.db.AppDatabase$i;
import com.transsion.baselib.db.AppDatabase$i0;
import com.transsion.baselib.db.AppDatabase$j;
import com.transsion.baselib.db.AppDatabase$j0;
import com.transsion.baselib.db.AppDatabase$k0;
import com.transsion.baselib.db.AppDatabase$l;
import com.transsion.baselib.db.AppDatabase$l0;
import com.transsion.baselib.db.AppDatabase$m;
import com.transsion.baselib.db.AppDatabase$m0;
import com.transsion.baselib.db.AppDatabase$n;
import com.transsion.baselib.db.AppDatabase$n0;
import com.transsion.baselib.db.AppDatabase$o;
import com.transsion.baselib.db.AppDatabase$o0;
import com.transsion.baselib.db.AppDatabase$p;
import com.transsion.baselib.db.AppDatabase$p0;
import com.transsion.baselib.db.AppDatabase$q;
import com.transsion.baselib.db.AppDatabase$q0;
import com.transsion.baselib.db.AppDatabase$r;
import com.transsion.baselib.db.AppDatabase$r0;
import com.transsion.baselib.db.AppDatabase$s;
import com.transsion.baselib.db.AppDatabase$s0;
import com.transsion.baselib.db.AppDatabase$t;
import com.transsion.baselib.db.AppDatabase$t0;
import com.transsion.baselib.db.AppDatabase$u;
import com.transsion.baselib.db.AppDatabase$u0;
import com.transsion.baselib.db.AppDatabase$v;
import com.transsion.baselib.db.AppDatabase$v0;
import com.transsion.baselib.db.AppDatabase$w;
import com.transsion.baselib.db.AppDatabase$w0;
import com.transsion.baselib.db.AppDatabase$x;
import com.transsion.baselib.db.AppDatabase$x0;
import com.transsion.baselib.db.AppDatabase$y;
import com.transsion.baselib.db.AppDatabase$y0;
import com.transsion.baselib.db.AppDatabase$z;
import com.transsion.baselib.db.AppDatabase$z0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import y3.c;

public final class AppDatabase$g1 {
    private AppDatabase$g1() {
    }

    public /* synthetic */ AppDatabase$g1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final AppDatabase a(Context object) {
        Object object2 = ((Context)object).getApplicationContext();
        Intrinsics.g(object2, "getApplicationContext(...)");
        object2 = q.a((Context)object2, AppDatabase.class, "oneroom-db").c();
        Object object3 = AppDatabase.r0();
        AppDatabase$v appDatabase$v = AppDatabase.C0();
        AppDatabase$g0 appDatabase$g0 = AppDatabase.N0();
        AppDatabase$r0 appDatabase$r0 = AppDatabase.Y0();
        AppDatabase$b1 appDatabase$b1 = AppDatabase.i1();
        AppDatabase$c1 appDatabase$c1 = AppDatabase.j1();
        AppDatabase$d1 appDatabase$d1 = AppDatabase.k1();
        AppDatabase$e1 appDatabase$e1 = AppDatabase.l1();
        AppDatabase$f1 appDatabase$f1 = AppDatabase.m1();
        AppDatabase$a appDatabase$a = AppDatabase.h0();
        AppDatabase$b appDatabase$b = AppDatabase.i0();
        AppDatabase$c appDatabase$c = AppDatabase.j0();
        AppDatabase$d appDatabase$d = AppDatabase.k0();
        AppDatabase$e appDatabase$e = AppDatabase.l0();
        AppDatabase$f appDatabase$f = AppDatabase.m0();
        AppDatabase$g appDatabase$g = AppDatabase.n0();
        AppDatabase$h appDatabase$h = AppDatabase.o0();
        AppDatabase$i appDatabase$i = AppDatabase.p0();
        AppDatabase$j appDatabase$j = AppDatabase.q0();
        AppDatabase$l appDatabase$l = AppDatabase.s0();
        AppDatabase$m appDatabase$m = AppDatabase.t0();
        AppDatabase$n appDatabase$n = AppDatabase.u0();
        AppDatabase$o appDatabase$o = AppDatabase.v0();
        AppDatabase$p appDatabase$p = AppDatabase.w0();
        AppDatabase$q appDatabase$q = AppDatabase.x0();
        AppDatabase$r appDatabase$r = AppDatabase.y0();
        AppDatabase$s appDatabase$s = AppDatabase.z0();
        AppDatabase$t appDatabase$t = AppDatabase.A0();
        AppDatabase$u appDatabase$u = AppDatabase.B0();
        AppDatabase$w appDatabase$w = AppDatabase.D0();
        AppDatabase$x appDatabase$x = AppDatabase.E0();
        AppDatabase$y appDatabase$y = AppDatabase.F0();
        AppDatabase$z appDatabase$z = AppDatabase.G0();
        AppDatabase$a0 appDatabase$a0 = AppDatabase.H0();
        AppDatabase$b0 appDatabase$b0 = AppDatabase.I0();
        AppDatabase$c0 appDatabase$c0 = AppDatabase.J0();
        AppDatabase$d0 appDatabase$d0 = AppDatabase.K0();
        AppDatabase$e0 appDatabase$e0 = AppDatabase.L0();
        AppDatabase$f0 appDatabase$f0 = AppDatabase.M0();
        AppDatabase$h0 appDatabase$h0 = AppDatabase.O0();
        AppDatabase$i0 appDatabase$i0 = AppDatabase.P0();
        AppDatabase$j0 appDatabase$j0 = AppDatabase.Q0();
        AppDatabase$k0 appDatabase$k0 = AppDatabase.R0();
        AppDatabase$l0 appDatabase$l0 = AppDatabase.S0();
        AppDatabase$m0 appDatabase$m0 = AppDatabase.T0();
        AppDatabase$n0 appDatabase$n0 = AppDatabase.U0();
        AppDatabase$o0 appDatabase$o0 = AppDatabase.V0();
        AppDatabase$p0 appDatabase$p0 = AppDatabase.W0();
        AppDatabase$q0 appDatabase$q0 = AppDatabase.X0();
        AppDatabase$s0 appDatabase$s0 = AppDatabase.Z0();
        AppDatabase$t0 appDatabase$t0 = AppDatabase.a1();
        AppDatabase$u0 appDatabase$u0 = AppDatabase.b1();
        AppDatabase$v0 appDatabase$v0 = AppDatabase.c1();
        AppDatabase$w0 appDatabase$w0 = AppDatabase.d1();
        AppDatabase$x0 appDatabase$x0 = AppDatabase.e1();
        AppDatabase$y0 appDatabase$y0 = AppDatabase.f1();
        AppDatabase$z0 appDatabase$z0 = AppDatabase.g1();
        AppDatabase$a1 appDatabase$a1 = AppDatabase.h1();
        object = object2;
        object2 = new c[]{object3, appDatabase$v, appDatabase$g0, appDatabase$r0, appDatabase$b1, appDatabase$c1, appDatabase$d1, appDatabase$e1, appDatabase$f1, appDatabase$a, appDatabase$b, appDatabase$c, appDatabase$d, appDatabase$e, appDatabase$f, appDatabase$g, appDatabase$h, appDatabase$i, appDatabase$j, appDatabase$l, appDatabase$m, appDatabase$n, appDatabase$o, appDatabase$p, appDatabase$q, appDatabase$r, appDatabase$s, appDatabase$t, appDatabase$u, appDatabase$w, appDatabase$x, appDatabase$y, appDatabase$z, appDatabase$a0, appDatabase$b0, appDatabase$c0, appDatabase$d0, appDatabase$e0, appDatabase$f0, appDatabase$h0, appDatabase$i0, appDatabase$j0, appDatabase$k0, appDatabase$l0, appDatabase$m0, appDatabase$n0, appDatabase$o0, appDatabase$p0, appDatabase$q0, appDatabase$s0, appDatabase$t0, appDatabase$u0, appDatabase$v0, appDatabase$w0, appDatabase$x0, appDatabase$y0, appDatabase$z0, appDatabase$a1};
        object3 = object;
        object2 = ((RoomDatabase$a)object).b((c[])object2);
        object3 = new AppDatabase$g1$a();
        return (AppDatabase)((RoomDatabase$a)object2).a((RoomDatabase$b)object3).d();
    }

    public final AppDatabase b(Context object) {
        Object object2;
        block9: {
            Intrinsics.h(object, "context");
            object2 = AppDatabase.g0();
            if (object2 == null) {
                synchronized (this) {
                    Throwable throwable2;
                    block8: {
                        block7: {
                            try {
                                object2 = AppDatabase.g0();
                                if (object2 != null) break block7;
                            }
                            catch (Throwable throwable2) {
                                break block8;
                            }
                            object2 = AppDatabase.p;
                            object = super.a((Context)object);
                            AppDatabase.n1((AppDatabase)object);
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

