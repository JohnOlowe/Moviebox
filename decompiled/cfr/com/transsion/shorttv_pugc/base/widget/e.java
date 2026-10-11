/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.blankj.utilcode.util.y;
import com.transsion.shorttv_pugc.base.widget.d;
import com.transsion.shorttv_pugc.base.widget.e$a;
import com.transsion.shorttv_pugc.base.widget.e$b;
import com.transsion.shorttv_pugc.base.widget.e$c;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    private final String a;
    private Context b;
    private View c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private GestureDetector h;
    private e$a i;
    private boolean j;
    private View k;
    private final GestureDetector.OnGestureListener l;

    public e(Context context, View view) {
        Object object = e.class.getSimpleName();
        this.a = object;
        this.d = true;
        this.l = object = new e$c(this);
        this.b = context;
        this.c = view;
        this.l();
    }

    public static /* synthetic */ boolean a(e e9, View view, MotionEvent motionEvent) {
        return com.transsion.shorttv_pugc.base.widget.e.m(e9, view, motionEvent);
    }

    public static final /* synthetic */ e$a b(e e9) {
        return e9.i;
    }

    public static final /* synthetic */ boolean c(e e9) {
        return e9.j;
    }

    public static final /* synthetic */ View d(e e9) {
        return e9.k;
    }

    public static final /* synthetic */ boolean e(e e9) {
        return e9.d;
    }

    public static final /* synthetic */ boolean f(e e9) {
        return e9.e;
    }

    public static final /* synthetic */ boolean g(e e9) {
        return e9.g;
    }

    public static final /* synthetic */ boolean h(e e9) {
        return e9.f;
    }

    public static final /* synthetic */ void i(e e9, boolean bl) {
        e9.e = bl;
    }

    public static final /* synthetic */ void j(e e9, boolean bl) {
        e9.g = bl;
    }

    public static final /* synthetic */ void k(e e9, boolean bl) {
        e9.f = bl;
    }

    private final void l() {
        Object object = this.b;
        GestureDetector.OnGestureListener onGestureListener = this.l;
        Object object2 = new GestureDetector((Context)object, onGestureListener);
        this.h = object2;
        object2 = this.c;
        Intrinsics.e(object2);
        object = new d(this);
        ((View)object2).setOnTouchListener((View.OnTouchListener)object);
        object2 = this.h;
        Intrinsics.e(object2);
        object = new e$b(this);
        ((GestureDetector)object2).setOnDoubleTapListener((GestureDetector.OnDoubleTapListener)object);
    }

    private static final boolean m(e object, View object2, MotionEvent motionEvent) {
        int n8;
        int n9 = motionEvent.getAction();
        if (n9 == (n8 = 1) || n9 == (n8 = 3)) {
            object2 = ((e)object).i;
            if (object2 != null) {
                object2.e();
            }
            n9 = 0;
            object2 = null;
            ((e)object).g = false;
            ((e)object).f = false;
            ((e)object).e = false;
        }
        object = ((e)object).h;
        Intrinsics.e(object);
        return ((GestureDetector)object).onTouchEvent(motionEvent);
    }

    public final boolean n(int n8) {
        int n9 = y.e() / 2;
        n8 = n8 < n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean o(View view, int n8) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n9 = view.getMeasuredWidth() / 2;
        if (n8 < n9) {
            n9 = 1;
        } else {
            n9 = 0;
            view = null;
        }
        return n9;
    }

    public final boolean p(int n8) {
        int n9 = y.e() / 2;
        n8 = n8 > n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean q(View view, int n8) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        int n9 = view.getMeasuredWidth() / 2;
        if (n8 > n9) {
            n9 = 1;
        } else {
            n9 = 0;
            view = null;
        }
        return n9;
    }

    public final void r(e$a e$a) {
        this.i = e$a;
    }
}

