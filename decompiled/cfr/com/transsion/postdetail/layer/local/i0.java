/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.ad.scene.b;
import com.transsion.postdetail.layer.local.d0;
import com.transsion.postdetail.layer.local.e0;
import com.transsion.postdetail.layer.local.f0;
import com.transsion.postdetail.layer.local.g0;
import com.transsion.postdetail.layer.local.h0;
import com.transsion.postdetail.layer.local.i0$a;
import com.transsion.postdetail.ui.view.AdCountDownView;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import lg.a;
import lg.a$a;

public final class i0 {
    public static final i0$a v;
    private static final Lazy w;
    private long a;
    private long b;
    private int c;
    private int d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private AdCountDownView j;
    private AppCompatImageView k;
    private Function1 l;
    private Function0 m;
    private int n;
    private int o;
    private long p;
    private int q;
    private Handler r;
    private int s;
    private int t;
    private final Runnable u;

    static {
        Object object = new i0$a(null);
        v = object;
        object = new d0();
        w = LazyKt.b((Function0)object);
    }

    public i0() {
        int n8;
        this.n = n8 = 15;
        this.o = n8;
        this.p = 180000L;
        Looper looper = Looper.getMainLooper();
        Object object = new Handler(looper);
        this.r = object;
        this.s = n8 = 1;
        this.t = n8;
        this.u = object = new e0(this);
    }

    public static /* synthetic */ Unit a(int n8) {
        return i0.p(n8);
    }

    public static /* synthetic */ void b(i0 i02) {
        i0.i(i02);
    }

    public static /* synthetic */ i0 c() {
        return i0.j();
    }

    public static /* synthetic */ Unit d(int n8) {
        return i0.n(n8);
    }

    public static /* synthetic */ Unit e(int n8) {
        return i0.o(n8);
    }

    public static final /* synthetic */ Lazy f() {
        return w;
    }

    private final void h() {
        Handler handler = this.r;
        Runnable runnable2 = this.u;
        handler.postDelayed(runnable2, 1000L);
    }

    private static final void i(i0 i02) {
        View view;
        int n8;
        int n9;
        int n10;
        int n82 = i02.q;
        int n92 = 1;
        if (n82 < n92) {
            i02.m();
            return;
        }
        n82 = i02.i;
        n82 = n82 == n92 ? i02.s : i02.t;
        Object object = com.transsion.ad.scene.b.a;
        boolean n102 = ((b)object).l();
        if (n102 && (n10 = (n9 = i02.o) - (n8 = i02.q)) >= n82 && ((n82 = i02.i) == n92 || n82 == (n92 = 3))) {
            view = i02.k;
            if (view != null) {
                jg.c.k(view);
            }
            a$a a$a = lg.a.a;
            int n11 = 4;
            object = "LocalVideoLandAdControl";
            String string2 = "countdownRunnable, show adCloseView";
            a$a.f(a$a, (String)object, string2, false, n11, null);
        }
        if ((view = i02.j) != null) {
            int n12;
            n92 = i02.q;
            i02.q = n12 = n92 + -1;
            view.refreshCountDown(n92);
        }
        i02.h();
    }

    private static final i0 j() {
        i0 i02 = new i0();
        return i02;
    }

    private final boolean l() {
        return this.e;
    }

    private final void m() {
        a$a a$a = lg.a.a;
        int n8 = this.i;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("onCountdownFinish, curAdType = ");
        ((StringBuilder)object).append(n8);
        String string2 = ((StringBuilder)object).toString();
        int n9 = 4;
        object = "LocalVideoLandAdControl";
        Object object2 = a$a;
        a$a.f(a$a, (String)object, string2, false, n9, null);
        n8 = this.i;
        int n10 = 8;
        int n11 = 3;
        int n12 = 1;
        int n13 = 2;
        if (n8 != n12) {
            if (n8 != n13) {
                if (n8 == n11) {
                    this.f = n12;
                    n8 = 0;
                    this.g = false;
                    object2 = this.j;
                    if (object2 != null) {
                        ((View)object2).setVisibility(n10);
                    }
                    if ((n8 = (int)(this.l() ? 1 : 0)) != 0) {
                        n9 = 4;
                        object = "LocalVideoLandAdControl";
                        string2 = "onCountdownFinish, end finish , show pause";
                        object2 = a$a;
                        a$a.f(a$a, (String)object, string2, false, n9, null);
                        n8 = this.i;
                        this.g(n8);
                        object2 = new h0();
                        this.v(n13, (Function1)object2);
                    } else {
                        n9 = 4;
                        object = "LocalVideoLandAdControl";
                        string2 = "onCountdownFinish, end finish now";
                        object2 = a$a;
                        a$a.f(a$a, (String)object, string2, false, n9, null);
                        object2 = this.l;
                        if (object2 != null) {
                            n10 = this.i;
                            object = n10;
                            object2.invoke(object);
                        }
                    }
                }
            } else {
                n9 = 4;
                object = "LocalVideoLandAdControl";
                string2 = "onCountdownFinish, pause finish now";
                a$a.f(a$a, (String)object, string2, false, n9, null);
                object2 = this.l;
                if (object2 != null) {
                    n10 = this.i;
                    object = n10;
                    object2.invoke(object);
                }
            }
        } else {
            this.c = n8 = this.d;
            object2 = this.m;
            if (object2 != null) {
                object2.invoke();
            }
            if ((object2 = this.j) != null) {
                ((View)object2).setVisibility(n10);
            }
            if ((n8 = (int)(this.k() ? 1 : 0)) != 0) {
                n9 = 4;
                object = "LocalVideoLandAdControl";
                string2 = "onCountdownFinish, start finish, show end";
                object2 = a$a;
                a$a.f(a$a, (String)object, string2, false, n9, null);
                n8 = this.i;
                this.g(n8);
                object2 = new f0();
                this.v(n11, (Function1)object2);
            } else {
                n8 = this.l() ? 1 : 0;
                if (n8 != 0) {
                    n9 = 4;
                    object = "LocalVideoLandAdControl";
                    string2 = "onCountdownFinish, start finish, show pause";
                    object2 = a$a;
                    a$a.f(a$a, (String)object, string2, false, n9, null);
                    n8 = this.i;
                    this.g(n8);
                    object2 = new g0();
                    this.v(n13, (Function1)object2);
                } else {
                    n9 = 4;
                    object = "LocalVideoLandAdControl";
                    string2 = "onCountdownFinish, start finish now";
                    object2 = a$a;
                    a$a.f(a$a, (String)object, string2, false, n9, null);
                    object2 = this.l;
                    if (object2 != null) {
                        n10 = this.i;
                        object = n10;
                        object2.invoke(object);
                    }
                }
            }
        }
    }

    private static final Unit n(int n8) {
        return Unit.a;
    }

    private static final Unit o(int n8) {
        return Unit.a;
    }

    private static final Unit p(int n8) {
        return Unit.a;
    }

    private final void q(Function1 function1) {
        int n8 = this.o;
        this.w(n8);
    }

    private final void r(Function1 object) {
        int n8;
        object = this.j;
        if (object != null) {
            n8 = -1;
            ((AdCountDownView)object).refreshCountDown(n8);
        }
        if ((object = this.j) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        a$a.f(lg.a.a, "LocalVideoLandAdControl", "onShowPauseAd", false, 4, null);
    }

    private final void s(Function1 function1) {
        a$a.f(lg.a.a, "LocalVideoLandAdControl", "onShowStartAd", false, 4, null);
        int n8 = this.n;
        this.w(n8);
    }

    private final void u() {
        Handler handler = this.r;
        Runnable runnable2 = this.u;
        handler.removeCallbacksAndMessages(runnable2);
    }

    private final void w(int n8) {
        Object object = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("startCountdown, countdownTime = ");
        charSequence.append(n8);
        String string2 = charSequence.toString();
        int n9 = 4;
        charSequence = "LocalVideoLandAdControl";
        a$a.f((a$a)object, (String)charSequence, string2, false, n9, null);
        this.q = n8;
        Object object2 = this.j;
        if (object2 != null) {
            object = null;
            ((View)object2).setVisibility(0);
        }
        object2 = this.r;
        object = this.u;
        ((Handler)object2).post((Runnable)object);
    }

    public final void g(int n8) {
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("----closeLandAd, adType = ");
        charSequence.append(n8);
        String string2 = charSequence.toString();
        int n9 = 4;
        charSequence = "LocalVideoLandAdControl";
        a$a.f(a$a, (String)charSequence, string2, false, n9, null);
        n8 = 0;
        this.i = 0;
        this.u();
        AppCompatImageView appCompatImageView = this.k;
        if (appCompatImageView != null) {
            jg.c.g(appCompatImageView);
        }
    }

    public final boolean k() {
        int n8 = this.f;
        boolean bl = false;
        if (n8 != 0) {
            return false;
        }
        n8 = this.g;
        if (n8 != 0) {
            return false;
        }
        long l8 = this.a;
        long l9 = this.b;
        long l10 = (l8 -= l9) - (l9 = this.p);
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 > 0) {
            return false;
        }
        n8 = this.h ? 1 : 0;
        bl = true;
        if (n8 == 0) {
            this.h = bl;
        }
        return bl;
    }

    public final void t(long l8, long l9) {
        this.b = l8;
        this.a = l9;
    }

    public final void v(int n8, Function1 function1) {
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("----showLandAd, adType = ");
        charSequence.append(n8);
        String string2 = charSequence.toString();
        int n9 = 4;
        charSequence = "LocalVideoLandAdControl";
        a$a.f(a$a, (String)charSequence, string2, false, n9, null);
        this.i = n8;
        int n10 = 1;
        if (n8 != n10) {
            n10 = 2;
            if (n8 != n10) {
                n10 = 3;
                if (n8 == n10) {
                    this.q(function1);
                }
            } else {
                this.r(function1);
            }
        } else {
            this.s(function1);
        }
    }
}

