package com.transsion.subroom.activity;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int b;

    public /* synthetic */ k(MainActivity mainActivity, int i11) {
        this.a = mainActivity;
        this.b = i11;
    }

    public final void onClick(View view) {
        MainActivity.K1(this.a, this.b, view);
    }
}
