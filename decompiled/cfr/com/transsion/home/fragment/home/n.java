/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.home.HomeFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ HomeFragment a;
    public final /* synthetic */ HomePreferencesConfig b;

    public /* synthetic */ n(HomeFragment homeFragment, HomePreferencesConfig homePreferencesConfig) {
        this.a = homeFragment;
        this.b = homePreferencesConfig;
    }

    public final Object invoke(Object object) {
        HomeFragment homeFragment = this.a;
        HomePreferencesConfig homePreferencesConfig = this.b;
        object = (List)object;
        return HomeFragment.o0(homeFragment, homePreferencesConfig, (List)object);
    }
}

