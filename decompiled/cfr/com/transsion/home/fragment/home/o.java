/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.home.HomeFragment;
import kotlin.jvm.functions.Function0;

public final class o
implements Function0 {
    public final /* synthetic */ HomeFragment a;
    public final /* synthetic */ HomePreferencesConfig b;

    public /* synthetic */ o(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        this.a = homeFragment;
        this.b = homePreferencesConfig;
    }

    public final Object invoke() {
        HomeFragment homeFragment = this.a;
        HomePreferencesConfig homePreferencesConfig = this.b;
        return HomeFragment.l0(homeFragment, homePreferencesConfig);
    }
}

