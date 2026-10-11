/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$a;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.jvm.functions.Function0;

public final class h
implements Function0 {
    public final /* synthetic */ HomePreferencesViewModel a;
    public final /* synthetic */ HomePreferencesConfig b;
    public final /* synthetic */ BaseHomeSubFragment c;

    public /* synthetic */ h(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment) {
        this.a = homePreferencesViewModel;
        this.b = homePreferencesConfig;
        this.c = baseHomeSubFragment;
    }

    public final Object invoke() {
        HomePreferencesViewModel homePreferencesViewModel = this.a;
        HomePreferencesConfig homePreferencesConfig = this.b;
        BaseHomeSubFragment baseHomeSubFragment = this.c;
        return HomePreferencesUiHelperKt$a.d(homePreferencesViewModel, homePreferencesConfig, baseHomeSubFragment);
    }
}

