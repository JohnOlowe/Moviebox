/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.List;
import kotlin.jvm.functions.Function3;

public final class b
implements Function3 {
    public final /* synthetic */ HomePreferencesViewModel a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ b(HomePreferencesViewModel homePreferencesViewModel, int n8, String string2) {
        this.a = homePreferencesViewModel;
        this.b = n8;
        this.c = string2;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        HomePreferencesViewModel homePreferencesViewModel = this.a;
        int n8 = this.b;
        String string2 = this.c;
        Object object4 = object;
        object4 = (HomePreferencesConfig)object;
        Object object5 = object2;
        object5 = (List)object2;
        Object object6 = object3;
        object6 = (String)object3;
        return HomePreferencesUiHelperKt.c(homePreferencesViewModel, n8, string2, (HomePreferencesConfig)object4, (List)object5, (String)object6);
    }
}

