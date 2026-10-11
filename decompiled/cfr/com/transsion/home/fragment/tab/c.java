/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ HomePreferencesViewModel a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ BaseProviderMultiAdapter d;

    public /* synthetic */ c(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2, BaseProviderMultiAdapter baseProviderMultiAdapter) {
        this.a = homePreferencesViewModel;
        this.b = n8;
        this.c = string2;
        this.d = baseProviderMultiAdapter;
    }

    public final Object invoke(Object object) {
        HomePreferencesViewModel homePreferencesViewModel = this.a;
        int n8 = this.b;
        String string2 = this.c;
        BaseProviderMultiAdapter baseProviderMultiAdapter = this.d;
        object = (HomePreferencesConfig)object;
        return HomePreferencesUiHelperKt.a(homePreferencesViewModel, n8, string2, baseProviderMultiAdapter, (HomePreferencesConfig)object);
    }
}

