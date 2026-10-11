/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.home.HomeFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ HomeFragment a;

    public /* synthetic */ k(HomeFragment homeFragment) {
        this.a = homeFragment;
    }

    public final Object invoke(Object object) {
        HomeFragment homeFragment = this.a;
        object = (HomePreferencesConfig)object;
        return HomeFragment.n0(homeFragment, (HomePreferencesConfig)object);
    }
}

