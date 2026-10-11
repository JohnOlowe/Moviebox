/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.transsion.ad.strategy.l;
import com.transsion.ad.strategy.m;
import com.transsion.ad.strategy.n;
import com.transsion.ad.strategy.o;
import com.transsion.ad.strategy.p;
import com.transsion.ad.strategy.q;
import com.transsion.ad.strategy.r$a;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class r {
    public static final r a;
    private static final CopyOnWriteArrayList b;
    private static final Handler c;
    private static final Runnable d;

    static {
        Object object = new r();
        a = object;
        object = new CopyOnWriteArrayList();
        b = object;
        Looper looper = Looper.getMainLooper();
        c = object = new Handler(looper);
        d = object = new l();
    }

    private r() {
    }

    public static /* synthetic */ Unit a(r$a r$a, double d9) {
        return r.l(r$a, d9);
    }

    public static /* synthetic */ void b() {
        r.m();
    }

    public static /* synthetic */ void c() {
        r.q();
    }

    public static /* synthetic */ void d(r$a r$a) {
        r.o(r$a);
    }

    public static /* synthetic */ void e(r$a r$a) {
        r.h(r$a);
    }

    public static /* synthetic */ void f() {
        r.s();
    }

    private static final void h(r$a object) {
        int n8;
        int n9;
        CopyOnWriteArrayList copyOnWriteArrayList = b;
        boolean bl = copyOnWriteArrayList.contains(object);
        if (!bl) {
            copyOnWriteArrayList.add(object);
        }
        if ((n9 = copyOnWriteArrayList.size()) == (n8 = 1)) {
            object = a;
            ((r)object).p();
        }
    }

    private final void i(View object, Function1 function1) {
        if (object != null) {
            boolean bl;
            int n8 = ((View)object).getWindowVisibility();
            double d9 = 0.0;
            if (n8 != 0) {
                if (function1 != null) {
                    object = d9;
                    function1.invoke(object);
                }
                return;
            }
            Rect rect = new Rect();
            boolean n9 = ((View)object).getGlobalVisibleRect(rect);
            if (n9 && (bl = ((View)object).isShown())) {
                int n10 = rect.height();
                double d10 = n10;
                double d11 = rect.width();
                d10 *= d11;
                n8 = ((View)object).getHeight();
                d11 = n8;
                double d12 = ((View)object).getWidth();
                double d13 = (d11 *= d12) - d9;
                double d14 = d13 == 0.0 ? 0 : (d13 < 0.0 ? -1 : 1);
                if (d14 <= 0) {
                    if (function1 != null) {
                        object = d9;
                        function1.invoke(object);
                    }
                    return;
                }
                d14 = 100;
                double d15 = d14;
                d10 = d10 * d15 / d11;
                if (function1 != null) {
                    object = d10;
                    function1.invoke(object);
                }
            } else if (function1 != null) {
                object = d9;
                function1.invoke(object);
            }
        }
    }

    private final void k() {
        boolean bl;
        Object object = c;
        Object object2 = d;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = b.iterator();
        while (bl = object.hasNext()) {
            object2 = (r$a)object.next();
            r r8 = a;
            View view = object2.getVisibilityView();
            m m8 = new m((r$a)object2);
            r8.i(view, m8);
        }
        object = b;
        boolean bl2 = ((CopyOnWriteArrayList)object).isEmpty();
        if (!bl2) {
            object = c;
            object2 = d;
            long l8 = 500L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    private static final Unit l(r$a r$a, double d9) {
        double d10 = r$a.getVisibilityThreshold();
        double d11 = d9 - d10;
        double d12 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
        if (d12 >= 0) {
            d12 = 1.0;
            r$a.onVisibilityChanged((boolean)d12);
        } else {
            d12 = 0.0;
            r$a.onVisibilityChanged(false);
        }
        return Unit.a;
    }

    private static final void m() {
        a.k();
    }

    private static final void o(r$a r$a) {
        b.remove(r$a);
    }

    private static final void q() {
        a.k();
    }

    private static final void s() {
        Handler handler = c;
        Runnable runnable2 = d;
        handler.removeCallbacks(runnable2);
    }

    public final void g(r$a r$a) {
        Intrinsics.h(r$a, "listener");
        Handler handler = c;
        n n8 = new n(r$a);
        handler.post(n8);
    }

    public final boolean j(View view) {
        boolean bl = false;
        if (view != null) {
            int n8 = view.getWindowVisibility();
            if (n8 != 0) {
                return false;
            }
            Rect rect = new Rect();
            int n9 = view.getGlobalVisibleRect(rect);
            if (n9 != 0 && (n9 = view.isShown()) != 0) {
                n9 = rect.height();
                double d9 = n9;
                double d10 = rect.width();
                d9 *= d10;
                n8 = view.getHeight();
                d10 = n8;
                double d11 = view.getWidth();
                double d12 = (d10 *= d11) - (d11 = 0.0);
                double d13 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
                if (d13 <= 0) {
                    return false;
                }
                double d14 = 100;
                double d15 = (d9 = d9 * d14 / d10) - d11;
                d13 = d15 == 0.0 ? 0 : (d15 > 0.0 ? 1 : -1);
                if (d13 > 0) {
                    bl = true;
                }
            }
        }
        return bl;
    }

    public final void n(r$a r$a) {
        Intrinsics.h(r$a, "listener");
        Handler handler = c;
        o o8 = new o(r$a);
        handler.post(o8);
    }

    public final void p() {
        Handler handler = c;
        p p8 = new p();
        handler.post(p8);
    }

    public final void r() {
        Handler handler = c;
        q q8 = new q();
        handler.post(q8);
    }
}

