/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt$a;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class g
implements Function1 {
    public final /* synthetic */ HomePreferencesViewModel a;
    public final /* synthetic */ HomePreferencesConfig b;
    public final /* synthetic */ BaseHomeSubFragment c;

    public /* synthetic */ g(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment) {
        this.a = homePreferencesViewModel;
        this.b = homePreferencesConfig;
        this.c = baseHomeSubFragment;
    }

    public final Object invoke(Object object) {
        HomePreferencesViewModel homePreferencesViewModel = this.a;
        HomePreferencesConfig homePreferencesConfig = this.b;
        BaseHomeSubFragment baseHomeSubFragment = this.c;
        object = (List)object;
        return HomePreferencesUiHelperKt$a.e(homePreferencesViewModel, homePreferencesConfig, baseHomeSubFragment, (List)object);
    }
}

