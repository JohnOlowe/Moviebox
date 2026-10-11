/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.transsion.shorttv_pugc.base.widget.toast.core.ToastImpl;
import kotlin.jvm.internal.Intrinsics;
import lt.a;
import lt.a$a;

public final class b
implements a {
    private ToastImpl a;
    private View b;
    private TextView c;
    private int d;
    private int e;
    private int f;
    private int g;
    private float h;
    private float i;

    public b(Activity activity) {
        ToastImpl toastImpl;
        this.a = toastImpl = new ToastImpl(activity, this);
    }

    public boolean a() {
        boolean bl;
        TextView textView = this.c;
        if (textView == null) {
            bl = true;
        } else {
            bl = false;
            textView = null;
        }
        return bl;
    }

    public TextView b(View view) {
        return a$a.a(this, view);
    }

    public void cancel() {
        ToastImpl toastImpl = this.a;
        if (toastImpl != null) {
            toastImpl.e();
        }
    }

    public int getDuration() {
        return this.e;
    }

    public int getGravity() {
        return this.d;
    }

    public float getHorizontalMargin() {
        return this.h;
    }

    public float getVerticalMargin() {
        return this.i;
    }

    public View getView() {
        return this.b;
    }

    public int getXOffset() {
        return this.f;
    }

    public int getYOffset() {
        return this.g;
    }

    public void setDuration(int n8) {
        this.e = n8;
    }

    public void setGravity(int n8, int n9, int n10) {
        this.d = n8;
        this.f = n9;
        this.g = n10;
    }

    public void setMargin(float f9, float f10) {
        this.h = f9;
        this.i = f10;
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.c;
        if (textView == null) {
            return;
        }
        Intrinsics.e(textView);
        textView.setText(charSequence);
    }

    public void setView(View view) {
        this.b = view;
        if (view == null) {
            this.c = null;
            return;
        }
        Intrinsics.e(view);
        view = this.b(view);
        this.c = view;
    }

    public void show() {
        ToastImpl toastImpl = this.a;
        if (toastImpl != null) {
            toastImpl.h();
        }
    }
}

