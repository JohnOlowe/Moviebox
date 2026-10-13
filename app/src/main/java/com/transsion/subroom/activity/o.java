package com.transsion.subroom.activity;

import com.google.android.material.tabs.TabLayout;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class o implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ o(TabLayout.TabView tabView, MainActivity mainActivity) {
        this.a = tabView;
        this.b = mainActivity;
    }

    public final Object invoke(Object obj) {
        return MainActivity.m1(this.a, this.b, (Integer) obj);
    }
}
