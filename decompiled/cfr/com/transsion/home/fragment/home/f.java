/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.AppTab;
import com.transsion.home.fragment.home.HomeFragment;

public final class f
implements Runnable {
    public final /* synthetic */ HomeFragment a;
    public final /* synthetic */ AppTab b;

    public /* synthetic */ f(HomeFragment homeFragment, AppTab appTab) {
        this.a = homeFragment;
        this.b = appTab;
    }

    public final void run() {
        HomeFragment homeFragment = this.a;
        AppTab appTab = this.b;
        HomeFragment.j0(homeFragment, appTab);
    }
}

