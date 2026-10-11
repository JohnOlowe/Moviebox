/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.transsion.subroom.activity.MainActivity;
import lg.a;
import lg.a$a;

public final class MainActivity$e
implements TabLayout$OnTabSelectedListener {
    final /* synthetic */ MainActivity a;

    MainActivity$e(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    public void onTabReselected(TabLayout$Tab tabLayout$Tab) {
        a$a.f(lg.a.a, "MainActivity", "onTabReselected", false, 4, null);
    }

    public void onTabSelected(TabLayout$Tab tabLayout$Tab) {
        a$a a$a = lg.a.a;
        Object object = tabLayout$Tab != null ? tabLayout$Tab.getTag() : null;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onTabSelected --> tag = ");
        charSequence.append(object);
        charSequence = charSequence.toString();
        a$a.f(a$a, "MainActivity", (String)charSequence, false, 4, null);
        MainActivity.B0(this.a, tabLayout$Tab);
    }

    public void onTabUnselected(TabLayout$Tab tabLayout$Tab) {
        a$a.f(lg.a.a, "MainActivity", "onTabUnselected", false, 4, null);
    }
}

