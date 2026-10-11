/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.fragment.home.HomeFragment;

public final class r
implements Runnable {
    public final /* synthetic */ HomeFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ r(HomeFragment homeFragment, int n8) {
        this.a = homeFragment;
        this.b = n8;
    }

    public final void run() {
        HomeFragment homeFragment = this.a;
        int n8 = this.b;
        HomeFragment.h0(homeFragment, n8);
    }
}

