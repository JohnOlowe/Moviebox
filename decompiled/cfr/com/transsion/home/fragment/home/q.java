/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.AppTab;
import com.transsion.home.fragment.home.HomeFragment;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ HomeFragment a;

    public /* synthetic */ q(HomeFragment homeFragment) {
        this.a = homeFragment;
    }

    public final Object invoke(Object object) {
        HomeFragment homeFragment = this.a;
        object = (AppTab)object;
        return HomeFragment.c0(homeFragment, (AppTab)object);
    }
}

