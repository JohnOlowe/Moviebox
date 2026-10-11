/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db;

import androidx.room.RoomDatabase;
import com.transsion.ad.db.MbAdDatabase$a;
import com.transsion.ad.db.MbAdDatabase$b;
import com.transsion.ad.db.MbAdDatabase$c;
import com.transsion.ad.db.MbAdDatabase$d;
import com.transsion.ad.db.MbAdDatabase$e;
import com.transsion.ad.db.MbAdDatabase$f;
import com.transsion.ad.db.MbAdDatabase$g;
import com.transsion.ad.db.MbAdDatabase$h;
import com.transsion.ad.db.MbAdDatabase$i;
import com.transsion.ad.db.MbAdDatabase$j;
import com.transsion.ad.db.MbAdDatabase$k;
import com.transsion.ad.db.MbAdDatabase$l;
import com.transsion.ad.db.MbAdDatabase$m;
import com.transsion.ad.db.MbAdDatabase$n;
import com.transsion.ad.db.pslink.a;
import com.transsion.ad.db.scene.AdSceneLimitDao;
import li.b;
import mi.l;

public abstract class MbAdDatabase
extends RoomDatabase {
    private static final MbAdDatabase$a A;
    private static final MbAdDatabase$b B;
    private static final MbAdDatabase$c C;
    private static final MbAdDatabase$d D;
    public static final MbAdDatabase$n p;
    private static volatile MbAdDatabase q;
    private static final MbAdDatabase$e r;
    private static final MbAdDatabase$f s;
    private static final MbAdDatabase$g t;
    private static final MbAdDatabase$h u;
    private static final MbAdDatabase$i v;
    private static final MbAdDatabase$j w;
    private static final MbAdDatabase$k x;
    private static final MbAdDatabase$l y;
    private static final MbAdDatabase$m z;

    static {
        Object object = new MbAdDatabase$n(null);
        p = object;
        r = object = new MbAdDatabase$e();
        s = object = new MbAdDatabase$f();
        t = object = new MbAdDatabase$g();
        u = object = new MbAdDatabase$h();
        v = object = new MbAdDatabase$i();
        w = object = new MbAdDatabase$j();
        x = object = new MbAdDatabase$k();
        y = object = new MbAdDatabase$l();
        z = object = new MbAdDatabase$m();
        A = object = new MbAdDatabase$a();
        B = object = new MbAdDatabase$b();
        C = object = new MbAdDatabase$c();
        D = object = new MbAdDatabase$d();
    }

    public static final /* synthetic */ MbAdDatabase g0() {
        return q;
    }

    public static final /* synthetic */ MbAdDatabase$a h0() {
        return A;
    }

    public static final /* synthetic */ MbAdDatabase$b i0() {
        return B;
    }

    public static final /* synthetic */ MbAdDatabase$c j0() {
        return C;
    }

    public static final /* synthetic */ MbAdDatabase$d k0() {
        return D;
    }

    public static final /* synthetic */ MbAdDatabase$e l0() {
        return r;
    }

    public static final /* synthetic */ MbAdDatabase$f m0() {
        return s;
    }

    public static final /* synthetic */ MbAdDatabase$g n0() {
        return t;
    }

    public static final /* synthetic */ MbAdDatabase$h o0() {
        return u;
    }

    public static final /* synthetic */ MbAdDatabase$i p0() {
        return v;
    }

    public static final /* synthetic */ MbAdDatabase$j q0() {
        return w;
    }

    public static final /* synthetic */ MbAdDatabase$k r0() {
        return x;
    }

    public static final /* synthetic */ MbAdDatabase$l s0() {
        return y;
    }

    public static final /* synthetic */ MbAdDatabase$m t0() {
        return z;
    }

    public static final /* synthetic */ void u0(MbAdDatabase mbAdDatabase) {
        q = mbAdDatabase;
    }

    public abstract l A0();

    public abstract AdSceneLimitDao v0();

    public abstract mi.a w0();

    public abstract a x0();

    public abstract ki.a y0();

    public abstract b z0();
}

