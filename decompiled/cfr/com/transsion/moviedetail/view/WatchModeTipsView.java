/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.view;

import ak.t;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import cn.z;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetail.R$layout;
import com.transsion.moviedetail.view.v;
import com.transsion.moviedetail.view.w;
import com.transsion.moviedetail.view.x;
import com.transsion.moviedetail.view.y;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class WatchModeTipsView
extends ConstraintLayout {
    private z a;
    private boolean b;
    private final Lazy c;

    public WatchModeTipsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public WatchModeTipsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public WatchModeTipsView(Context object, AttributeSet attributeSet, int n8) {
        boolean bl;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.b = bl = com.transsion.baselib.report.launch.b.a.b().getBoolean("watch_mode_tips", false);
        this.n();
        object = new v(this);
        this.c = object = LazyKt.b((Function0)object);
    }

    private final Runnable getDelayShow() {
        return (Runnable)this.c.getValue();
    }

    public static /* synthetic */ Unit h(WatchModeTipsView watchModeTipsView, View view) {
        return WatchModeTipsView.p(watchModeTipsView, view);
    }

    public static /* synthetic */ Runnable i(WatchModeTipsView watchModeTipsView) {
        return WatchModeTipsView.l(watchModeTipsView);
    }

    public static /* synthetic */ Unit j(WatchModeTipsView watchModeTipsView, View view) {
        return WatchModeTipsView.o(watchModeTipsView, view);
    }

    public static /* synthetic */ void k(WatchModeTipsView watchModeTipsView) {
        WatchModeTipsView.m(watchModeTipsView);
    }

    private static final Runnable l(WatchModeTipsView watchModeTipsView) {
        y y8 = new y(watchModeTipsView);
        return y8;
    }

    private static final void m(WatchModeTipsView watchModeTipsView) {
        jg.c.k(watchModeTipsView);
        com.transsion.baselib.report.launch.b.a.b().putBoolean("watch_mode_tips", true);
    }

    private final void n() {
        Object object = this.getContext();
        int n8 = R$layout.layout_watch_mode_tips;
        this.a = object = z.a(View.inflate((Context)object, n8, this));
        if (object != null) {
            AppCompatTextView appCompatTextView = ((z)object).c;
            String string2 = "goWatchTv";
            Intrinsics.g(appCompatTextView, string2);
            w w8 = new w(this);
            int n9 = 1;
            long l8 = 0L;
            jg.c.c(appCompatTextView, l8, w8, n9, null);
            ImageView imageView = ((z)object).b;
            object = "closeWatchTv";
            Intrinsics.g(imageView, (String)object);
            x x8 = new x(this);
            int n10 = 1;
            long l9 = 0L;
            jg.c.c(imageView, l9, x8, n10, null);
        }
    }

    private static final Unit o(WatchModeTipsView watchModeTipsView, View object) {
        Intrinsics.h(object, "it");
        object = TheRouter.c("/profile/watch_option");
        Context context = watchModeTipsView.getContext();
        Navigator.x((Navigator)object, context, null, 2, null);
        jg.c.g(watchModeTipsView);
        return Unit.a;
    }

    private static final Unit p(WatchModeTipsView watchModeTipsView, View view) {
        Intrinsics.h(view, "it");
        jg.c.g(watchModeTipsView);
        return Unit.a;
    }

    public final void checkShow() {
        Object object;
        boolean bl = this.b;
        if (!bl && !(bl = ((t)(object = t.a)).b())) {
            object = this.getDelayShow();
            this.removeCallbacks((Runnable)object);
            object = this.getDelayShow();
            this.post((Runnable)object);
            return;
        }
        jg.c.g(this);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable2 = this.getDelayShow();
        this.removeCallbacks(runnable2);
    }
}

