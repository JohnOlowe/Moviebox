/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.r;
import com.transsion.ad.strategy.r$a;
import com.transsion.ad.strategy.r$a$a;
import ji.d0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import vi.c;
import vi.d;
import vi.e;
import vi.f;

public final class SwipeUpOrTapForDetailsView
extends FrameLayout
implements r$a {
    private final d0 a;
    private AnimatorSet b;
    private Runnable c;
    private String d;

    public SwipeUpOrTapForDetailsView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public SwipeUpOrTapForDetailsView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public SwipeUpOrTapForDetailsView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = d0.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        this.d = "";
    }

    public /* synthetic */ SwipeUpOrTapForDetailsView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView) {
        SwipeUpOrTapForDetailsView.f(swipeUpOrTapForDetailsView);
    }

    public static /* synthetic */ void b(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView) {
        SwipeUpOrTapForDetailsView.e(swipeUpOrTapForDetailsView);
    }

    public static /* synthetic */ void c(View view, ValueAnimator valueAnimator) {
        SwipeUpOrTapForDetailsView.i(view, valueAnimator);
    }

    public static /* synthetic */ void d(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView, View view, ImageView imageView) {
        SwipeUpOrTapForDetailsView.h(swipeUpOrTapForDetailsView, view, imageView);
    }

    private static final void e(SwipeUpOrTapForDetailsView object) {
        object = ((SwipeUpOrTapForDetailsView)object).b;
        if (object != null) {
            ((AnimatorSet)object).resume();
        }
    }

    private static final void f(SwipeUpOrTapForDetailsView object) {
        object = ((SwipeUpOrTapForDetailsView)object).b;
        if (object != null) {
            ((AnimatorSet)object).pause();
        }
    }

    private final void g(View view, ImageView imageView) {
        e e9 = new e(this, view, imageView);
        this.c = e9;
        view.post(e9);
    }

    private static final void h(SwipeUpOrTapForDetailsView swipeUpOrTapForDetailsView, View object, ImageView object2) {
        int n8 = 2;
        int n9 = 0;
        swipeUpOrTapForDetailsView.c = null;
        Animator animator2 = swipeUpOrTapForDetailsView.b;
        if (animator2 != null) {
            ((AnimatorSet)animator2).cancel();
        }
        n9 = ((View)object).getHeight();
        int n10 = n9 + 100;
        animator2 = ValueAnimator.ofInt(n9, n10);
        long l8 = 1000L;
        ((ValueAnimator)animator2).setDuration(l8);
        int n11 = -1;
        ((ValueAnimator)animator2).setRepeatCount(n11);
        ((ValueAnimator)animator2).setRepeatMode(n8);
        Object object3 = new f((View)object);
        ((ValueAnimator)animator2).addUpdateListener((ValueAnimator.AnimatorUpdateListener)object3);
        float f9 = ((View)object2).getWidth();
        float f10 = 4;
        f9 *= f10;
        f10 = 5;
        ((View)object2).setPivotX(f9 /= f10);
        f9 = (float)((View)object2).getHeight() / 2.0f;
        ((View)object2).setPivotY(f9);
        object = View.ROTATION;
        Object object4 = object3 = (Object)new float[n8];
        object4[0] = 0.0f;
        object4[1] = 50.0f;
        object = ObjectAnimator.ofFloat(object2, object, (float[])object3);
        ((ObjectAnimator)object).setDuration(l8);
        ((ValueAnimator)object).setRepeatCount(n11);
        ((ValueAnimator)object).setRepeatMode(n8);
        object2 = new AnimatorSet();
        Animator[] animatorArray = new Animator[n8];
        animatorArray[0] = animator2;
        animatorArray[1] = object;
        ((AnimatorSet)object2).playTogether(animatorArray);
        ((AnimatorSet)object2).start();
        swipeUpOrTapForDetailsView.b = object2;
    }

    private static final void i(View view, ValueAnimator object) {
        Intrinsics.h(object, "animation");
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Int");
        int n8 = (Integer)object;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = n8;
        view.setLayoutParams(layoutParams);
        view.requestLayout();
    }

    public final void close() {
        Object object;
        Runnable runnable2 = this.c;
        if (runnable2 != null) {
            object = this.a.b;
            ((View)object).removeCallbacks(runnable2);
        }
        runnable2 = null;
        this.c = null;
        object = this.b;
        if (object != null) {
            ((AnimatorSet)object).cancel();
        }
        this.b = null;
    }

    public double getVisibilityThreshold() {
        return r$a$a.a(this);
    }

    public View getVisibilityView() {
        return this;
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.close();
        r.a.n(this);
    }

    public void onVisibilityChanged(boolean bl) {
        boolean bl2 = true;
        if (bl) {
            Object object = this.b;
            if (object != null && (bl = ((Animator)object).isPaused()) == bl2) {
                object = new c(this);
                this.post((Runnable)object);
            }
        } else {
            Object object = this.b;
            if (object != null && (bl = ((AnimatorSet)object).isRunning()) == bl2) {
                object = new d(this);
                this.post((Runnable)object);
            }
        }
    }

    public final void open() {
        boolean bl;
        Object object = com.transsion.ad.scene.a.a;
        Object object2 = this.d;
        boolean bl2 = ((a)object).v((String)object2);
        if (!bl2) {
            return;
        }
        object = this.b;
        if (object != null && (bl2 = ((AnimatorSet)object).isRunning()) == (bl = true)) {
            return;
        }
        object = this.c;
        if (object != null) {
            object2 = this.a.b;
            ((View)object2).removeCallbacks((Runnable)object);
        }
        object = this.a.b;
        Intrinsics.g(object, "ArcViewGroup");
        object2 = this.a.c;
        Intrinsics.g(object2, "ivIndicator");
        this.g((View)object, (ImageView)object2);
    }

    public final void setSceneID(String string2) {
        Intrinsics.h(string2, "sceneId");
        this.d = string2;
        a a9 = com.transsion.ad.scene.a.a;
        int n8 = a9.v(string2);
        if (n8 != 0) {
            r.a.g(this);
            n8 = 0;
            string2 = null;
            this.setVisibility(0);
        } else {
            n8 = 8;
            this.setVisibility(n8);
        }
    }
}

