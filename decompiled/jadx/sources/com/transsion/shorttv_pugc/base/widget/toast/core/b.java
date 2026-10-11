package com.transsion.shorttv_pugc.base.widget.toast.core;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;
import lt.a;

/* compiled from: source */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private ToastImpl f66160a;

    /* renamed from: b  reason: collision with root package name */
    private View f66161b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f66162c;

    /* renamed from: d  reason: collision with root package name */
    private int f66163d;

    /* renamed from: e  reason: collision with root package name */
    private int f66164e;

    /* renamed from: f  reason: collision with root package name */
    private int f66165f;

    /* renamed from: g  reason: collision with root package name */
    private int f66166g;

    /* renamed from: h  reason: collision with root package name */
    private float f66167h;

    /* renamed from: i  reason: collision with root package name */
    private float f66168i;

    public b(Activity activity) {
        this.f66160a = new ToastImpl(activity, this);
    }

    public boolean a() {
        if (this.f66162c == null) {
            return true;
        }
        return false;
    }

    public TextView b(View view) {
        return a.C0828a.a(this, view);
    }

    public void cancel() {
        ToastImpl toastImpl = this.f66160a;
        if (toastImpl != null) {
            toastImpl.e();
        }
    }

    public int getDuration() {
        return this.f66164e;
    }

    public int getGravity() {
        return this.f66163d;
    }

    public float getHorizontalMargin() {
        return this.f66167h;
    }

    public float getVerticalMargin() {
        return this.f66168i;
    }

    public View getView() {
        return this.f66161b;
    }

    public int getXOffset() {
        return this.f66165f;
    }

    public int getYOffset() {
        return this.f66166g;
    }

    public void setDuration(int i11) {
        this.f66164e = i11;
    }

    public void setGravity(int i11, int i12, int i13) {
        this.f66163d = i11;
        this.f66165f = i12;
        this.f66166g = i13;
    }

    public void setMargin(float f11, float f12) {
        this.f66167h = f11;
        this.f66168i = f12;
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.f66162c;
        if (textView != null) {
            Intrinsics.e(textView);
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        this.f66161b = view;
        if (view == null) {
            this.f66162c = null;
            return;
        }
        Intrinsics.e(view);
        this.f66162c = b(view);
    }

    public void show() {
        ToastImpl toastImpl = this.f66160a;
        if (toastImpl != null) {
            toastImpl.h();
        }
    }
}
