/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db;

import androidx.room.RoomDatabase;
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
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.AppDatabase$h;
import com.transsion.baselib.db.AppDatabase$h0;
import com.transsion.baselib.db.AppDatabase$i;
import com.transsion.baselib.db.AppDatabase$i0;
import com.transsion.baselib.db.AppDatabase$j;
import com.transsion.baselib.db.AppDatabase$j0;
import com.transsion.baselib.db.AppDatabase$k;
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
import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.baselib.db.place.PlaceDao;
import com.transsion.baselib.db.video.IShortTvFavoriteStateDao;
import com.transsion.baselib.db.video.PlaybackRecordDao;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCCollectionVideoGroupDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.db.video.e1;
import lj.c;
import lj.d1;
import lj.n0;
import lj.v0;
import oj.a;

public abstract class AppDatabase
extends RoomDatabase {
    private static final AppDatabase$a A;
    private static final AppDatabase$b B;
    private static final AppDatabase$c C;
    private static final AppDatabase$d D;
    private static final AppDatabase$e E;
    private static final AppDatabase$f F;
    private static final AppDatabase$g G;
    private static final AppDatabase$h H;
    private static final AppDatabase$i I;
    private static final AppDatabase$j J;
    private static final AppDatabase$l K;
    private static final AppDatabase$m L;
    private static final AppDatabase$n M;
    private static final AppDatabase$o N;
    private static final AppDatabase$p O;
    private static final AppDatabase$q P;
    private static final AppDatabase$r Q;
    private static final AppDatabase$s R;
    private static final AppDatabase$t S;
    private static final AppDatabase$u T;
    private static final AppDatabase$w U;
    private static final AppDatabase$x V;
    private static final AppDatabase$y W;
    private static final AppDatabase$z X;
    private static final AppDatabase$a0 Y;
    private static final AppDatabase$b0 Z;
    private static final AppDatabase$c0 a0;
    private static final AppDatabase$d0 b0;
    private static final AppDatabase$e0 c0;
    private static final AppDatabase$f0 d0;
    private static final AppDatabase$h0 e0;
    private static final AppDatabase$i0 f0;
    private static final AppDatabase$j0 g0;
    private static final AppDatabase$k0 h0;
    private static final AppDatabase$l0 i0;
    private static final AppDatabase$m0 j0;
    private static final AppDatabase$n0 k0;
    private static final AppDatabase$o0 l0;
    private static final AppDatabase$p0 m0;
    private static final AppDatabase$q0 n0;
    private static final AppDatabase$s0 o0;
    public static final AppDatabase$g1 p;
    private static final AppDatabase$t0 p0;
    private static volatile AppDatabase q;
    private static final AppDatabase$u0 q0;
    private static final AppDatabase$k r;
    private static final AppDatabase$v0 r0;
    private static final AppDatabase$v s;
    private static final AppDatabase$w0 s0;
    private static final AppDatabase$g0 t;
    private static final AppDatabase$x0 t0;
    private static final AppDatabase$r0 u;
    private static final AppDatabase$y0 u0;
    private static final AppDatabase$b1 v;
    private static final AppDatabase$z0 v0;
    private static final AppDatabase$c1 w;
    private static final AppDatabase$a1 w0;
    private static final AppDatabase$d1 x;
    private static final AppDatabase$e1 y;
    private static final AppDatabase$f1 z;

    static {
        Object object = new AppDatabase$g1(null);
        p = object;
        r = object = new AppDatabase$k();
        s = object = new AppDatabase$v();
        t = object = new AppDatabase$g0();
        u = object = new AppDatabase$r0();
        v = object = new AppDatabase$b1();
        w = object = new AppDatabase$c1();
        x = object = new AppDatabase$d1();
        y = object = new AppDatabase$e1();
        z = object = new AppDatabase$f1();
        A = object = new AppDatabase$a();
        B = object = new AppDatabase$b();
        C = object = new AppDatabase$c();
        D = object = new AppDatabase$d();
        E = object = new AppDatabase$e();
        F = object = new AppDatabase$f();
        G = object = new AppDatabase$g();
        H = object = new AppDatabase$h();
        I = object = new AppDatabase$i();
        J = object = new AppDatabase$j();
        K = object = new AppDatabase$l();
        L = object = new AppDatabase$m();
        M = object = new AppDatabase$n();
        N = object = new AppDatabase$o();
        O = object = new AppDatabase$p();
        P = object = new AppDatabase$q();
        Q = object = new AppDatabase$r();
        R = object = new AppDatabase$s();
        S = object = new AppDatabase$t();
        T = object = new AppDatabase$u();
        U = object = new AppDatabase$w();
        V = object = new AppDatabase$x();
        W = object = new AppDatabase$y();
        X = object = new AppDatabase$z();
        Y = object = new AppDatabase$a0();
        Z = object = new AppDatabase$b0();
        a0 = object = new AppDatabase$c0();
        b0 = object = new AppDatabase$d0();
        c0 = object = new AppDatabase$e0();
        d0 = object = new AppDatabase$f0();
        e0 = object = new AppDatabase$h0();
        f0 = object = new AppDatabase$i0();
        g0 = object = new AppDatabase$j0();
        h0 = object = new AppDatabase$k0();
        i0 = object = new AppDatabase$l0();
        j0 = object = new AppDatabase$m0();
        k0 = object = new AppDatabase$n0();
        l0 = object = new AppDatabase$o0();
        m0 = object = new AppDatabase$p0();
        n0 = object = new AppDatabase$q0();
        o0 = object = new AppDatabase$s0();
        p0 = object = new AppDatabase$t0();
        q0 = object = new AppDatabase$u0();
        r0 = object = new AppDatabase$v0();
        s0 = object = new AppDatabase$w0();
        t0 = object = new AppDatabase$x0();
        u0 = object = new AppDatabase$y0();
        v0 = object = new AppDatabase$z0();
        w0 = object = new AppDatabase$a1();
    }

    public static final /* synthetic */ AppDatabase$t A0() {
        return S;
    }

    public static final /* synthetic */ AppDatabase$u B0() {
        return T;
    }

    public static final /* synthetic */ AppDatabase$v C0() {
        return s;
    }

    public static final /* synthetic */ AppDatabase$w D0() {
        return U;
    }

    public static final /* synthetic */ AppDatabase$x E0() {
        return V;
    }

    public static final /* synthetic */ AppDatabase$y F0() {
        return W;
    }

    public static final /* synthetic */ AppDatabase$z G0() {
        return X;
    }

    public static final /* synthetic */ AppDatabase$a0 H0() {
        return Y;
    }

    public static final /* synthetic */ AppDatabase$b0 I0() {
        return Z;
    }

    public static final /* synthetic */ AppDatabase$c0 J0() {
        return a0;
    }

    public static final /* synthetic */ AppDatabase$d0 K0() {
        return b0;
    }

    public static final /* synthetic */ AppDatabase$e0 L0() {
        return c0;
    }

    public static final /* synthetic */ AppDatabase$f0 M0() {
        return d0;
    }

    public static final /* synthetic */ AppDatabase$g0 N0() {
        return t;
    }

    public static final /* synthetic */ AppDatabase$h0 O0() {
        return e0;
    }

    public static final /* synthetic */ AppDatabase$i0 P0() {
        return f0;
    }

    public static final /* synthetic */ AppDatabase$j0 Q0() {
        return g0;
    }

    public static final /* synthetic */ AppDatabase$k0 R0() {
        return h0;
    }

    public static final /* synthetic */ AppDatabase$l0 S0() {
        return i0;
    }

    public static final /* synthetic */ AppDatabase$m0 T0() {
        return j0;
    }

    public static final /* synthetic */ AppDatabase$n0 U0() {
        return k0;
    }

    public static final /* synthetic */ AppDatabase$o0 V0() {
        return l0;
    }

    public static final /* synthetic */ AppDatabase$p0 W0() {
        return m0;
    }

    public static final /* synthetic */ AppDatabase$q0 X0() {
        return n0;
    }

    public static final /* synthetic */ AppDatabase$r0 Y0() {
        return u;
    }

    public static final /* synthetic */ AppDatabase$s0 Z0() {
        return o0;
    }

    public static final /* synthetic */ AppDatabase$t0 a1() {
        return p0;
    }

    public static final /* synthetic */ AppDatabase$u0 b1() {
        return q0;
    }

    public static final /* synthetic */ AppDatabase$v0 c1() {
        return r0;
    }

    public static final /* synthetic */ AppDatabase$w0 d1() {
        return s0;
    }

    public static final /* synthetic */ AppDatabase$x0 e1() {
        return t0;
    }

    public static final /* synthetic */ AppDatabase$y0 f1() {
        return u0;
    }

    public static final /* synthetic */ AppDatabase g0() {
        return q;
    }

    public static final /* synthetic */ AppDatabase$z0 g1() {
        return v0;
    }

    public static final /* synthetic */ AppDatabase$a h0() {
        return A;
    }

    public static final /* synthetic */ AppDatabase$a1 h1() {
        return w0;
    }

    public static final /* synthetic */ AppDatabase$b i0() {
        return B;
    }

    public static final /* synthetic */ AppDatabase$b1 i1() {
        return v;
    }

    public static final /* synthetic */ AppDatabase$c j0() {
        return C;
    }

    public static final /* synthetic */ AppDatabase$c1 j1() {
        return w;
    }

    public static final /* synthetic */ AppDatabase$d k0() {
        return D;
    }

    public static final /* synthetic */ AppDatabase$d1 k1() {
        return x;
    }

    public static final /* synthetic */ AppDatabase$e l0() {
        return E;
    }

    public static final /* synthetic */ AppDatabase$e1 l1() {
        return y;
    }

    public static final /* synthetic */ AppDatabase$f m0() {
        return F;
    }

    public static final /* synthetic */ AppDatabase$f1 m1() {
        return z;
    }

    public static final /* synthetic */ AppDatabase$g n0() {
        return G;
    }

    public static final /* synthetic */ void n1(AppDatabase appDatabase) {
        q = appDatabase;
    }

    public static final /* synthetic */ AppDatabase$h o0() {
        return H;
    }

    public static final /* synthetic */ AppDatabase$i p0() {
        return I;
    }

    public static final /* synthetic */ AppDatabase$j q0() {
        return J;
    }

    public static final /* synthetic */ AppDatabase$k r0() {
        return r;
    }

    public static final /* synthetic */ AppDatabase$l s0() {
        return K;
    }

    public static final /* synthetic */ AppDatabase$m t0() {
        return L;
    }

    public static final /* synthetic */ AppDatabase$n u0() {
        return M;
    }

    public static final /* synthetic */ AppDatabase$o v0() {
        return N;
    }

    public static final /* synthetic */ AppDatabase$p w0() {
        return O;
    }

    public static final /* synthetic */ AppDatabase$q x0() {
        return P;
    }

    public static final /* synthetic */ AppDatabase$r y0() {
        return Q;
    }

    public static final /* synthetic */ AppDatabase$s z0() {
        return R;
    }

    public abstract d1 A1();

    public abstract UGCCollectionVideoGroupDao B1();

    public abstract UGCVideoDetailPlayDao C1();

    public abstract VideoDetailPlayDao D1();

    public abstract e1 E1();

    public abstract jj.a o1();

    public abstract c p1();

    public abstract n0 q1();

    public abstract mj.a r1();

    public abstract MemberResolutionDao s1();

    public abstract a t1();

    public abstract PlaceDao u1();

    public abstract PlaybackRecordDao v1();

    public abstract rj.a w1();

    public abstract ShortTVPlayDao x1();

    public abstract IShortTvFavoriteStateDao y1();

    public abstract v0 z1();
}

