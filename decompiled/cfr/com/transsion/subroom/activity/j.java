/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.google.android.material.tabs.TabLayout$TabView;
import com.transsion.subroom.activity.MainActivity;

public final class j
implements Runnable {
    public final /* synthetic */ MainActivity a;
    public final /* synthetic */ TabLayout$TabView b;

    public /* synthetic */ j(MainActivity mainActivity, TabLayout$TabView tabLayout$TabView) {
        this.a = mainActivity;
        this.b = tabLayout$TabView;
    }

    public final void run() {
        MainActivity mainActivity = this.a;
        TabLayout$TabView tabLayout$TabView = this.b;
        MainActivity.y0(mainActivity, tabLayout$TabView);
    }
}

