package com.transsion.ad.strategy;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    public static final r f51598a = new r();

    /* renamed from: b  reason: collision with root package name */
    private static final CopyOnWriteArrayList f51599b = new CopyOnWriteArrayList();

    /* renamed from: c  reason: collision with root package name */
    private static final Handler f51600c = new Handler(Looper.getMainLooper());

    /* renamed from: d  reason: collision with root package name */
    private static final Runnable f51601d = new l();

    /* compiled from: source */
    public interface a {

        /* renamed from: com.transsion.ad.strategy.r$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public static final class C0659a {
            public static double a(a aVar) {
                return 10.0d;
            }
        }

        double getVisibilityThreshold();

        View getVisibilityView();

        void onVisibilityChanged(boolean z10);
    }

    private r() {
    }

    /* access modifiers changed from: private */
    public static final void h(a aVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = f51599b;
        if (!copyOnWriteArrayList.contains(aVar)) {
            copyOnWriteArrayList.add(aVar);
        }
        if (copyOnWriteArrayList.size() == 1) {
            f51598a.p();
        }
    }

    private final void i(View view, Function1 function1) {
        if (view == null) {
            return;
        }
        if (view.getWindowVisibility() == 0) {
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect) && view.isShown()) {
                double height = ((double) rect.height()) * ((double) rect.width());
                double height2 = ((double) view.getHeight()) * ((double) view.getWidth());
                if (height2 > 0.0d) {
                    double d11 = (height * ((double) 100)) / height2;
                    if (function1 != null) {
                        function1.invoke(Double.valueOf(d11));
                    }
                } else if (function1 != null) {
                    function1.invoke(Double.valueOf(0.0d));
                }
            } else if (function1 != null) {
                function1.invoke(Double.valueOf(0.0d));
            }
        } else if (function1 != null) {
            function1.invoke(Double.valueOf(0.0d));
        }
    }

    private final void k() {
        f51600c.removeCallbacks(f51601d);
        for (a aVar : f51599b) {
            f51598a.i(aVar.getVisibilityView(), new m(aVar));
        }
        if (!f51599b.isEmpty()) {
            f51600c.postDelayed(f51601d, 500);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit l(a aVar, double d11) {
        if (d11 >= aVar.getVisibilityThreshold()) {
            aVar.onVisibilityChanged(true);
        } else {
            aVar.onVisibilityChanged(false);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void m() {
        f51598a.k();
    }

    /* access modifiers changed from: private */
    public static final void o(a aVar) {
        f51599b.remove(aVar);
    }

    /* access modifiers changed from: private */
    public static final void q() {
        f51598a.k();
    }

    /* access modifiers changed from: private */
    public static final void s() {
        f51600c.removeCallbacks(f51601d);
    }

    public final void g(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f51600c.post(new n(aVar));
    }

    public final boolean j(View view) {
        if (view == null || view.getWindowVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        if (!view.getGlobalVisibleRect(rect) || !view.isShown()) {
            return false;
        }
        double height = ((double) rect.height()) * ((double) rect.width());
        double height2 = ((double) view.getHeight()) * ((double) view.getWidth());
        if (height2 > 0.0d && (height * ((double) 100)) / height2 > 0.0d) {
            return true;
        }
        return false;
    }

    public final void n(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f51600c.post(new o(aVar));
    }

    public final void p() {
        f51600c.post(new p());
    }

    public final void r() {
        f51600c.post(new q());
    }
}
