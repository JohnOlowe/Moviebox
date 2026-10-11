package com.transsion.subroom.activity;

import android.view.View;
import com.transsion.home.bean.BottomTabItem;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f66813a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f66814b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BottomTabItem f66815c;

    public /* synthetic */ n(MainActivity mainActivity, int i11, BottomTabItem bottomTabItem) {
        this.f66813a = mainActivity;
        this.f66814b = i11;
        this.f66815c = bottomTabItem;
    }

    public final void onClick(View view) {
        MainActivity.M1(this.f66813a, this.f66814b, this.f66815c, view);
    }
}
