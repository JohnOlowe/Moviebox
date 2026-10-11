/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.transsion.photoview.i;
import com.transsion.photoview.l;
import com.transsion.photoview.m;
import com.transsion.photoview.o;
import java.lang.ref.WeakReference;

public class n {
    private final int a;
    private float b;
    private final int c;
    private float d = 1.0f;
    private final WeakReference e;
    private i f;
    private boolean g;
    private int h;

    public n(ImageView imageView) {
        int n8;
        Object object = new WeakReference(imageView);
        this.e = object;
        this.c = n8 = o.c(imageView.getContext());
        this.a = n8 = (int)((double)n8 * 0.15);
        object = new m(this, imageView);
        imageView.post((Runnable)object);
    }

    public static /* synthetic */ void a(n n8, ImageView imageView, ValueAnimator valueAnimator) {
        n8.i(imageView, valueAnimator);
    }

    public static /* synthetic */ void b(n n8, ImageView imageView) {
        n8.j(imageView);
    }

    private void c(float f9, float f10) {
        ImageView imageView = (ImageView)this.e.get();
        if (imageView == null) {
            return;
        }
        float f11 = Math.abs(f10);
        int n8 = this.c;
        float f12 = n8;
        float f13 = 4.0f;
        float f14 = f11 - (f12 /= f13);
        float f15 = f14 == 0.0f ? 0 : (f14 < 0.0f ? -1 : 1);
        if (f15 < 0) {
            f11 = Math.abs(f10);
            f12 = this.c;
            f11 /= f12;
            f12 = 1.0f;
            f11 = f12 - f11;
            f13 = Math.abs(f10);
            int n9 = this.c;
            float f16 = n9;
            float f17 = 3.0f;
            this.d = f12 -= (f13 /= (f16 /= f17));
            imageView.setScaleX(f11);
            imageView.setScaleY(f11);
            ViewGroup viewGroup = (ViewGroup)imageView.getParent();
            f12 = this.d;
            n8 = this.f(f12);
            viewGroup.setBackgroundColor(n8);
        }
        imageView.setTranslationY(f10);
    }

    private int f(float f9) {
        int n8;
        StringBuilder stringBuilder = null;
        f9 = Math.max(0.0f, f9);
        int n9 = (int)(f9 = Math.min(1.0f, f9) * 255.0f);
        if (n9 <= (n8 = 102)) {
            return this.h;
        }
        String string2 = Integer.toHexString(n9).toLowerCase();
        stringBuilder = new StringBuilder();
        String string3 = "#";
        stringBuilder.append(string3);
        int n10 = string2.length();
        int n11 = 2;
        string3 = n10 < n11 ? "0" : "";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        stringBuilder.append("000000");
        this.h = n9 = Color.parseColor(stringBuilder.toString());
        return n9;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void g() {
        Object object = (ImageView)this.e.get();
        if (object == null) {
            return;
        }
        Object object2 = this.f;
        if (object2 != null) {
            object2.a();
        }
        try {
            object2 = ((View)object).getContext();
        }
        catch (Exception exception) {
            return;
        }
        object2 = (Activity)object2;
        ((Activity)object2).finish();
        object = ((View)object).getContext();
        object = (Activity)object;
        object2 = null;
        ((Activity)object).overridePendingTransition(0, 0);
    }

    private /* synthetic */ void i(ImageView view, ValueAnimator valueAnimator) {
        float f9 = this.d;
        float f10 = valueAnimator.getAnimatedFraction();
        float f11 = f9 - f10;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        if (f12 < 0) {
            view = (ViewGroup)view.getParent();
            float f13 = valueAnimator.getAnimatedFraction();
            int n8 = this.f(f13);
            view.setBackgroundColor(n8);
        }
    }

    private /* synthetic */ void j(ImageView view) {
        view = (ViewGroup)view.getParent();
        float f9 = this.d;
        int n8 = this.f(f9);
        view.setBackgroundColor(n8);
    }

    public void d() {
        ImageView imageView = (ImageView)this.e.get();
        if (imageView == null) {
            return;
        }
        int n8 = this.g;
        if (n8 == 0) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = null;
        this.g = false;
        float f9 = Math.abs(this.b);
        float f10 = this.a;
        n8 = f9 == f10 ? 0 : (f9 > f10 ? 1 : -1);
        f10 = 0.0f;
        l l8 = null;
        if (n8 > 0) {
            this.b = 0.0f;
            this.g();
            return;
        }
        viewPropertyAnimator = imageView.animate().setDuration(200L);
        float f11 = 1.0f;
        viewPropertyAnimator = viewPropertyAnimator.scaleX(f11).scaleY(f11).translationX(0.0f).translationY(0.0f);
        l8 = new l(this, imageView);
        viewPropertyAnimator.setUpdateListener(l8).start();
    }

    public void e(float f9, float f10, float f11) {
        float f12 = (f9 = Math.abs(f9 - 1.0f)) - 0.0f;
        float f13 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        if (f13 != false) {
            return;
        }
        this.b = f11;
        f9 = Math.abs(f11);
        float f14 = f9 - (f11 = 50.0f);
        f13 = f14 == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1);
        if (f13 > 0) {
            f13 = 1.0f;
            this.g = f13;
            f9 = this.b;
            this.c(f10, f9);
        }
    }

    public boolean h() {
        return this.g;
    }

    public void k(i i8) {
        this.f = i8;
    }
}

