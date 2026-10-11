/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.google.android.material.tabs.TabLayout$TabView;
import com.transsion.subroom.activity.MainActivity;
import kotlin.jvm.functions.Function1;

public final class o
implements Function1 {
    public final /* synthetic */ TabLayout$TabView a;
    public final /* synthetic */ MainActivity b;

    public /* synthetic */ o(TabLayout$TabView tabLayout$TabView, MainActivity mainActivity) {
        this.a = tabLayout$TabView;
        this.b = mainActivity;
    }

    public final Object invoke(Object object) {
        TabLayout$TabView tabLayout$TabView = this.a;
        MainActivity mainActivity = this.b;
        object = (Integer)object;
        return MainActivity.s0(tabLayout$TabView, mainActivity, (Integer)object);
    }
}

