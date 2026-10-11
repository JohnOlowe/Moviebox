package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.widget.TextView;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j1 {

    /* renamed from: a  reason: collision with root package name */
    private final TextView f57955a;

    /* renamed from: b  reason: collision with root package name */
    private final TextView f57956b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public long f57957c;

    /* renamed from: d  reason: collision with root package name */
    private int f57958d = 1;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f57959e = new h1(this);

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f57960f = new i1(this);

    /* compiled from: source */
    public static final class a implements Animator.AnimatorListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j1 f57961a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ TextView f57962b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f57963c;

        a(j1 j1Var, TextView textView, String str) {
            this.f57961a = j1Var;
            this.f57962b = textView;
            this.f57963c = str;
        }

        public void onAnimationCancel(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationEnd(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationRepeat(Animator animator) {
            Intrinsics.h(animator, "animation");
        }

        public void onAnimationStart(Animator animator) {
            Intrinsics.h(animator, "animation");
            this.f57961a.f57957c = System.currentTimeMillis();
            TextView textView = this.f57962b;
            if (textView != null) {
                c.k(textView);
            }
            TextView textView2 = this.f57962b;
            if (textView2 != null) {
                textView2.setText(this.f57963c);
            }
        }
    }

    public j1(TextView textView, TextView textView2) {
        this.f57955a = textView;
        this.f57956b = textView2;
    }

    /* access modifiers changed from: private */
    public static final void e(j1 j1Var) {
        TextView textView = j1Var.f57955a;
        if (textView != null) {
            c.g(textView);
        }
    }

    /* access modifiers changed from: private */
    public static final void f(j1 j1Var) {
        TextView textView = j1Var.f57956b;
        if (textView != null) {
            c.g(textView);
        }
    }

    private final void g(String str, long j11, TextView textView, long j12, Runnable runnable) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, "alpha", new float[]{0.0f, 1.0f});
        ofFloat.setDuration(500);
        if (textView != null) {
            c.g(textView);
        }
        ofFloat.addListener(new a(this, textView, str));
        ofFloat.setStartDelay(j11);
        ofFloat.start();
        if (j12 > 0 && textView != null) {
            textView.postDelayed(runnable, j12);
        }
    }

    public static /* synthetic */ void i(j1 j1Var, String str, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j11 = 3000;
        }
        j1Var.h(str, j11);
    }

    public final void d() {
        TextView textView = this.f57955a;
        if (textView != null) {
            c.g(textView);
        }
        TextView textView2 = this.f57956b;
        if (textView2 != null) {
            c.g(textView2);
        }
    }

    public final void h(String str, long j11) {
        long j12;
        TextView textView;
        TextView textView2;
        Runnable runnable;
        Intrinsics.h(str, "content");
        TextView textView3 = this.f57955a;
        int i11 = 2;
        if (textView3 == null || !c.i(textView3) || (textView = this.f57956b) == null || !c.i(textView)) {
            TextView textView4 = this.f57955a;
            if (textView4 == null || !c.i(textView4)) {
                this.f57958d = 1;
                g(str, 0, this.f57955a, j11, this.f57959e);
                return;
            }
            if (System.currentTimeMillis() - this.f57957c < 500) {
                j12 = 500;
            } else {
                j12 = 0;
            }
            this.f57958d = 2;
            g(str, j12, this.f57956b, j11, this.f57960f);
            return;
        }
        int i12 = this.f57958d;
        if (i12 == 1) {
            textView2 = this.f57956b;
        } else {
            textView2 = this.f57955a;
        }
        TextView textView5 = textView2;
        if (i12 == 1) {
            runnable = this.f57960f;
        } else {
            runnable = this.f57959e;
        }
        Runnable runnable2 = runnable;
        textView5.removeCallbacks(runnable2);
        g(str, 0, textView5, j11, runnable2);
        if (this.f57958d != 1) {
            i11 = 1;
        }
        this.f57958d = i11;
    }
}
