/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.fragment.home.HomeFragment;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ HomeFragment a;

    public /* synthetic */ g(HomeFragment homeFragment) {
        this.a = homeFragment;
    }

    public final Object invoke(Object object) {
        HomeFragment homeFragment = this.a;
        object = (HomeTabItem)object;
        return HomeFragment.m0(homeFragment, (HomeTabItem)object);
    }
}

