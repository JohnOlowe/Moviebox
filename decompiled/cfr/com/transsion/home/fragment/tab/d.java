/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ HomePreferencesViewModel a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ d(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2) {
        this.a = homePreferencesViewModel;
        this.b = n8;
        this.c = string2;
    }

    public final Object invoke(Object object) {
        HomePreferencesViewModel homePreferencesViewModel = this.a;
        int n8 = this.b;
        String string2 = this.c;
        object = (HomePreferencesConfig)object;
        return HomePreferencesUiHelperKt.b(homePreferencesViewModel, n8, string2, (HomePreferencesConfig)object);
    }
}

