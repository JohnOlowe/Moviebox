package com.transsion.shorttv.base.widget.toast.core;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import gs.a;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private ToastImpl f65179a;

    /* renamed from: b  reason: collision with root package name */
    private View f65180b;

    /* renamed from: c  reason: collision with root package name */
    private TextView f65181c;

    /* renamed from: d  reason: collision with root package name */
    private int f65182d;

    /* renamed from: e  reason: collision with root package name */
    private int f65183e;

    /* renamed from: f  reason: collision with root package name */
    private int f65184f;

    /* renamed from: g  reason: collision with root package name */
    private int f65185g;

    /* renamed from: h  reason: collision with root package name */
    private float f65186h;

    /* renamed from: i  reason: collision with root package name */
    private float f65187i;

    public b(Activity activity) {
        this.f65179a = new ToastImpl(activity, this);
    }

    public boolean a() {
        if (this.f65181c == null) {
            return true;
        }
        return false;
    }

    public TextView b(View view) {
        return a.C0810a.a(this, view);
    }

    public void cancel() {
        ToastImpl toastImpl = this.f65179a;
        if (toastImpl != null) {
            toastImpl.e();
        }
    }

    public int getDuration() {
        return this.f65183e;
    }

    public int getGravity() {
        return this.f65182d;
    }

    public float getHorizontalMargin() {
        return this.f65186h;
    }

    public float getVerticalMargin() {
        return this.f65187i;
    }

    public View getView() {
        return this.f65180b;
    }

    public int getXOffset() {
        return this.f65184f;
    }

    public int getYOffset() {
        return this.f65185g;
    }

    public void setDuration(int i11) {
        this.f65183e = i11;
    }

    public void setGravity(int i11, int i12, int i13) {
        this.f65182d = i11;
        this.f65184f = i12;
        this.f65185g = i13;
    }

    public void setMargin(float f11, float f12) {
        this.f65186h = f11;
        this.f65187i = f12;
    }

    public void setText(CharSequence charSequence) {
        TextView textView = this.f65181c;
        if (textView != null) {
            Intrinsics.e(textView);
            textView.setText(charSequence);
        }
    }

    public void setView(View view) {
        this.f65180b = view;
        if (view == null) {
            this.f65181c = null;
            return;
        }
        Intrinsics.e(view);
        this.f65181c = b(view);
    }

    public void show() {
        ToastImpl toastImpl = this.f65179a;
        if (toastImpl != null) {
            toastImpl.h();
        }
    }
}
