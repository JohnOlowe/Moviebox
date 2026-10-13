package com.transsion.subroom.activity;

import android.view.View;
import com.transsion.home.bean.BottomTabItem;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BottomTabItem c;

    public /* synthetic */ n(MainActivity mainActivity, int i11, BottomTabItem bottomTabItem) {
        this.a = mainActivity;
        this.b = i11;
        this.c = bottomTabItem;
    }

    public final void onClick(View view) {
        MainActivity.M1(this.a, this.b, this.c, view);
    }
}
