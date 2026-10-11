/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;
import com.transsion.postdetail.layer.local.h1;
import com.transsion.postdetail.layer.local.i1;
import com.transsion.postdetail.layer.local.j1$a;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class j1 {
    private final TextView a;
    private final TextView b;
    private long c;
    private int d;
    private final Runnable e;
    private final Runnable f;

    public j1(TextView object, TextView textView) {
        this.a = object;
        this.b = textView;
        this.d = 1;
        this.e = object = new h1(this);
        this.f = object = new i1(this);
    }

    public static /* synthetic */ void a(j1 j12) {
        j1.f(j12);
    }

    public static /* synthetic */ void b(j1 j12) {
        j1.e(j12);
    }

    public static final /* synthetic */ void c(j1 j12, long l8) {
        j12.c = l8;
    }

    private static final void e(j1 object) {
        object = ((j1)object).a;
        if (object != null) {
            jg.c.g((View)object);
        }
    }

    private static final void f(j1 object) {
        object = ((j1)object).b;
        if (object != null) {
            jg.c.g((View)object);
        }
    }

    private final void g(String string2, long l8, TextView textView, long l9, Runnable runnable2) {
        int n8 = 2;
        Object object = new float[n8];
        object[0] = 0.0f;
        object[1] = 1.0f;
        Object object2 = "alpha";
        object = ObjectAnimator.ofFloat((Object)textView, (String)object2, (float[])object);
        long l10 = 500L;
        ((ObjectAnimator)object).setDuration(l10);
        if (textView != null) {
            jg.c.g(textView);
        }
        object2 = new j1$a(this, textView, string2);
        ((Animator)object).addListener((Animator.AnimatorListener)object2);
        ((Animator)object).setStartDelay(l8);
        ((ObjectAnimator)object).start();
        long l11 = 0L;
        long l12 = l9 == l11 ? 0 : (l9 < l11 ? -1 : 1);
        if (l12 > 0 && textView != null) {
            textView.postDelayed(runnable2, l9);
        }
    }

    public static /* synthetic */ void i(j1 j12, String string2, long l8, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            l8 = 3000L;
        }
        j12.h(string2, l8);
    }

    public final void d() {
        TextView textView = this.a;
        if (textView != null) {
            jg.c.g(textView);
        }
        if ((textView = this.b) != null) {
            jg.c.g(textView);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void h(String string2, long l8) {
        int n8;
        Intrinsics.h(string2, "content");
        Object object = this.a;
        int n9 = 2;
        int n10 = 1;
        if (object != null && (n8 = jg.c.i((View)object)) == n10 && (object = this.b) != null && (n8 = jg.c.i((View)object)) == n10) {
            n8 = this.d;
            TextView textView = n8 == n10 ? this.b : this.a;
            TextView textView2 = textView;
            object = n8 == n10 ? this.f : this.e;
            Object object2 = object;
            textView2.removeCallbacks((Runnable)object);
            long l9 = 0L;
            object = this;
            this.g(string2, l9, textView2, l8, (Runnable)object2);
            n8 = this.d;
            if (n8 != n10) {
                n9 = n10;
            }
            this.d = n9;
            return;
        }
        object = this.a;
        if (object != null && (n8 = jg.c.i((View)object)) == n10) {
            long l10 = System.currentTimeMillis();
            long l11 = this.c;
            long l12 = (l10 -= l11) - (l11 = 500L);
            n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            l10 = n8 < 0 ? l11 : 0L;
            this.d = n9;
            TextView textView = this.b;
            Runnable runnable2 = this.f;
            object = this;
            this.g(string2, l10, textView, l8, runnable2);
            return;
        }
        this.d = n10;
        TextView textView = this.a;
        Runnable runnable3 = this.e;
        long l13 = 0L;
        object = this;
        this.g(string2, l13, textView, l8, runnable3);
    }
}

