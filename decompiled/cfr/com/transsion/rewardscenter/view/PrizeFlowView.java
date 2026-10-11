/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.view;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tn.lib.widget.R$mipmap;
import com.transsion.rewardscenter.view.PrizeFlowView$a;
import com.transsion.rewardscenterapi.PrizeFlow;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import xp.a;
import xp.b;
import xp.c;

public final class PrizeFlowView
extends FrameLayout {
    public static final int $stable;
    public static final PrizeFlowView$a Companion;
    private final vp.f a;
    private final vp.f b;
    private vp.f c;
    private vp.f d;
    private List e;
    private int f;
    private boolean g;
    private final DecelerateInterpolator h;
    private final Handler i;
    private final Runnable j;
    private final Runnable k;

    static {
        PrizeFlowView$a prizeFlowView$a;
        Companion = prizeFlowView$a = new PrizeFlowView$a(null);
        $stable = 8;
    }

    public PrizeFlowView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public PrizeFlowView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public PrizeFlowView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = vp.f.c(LayoutInflater.from((Context)object));
        String string2 = "inflate(...)";
        Intrinsics.g(object2, string2);
        this.a = object2;
        object = vp.f.c(LayoutInflater.from((Context)object));
        Intrinsics.g(object, string2);
        this.b = object;
        this.c = object2;
        this.d = object;
        this.e = object = CollectionsKt.l();
        this.h = object = new DecelerateInterpolator();
        object2 = Looper.getMainLooper();
        this.i = object = new Handler((Looper)object2);
        this.j = object = new a(this);
        this.k = object = new b(this);
        this.setClipChildren(true);
    }

    public /* synthetic */ PrizeFlowView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(PrizeFlowView prizeFlowView, float f9) {
        PrizeFlowView.i(prizeFlowView, f9);
    }

    public static /* synthetic */ void b(PrizeFlowView prizeFlowView) {
        PrizeFlowView.j(prizeFlowView);
    }

    public static /* synthetic */ void c(PrizeFlowView prizeFlowView) {
        PrizeFlowView.l(prizeFlowView);
    }

    private final void d(View view) {
        Object object = view.getParent();
        int n8 = object instanceof ViewGroup;
        object = n8 != 0 ? (ViewGroup)object : null;
        if (object != null) {
            ((ViewGroup)object).removeView(view);
        }
        n8 = -1;
        object = new FrameLayout.LayoutParams(n8, n8);
        this.addView(view, (ViewGroup.LayoutParams)object);
    }

    private final void e(vp.f object, PrizeFlow object2) {
        Object object3 = ((vp.f)object).d;
        Object object4 = ((PrizeFlow)object2).getUserName();
        object4 = this.f((String)object4);
        ((TextView)object3).setText((CharSequence)object4);
        object3 = ((vp.f)object).c;
        object4 = ((PrizeFlow)object2).getPrizeName();
        ((TextView)object3).setText((CharSequence)object4);
        object3 = ej.f.a;
        object4 = this.getContext();
        Intrinsics.g(object4, "getContext(...)");
        object3 = ((f$a)object3).m((Context)object4);
        object2 = ((PrizeFlow)object2).getAvatar();
        object2 = ((f$b)object3).g((String)object2);
        int n8 = R$mipmap.profile_default_avatar;
        object2 = ((f$b)object2).i(n8);
        object = ((vp.f)object).b;
        Intrinsics.g(object, "ivAvatar");
        ((f$b)object2).d((ImageView)object);
    }

    private final String f(String string2) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            int n9;
            n8 = string2.length();
            if (n8 <= (n9 = 3)) {
                return string2;
            }
            String string3 = StringsKt.y1(string2, 2);
            n9 = Math.min(string2.length() - n9, 6);
            String string4 = StringsKt.M("*", n9);
            char c9 = StringsKt.w1(string2);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(string4);
            stringBuilder.append(c9);
            return stringBuilder.toString();
        }
        return "";
    }

    private final void g() {
        this.g = true;
        Handler handler = this.i;
        Runnable runnable2 = this.j;
        handler.postDelayed(runnable2, 3000L);
    }

    private final void h() {
        float f9 = this.getHeight();
        ViewPropertyAnimator viewPropertyAnimator = this.c.b().animate();
        float f10 = -f9;
        viewPropertyAnimator = viewPropertyAnimator.translationY(f10);
        long l8 = 400L;
        viewPropertyAnimator = viewPropertyAnimator.setDuration(l8);
        DecelerateInterpolator decelerateInterpolator = this.h;
        viewPropertyAnimator.setInterpolator(decelerateInterpolator).start();
        viewPropertyAnimator = this.d.b().animate().translationY(0.0f).setDuration(l8);
        Object object = this.h;
        viewPropertyAnimator = viewPropertyAnimator.setInterpolator((TimeInterpolator)object);
        object = new c(this, f9);
        viewPropertyAnimator.withEndAction((Runnable)object).start();
    }

    private static final void i(PrizeFlowView prizeFlowView, float f9) {
        int n8 = prizeFlowView.g;
        if (n8 == 0) {
            return;
        }
        n8 = prizeFlowView.f + 1;
        int n9 = prizeFlowView.e.size();
        n8 %= n9;
        prizeFlowView.f = n8++;
        vp.f f10 = prizeFlowView.c;
        List list2 = prizeFlowView.e;
        int n10 = list2.size();
        Object object = (PrizeFlow)list2.get(n8 %= n10);
        prizeFlowView.e(f10, (PrizeFlow)object);
        prizeFlowView.c.b().setTranslationY(f9);
        vp.f f11 = prizeFlowView.c;
        prizeFlowView.c = object = prizeFlowView.d;
        prizeFlowView.d = f11;
        prizeFlowView.g();
    }

    private static final void j(PrizeFlowView prizeFlowView) {
        Object object = prizeFlowView.a;
        prizeFlowView.c = object;
        Object object2 = prizeFlowView.b;
        prizeFlowView.d = object2;
        object2 = prizeFlowView.e;
        int n8 = prizeFlowView.f;
        object2 = (PrizeFlow)object2.get(n8);
        prizeFlowView.e((vp.f)object, (PrizeFlow)object2);
        object = prizeFlowView.c.b();
        object2 = null;
        ((View)object).setTranslationY(0.0f);
        object = prizeFlowView.e;
        int n9 = object.size();
        int n10 = 2;
        float f9 = 2.8E-45f;
        if (n9 >= n10) {
            object = prizeFlowView.d;
            object2 = prizeFlowView.e;
            n8 = prizeFlowView.f + 1;
            int n11 = object2.size();
            object2 = (PrizeFlow)object2.get(n8 %= n11);
            prizeFlowView.e((vp.f)object, (PrizeFlow)object2);
            object = prizeFlowView.d.b();
            n10 = prizeFlowView.getMeasuredHeight();
            f9 = n10;
            ((View)object).setTranslationY(f9);
            prizeFlowView.g();
        }
    }

    private final void k() {
        this.g = false;
        Object object = this.k;
        this.removeCallbacks((Runnable)object);
        object = this.i;
        Runnable runnable2 = this.j;
        ((Handler)object).removeCallbacks(runnable2);
        this.a.b().animate().cancel();
        this.b.b().animate().cancel();
    }

    private static final void l(PrizeFlowView prizeFlowView) {
        prizeFlowView.h();
    }

    public final void destroy() {
        this.k();
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object object = this.e;
        boolean bl = object.isEmpty();
        if (!bl && !(bl = this.g)) {
            object = this.k;
            this.post((Runnable)object);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k();
    }

    public final void setPrizeFlows(List object) {
        Object object2 = "flows";
        Intrinsics.h(object, (String)object2);
        int n8 = object.isEmpty();
        if (n8 != 0) {
            return;
        }
        this.k();
        this.e = object;
        this.f = 0;
        this.removeAllViews();
        object2 = this.a.b();
        String string2 = "getRoot(...)";
        Intrinsics.g(object2, string2);
        this.d((View)object2);
        int n9 = object.size();
        n8 = 2;
        if (n9 >= n8) {
            object = this.b.b();
            Intrinsics.g(object, string2);
            this.d((View)object);
        }
        object = this.k;
        this.post((Runnable)object);
    }
}

