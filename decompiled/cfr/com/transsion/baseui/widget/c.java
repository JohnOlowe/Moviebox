/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.transsion.baseui.widget.a;
import com.transsion.baseui.widget.c$a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

public final class c
extends ImageSpan {
    private final int a;
    private final WeakReference b;
    private final WeakReference c;
    private Animatable d;
    private Rect e;
    private final Handler f;
    private Runnable g;
    private boolean h;
    private final c$a i;
    private ViewTreeObserver j;
    private final ViewTreeObserver.OnPreDrawListener k;

    public c(Drawable drawable2, TextView object, int n8, int n9) {
        Object object2;
        String string2 = "drawable";
        Intrinsics.h(drawable2, string2);
        super(drawable2, n8);
        this.a = n9;
        if (object != null) {
            object2 = new WeakReference(object);
        } else {
            n8 = 0;
            object2 = null;
        }
        this.b = object2;
        object2 = new WeakReference(drawable2);
        this.c = object2;
        Object object3 = Looper.getMainLooper();
        this.f = object2 = new Handler((Looper)object3);
        this.i = object2 = new c$a(this, (TextView)object);
        this.k = object3 = new a(this, (TextView)object);
        boolean bl = drawable2 instanceof Animatable;
        if (bl) {
            object = drawable2;
            this.d = object = (Animatable)((Object)drawable2);
            drawable2.setCallback((Drawable.Callback)object2);
            this.l();
            this.j();
        }
    }

    public static /* synthetic */ boolean a(c c9, TextView textView) {
        return com.transsion.baseui.widget.c.i(c9, textView);
    }

    public static final /* synthetic */ Rect b(c c9) {
        return c9.e;
    }

    public static final /* synthetic */ Handler c(c c9) {
        return c9.f;
    }

    public static final /* synthetic */ Runnable d(c c9) {
        return c9.g;
    }

    public static final /* synthetic */ boolean e(c c9) {
        return c9.h;
    }

    public static final /* synthetic */ void f(c c9, Runnable runnable2) {
        c9.g = runnable2;
    }

    private final void g(Drawable object) {
        c$a c$a;
        boolean bl = object instanceof Animatable;
        if (!bl) {
            return;
        }
        Drawable.Callback callback = ((Drawable)object).getCallback();
        bl = Intrinsics.c(callback, c$a = this.i);
        if (!bl) {
            callback = this.i;
            ((Drawable)object).setCallback(callback);
        }
        if (!(bl = (object = (Animatable)object).isRunning())) {
            object.start();
        }
    }

    private final TextView h() {
        Object object = this.b;
        object = object != null ? (TextView)((Reference)object).get() : null;
        return object;
    }

    private static final boolean i(c c9, TextView textView) {
        Drawable drawable2 = (Drawable)c9.c.get();
        int n8 = drawable2 instanceof Animatable;
        if (n8 != 0) {
            boolean bl;
            Object object = drawable2;
            object = (Animatable)((Object)drawable2);
            n8 = object.isRunning();
            if (n8 == 0 && (n8 = c9.h) == 0 && textView != null && (n8 = textView.getVisibility()) == 0 && (bl = textView.isShown())) {
                c9.g(drawable2);
            }
        }
        return true;
    }

    private final void j() {
        Object object = this.h();
        if (object != null && (object = ((View)object).getViewTreeObserver()) != null) {
            boolean bl = ((ViewTreeObserver)object).isAlive();
            if (!bl) {
                object = null;
            }
            if (object != null) {
                this.j = object;
                ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.k;
                ((ViewTreeObserver)object).addOnPreDrawListener(onPreDrawListener);
            }
        }
    }

    private final void l() {
        int n8;
        TextView textView;
        Object object = (Drawable)this.c.get();
        int n9 = object instanceof Animatable;
        if (n9 != 0 && (textView = this.h()) != null && (n9 = textView.getVisibility()) == 0 && (textView = this.h()) != null && (n9 = (int)(textView.isShown() ? 1 : 0)) == (n8 = 1) && (n9 = (int)((object = (Animatable)object).isRunning() ? 1 : 0)) == 0) {
            object.start();
        }
    }

    private final void n() {
        ViewTreeObserver viewTreeObserver = this.j;
        if (viewTreeObserver != null) {
            boolean bl = viewTreeObserver.isAlive();
            if (!bl) {
                viewTreeObserver = null;
            }
            if (viewTreeObserver != null) {
                ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.k;
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
        }
        this.j = null;
    }

    private final void o(float f9, int n8, int n9, int n10, Paint paint, Drawable drawable2) {
        Object object;
        n8 = this.getVerticalAlignment();
        if (n8 != 0) {
            n10 = 1;
            if (n8 != n10) {
                object = paint.getFontMetricsInt();
                n10 = ((Paint.FontMetricsInt)object).descent;
                n9 += n10;
                n8 = ((Paint.FontMetricsInt)object).ascent;
                n10 = (n10 - n8) / 2;
                n9 -= n10;
                object = drawable2.getBounds();
                n8 = ((Rect)object).height() / 2;
                n9 -= n8;
            } else {
                object = paint.getFontMetricsInt();
                Rect rect = drawable2.getBounds();
                n10 = rect.bottom;
                n9 -= n10;
                n8 = ((Paint.FontMetricsInt)object).descent;
                n9 += n8;
            }
        } else {
            object = drawable2.getBounds();
            n8 = ((Rect)object).bottom;
            n9 = n10 - n8;
        }
        int n11 = (int)f9;
        n10 = drawable2.getBounds().width() + n11;
        int n12 = drawable2.getBounds().height() + n9;
        this.e = object = new Rect(n11, n9, n10, n12);
    }

    /*
     * Unable to fully structure code
     */
    public void draw(Canvas var1_1, CharSequence var2_2, int var3_3, int var4_4, float var5_5, int var6_6, int var7_7, int var8_8, Paint var9_9) {
        block13: {
            var10_10 = this;
            Intrinsics.h(var1_1, "canvas");
            var11_11 = var2_2;
            Intrinsics.h(var2_2, "text");
            Intrinsics.h(var9_9, "paint");
            var13_13 = var12_12 = this.c.get();
            var13_13 = (Drawable)var12_12;
            if (var13_13 == null) {
                return;
            }
            var14_14 = this.h;
            if (var14_14 != 0) {
                var12_12 = this;
                var15_15 = var5_5;
                var16_17 = var6_6;
                var17_19 = var7_7;
                this.o(var5_5, var6_6, var7_7, var8_8, var9_9, (Drawable)var13_13);
                return;
            }
            var12_12 = this;
            var15_16 = var5_5;
            var16_18 = var6_6;
            var17_20 = var7_7;
            this.o(var5_5, var6_6, var7_7, var8_8, var9_9, (Drawable)var13_13);
            var14_14 = var13_13 instanceof Animatable;
            var18_21 = 1;
            var15_16 = 1.4E-45f;
            if (var14_14 == 0) break block13;
            var12_12 = this.h();
            if (var12_12 != null && (var14_14 = var12_12.getVisibility()) == 0 && (var12_12 = this.h()) != null && (var14_14 = (int)var12_12.isShown()) == var18_21) {
                var14_14 = var18_21;
                var19_22 = var15_16;
            } else {
                var14_14 = 0;
                var19_22 = 0.0f;
                var12_12 = null;
            }
            if (var14_14 != 0 && (var16_18 = (int)Intrinsics.c(var20_23 = var13_13.getCallback(), var21_24 = var10_10.i)) == 0) {
                var20_23 = var10_10.i;
                var13_13.setCallback((Drawable.Callback)var20_23);
            }
            if (var14_14 == 0) ** GOTO lbl-1000
            var20_23 = var13_13;
            var20_23 = (Animatable)var13_13;
            var17_20 = (int)var20_23.isRunning();
            if (var17_20 == 0) {
                var20_23.start();
            } else if (var14_14 == 0) {
                var12_12 = var13_13;
                var12_12 = (Animatable)var13_13;
                var16_18 = (int)var12_12.isRunning();
                if (var16_18 != 0) {
                    var12_12.stop();
                }
            }
        }
        var1_1.save();
        var14_14 = this.getVerticalAlignment();
        if (var14_14 != 0) {
            if (var14_14 != var18_21) {
                var12_12 = var9_9.getFontMetricsInt();
                var18_21 = var12_12.descent;
                var16_18 = var7_7 + var18_21;
                var14_14 = var12_12.ascent;
                var18_21 = (var18_21 - var14_14) / 2;
                var16_18 -= var18_21;
                var12_12 = var13_13.getBounds();
                var14_14 = var12_12.height() / 2;
                var16_18 -= var14_14;
            } else {
                var12_12 = var9_9.getFontMetricsInt();
                var11_11 = var13_13.getBounds();
                var18_21 = var11_11.bottom;
                var18_21 = var7_7 - var18_21;
                var14_14 = var12_12.descent;
                var16_18 = var18_21 + var14_14;
            }
        } else {
            var12_12 = var13_13.getBounds();
            var14_14 = var12_12.bottom;
            var16_18 = var8_8 - var14_14;
        }
        var19_22 = var16_18;
        var15_16 = var5_5;
        var1_1.translate(var5_5, var19_22);
        var13_13.draw(var1_1);
        var1_1.restore();
    }

    public int getSize(Paint object, CharSequence object2, int n8, int n9, Paint.FontMetricsInt fontMetricsInt) {
        int n10;
        Intrinsics.h(object, "paint");
        String string2 = "text";
        Intrinsics.h(object2, string2);
        object2 = (Drawable)this.c.get();
        if (object2 == null) {
            return 0;
        }
        object2 = ((Drawable)object2).getBounds();
        string2 = "getBounds(...)";
        Intrinsics.g(object2, string2);
        if (fontMetricsInt != null) {
            object = ((Paint)object).getFontMetricsInt();
            n8 = this.getVerticalAlignment();
            if (n8 != 0 && n8 != (n9 = 1)) {
                n8 = ((Rect)object2).height() / 2;
                n9 = ((Paint.FontMetricsInt)object).descent;
                n10 = ((Paint.FontMetricsInt)object).ascent;
                n9 = (n9 - n10) / 4;
                fontMetricsInt.ascent = n10 = -n8 - n9;
                fontMetricsInt.top = n10;
                fontMetricsInt.bottom = n8 -= n9;
                fontMetricsInt.descent = n8;
            } else {
                fontMetricsInt.ascent = n8 = ((Paint.FontMetricsInt)object).ascent;
                fontMetricsInt.descent = n8 = ((Paint.FontMetricsInt)object).descent;
                fontMetricsInt.top = n8 = ((Paint.FontMetricsInt)object).top;
                fontMetricsInt.bottom = n10 = ((Paint.FontMetricsInt)object).bottom;
            }
        }
        n10 = ((Rect)object2).right;
        int n11 = this.a;
        return n10 + n11;
    }

    public final void k() {
        c$a c$a;
        Drawable.Callback callback;
        boolean bl;
        this.h = false;
        Drawable drawable2 = (Drawable)this.c.get();
        if (drawable2 != null && !(bl = Intrinsics.c(callback = drawable2.getCallback(), c$a = this.i))) {
            callback = this.i;
            drawable2.setCallback(callback);
        }
        this.l();
        this.j();
    }

    public final void m() {
        c$a c$a;
        boolean bl;
        Object object;
        boolean bl2;
        this.h = bl2 = true;
        Object object2 = this.g;
        if (object2 != null) {
            object = this.f;
            ((Handler)object).removeCallbacks((Runnable)object2);
            this.g = null;
        }
        this.n();
        object2 = this.d;
        if (object2 != null) {
            object2.stop();
        }
        if ((object2 = (Drawable)this.c.get()) != null && (bl = Intrinsics.c(object = ((Drawable)object2).getCallback(), c$a = this.i))) {
            ((Drawable)object2).setCallback(null);
        }
    }
}

