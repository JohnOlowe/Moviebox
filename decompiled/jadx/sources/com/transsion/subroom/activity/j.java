package com.transsion.subroom.activity;

import com.google.android.material.tabs.TabLayout;

/* compiled from: source */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MainActivity f66807a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TabLayout.TabView f66808b;

    public /* synthetic */ j(MainActivity mainActivity, TabLayout.TabView tabView) {
        this.f66807a = mainActivity;
        this.f66808b = tabView;
    }

    public final void run() {
        MainActivity.l1(this.f66807a, this.f66808b);
    }
}
