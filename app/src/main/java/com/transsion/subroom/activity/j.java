package com.transsion.subroom.activity;

import com.google.android.material.tabs.TabLayout;

/* compiled from: source */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView b;

    public /* synthetic */ j(MainActivity mainActivity, TabLayout.TabView tabView) {
        this.a = mainActivity;
        this.b = tabView;
    }

    public final void run() {
        MainActivity.l1(this.a, this.b);
    }
}
