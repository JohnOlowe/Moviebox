/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.widget.e;
import com.transsion.baseui.widget.f$a;
import com.transsion.baseui.widget.f$b;
import com.transsion.baseui.widget.f$c;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    private final String a;
    private Context b;
    private View c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private GestureDetector h;
    private f$a i;
    private boolean j;
    private View k;
    private final GestureDetector.OnGestureListener l;

    public f(Context context, View view) {
        Object object = f.class.getSimpleName();
        this.a = object;
        this.d = true;
        this.l = object = new f$c(this);
        this.b = context;
        this.c = view;
        this.m();
    }

    public static /* synthetic */ boolean a(f f9, View view, MotionEvent motionEvent) {
        return com.transsion.baseui.widget.f.n(f9, view, motionEvent);
    }

    public static final /* synthetic */ f$a b(f f9) {
        return f9.i;
    }

    public static final /* synthetic */ boolean c(f f9) {
        return f9.j;
    }

    public static final /* synthetic */ View d(f f9) {
        return f9.k;
    }

    public static final /* synthetic */ boolean e(f f9) {
        return f9.d;
    }

    public static final /* synthetic */ boolean f(f f9) {
        return f9.e;
    }

    public static final /* synthetic */ boolean g(f f9) {
        return f9.g;
    }

    public static final /* synthetic */ boolean h(f f9) {
        return f9.f;
    }

    public static final /* synthetic */ void i(f f9, boolean bl) {
        f9.e = bl;
    }

    public static final /* synthetic */ void j(f f9, boolean bl) {
        f9.g = bl;
    }

    public static final /* synthetic */ void k(f f9, boolean bl) {
        f9.f = bl;
    }

    private final void m() {
        Object object = this.b;
        GestureDetector.OnGestureListener onGestureListener = this.l;
        Object object2 = new GestureDetector((Context)object, onGestureListener);
        this.h = object2;
        object2 = this.c;
        Intrinsics.e(object2);
        object = new e(this);
        ((View)object2).setOnTouchListener((View.OnTouchListener)object);
        object2 = this.h;
        Intrinsics.e(object2);
        object = new f$b(this);
        ((GestureDetector)object2).setOnDoubleTapListener((GestureDetector.OnDoubleTapListener)object);
    }

    private static final boolean n(f object, View object2, MotionEvent motionEvent) {
        int n8;
        int n9 = motionEvent.getAction();
        if (n9 == (n8 = 1) || n9 == (n8 = 3)) {
            object2 = ((f)object).i;
            if (object2 != null) {
                object2.e();
            }
            n9 = 0;
            object2 = null;
            ((f)object).g = false;
            ((f)object).f = false;
            ((f)object).e = false;
        }
        object = ((f)object).h;
        Intrinsics.e(object);
        return ((GestureDetector)object).onTouchEvent(motionEvent);
    }

    public final void l(boolean bl) {
        this.d = bl;
    }

    public final boolean o(int n8) {
        int n9 = y.e() / 2;
        n8 = n8 < n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean p(View view, int n8) {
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

    public final boolean q(int n8) {
        int n9 = y.e() / 2;
        n8 = n8 > n9 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean r(View view, int n8) {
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

    public final void s(f$a f$a) {
        this.i = f$a;
    }
}

