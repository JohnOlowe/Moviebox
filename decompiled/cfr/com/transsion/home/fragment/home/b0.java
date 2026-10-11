/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.fragment.home.HomeSearchViewManager;
import com.transsion.usercenterapi.UpdateResultEvent;
import kotlin.jvm.functions.Function1;

public final class b0
implements Function1 {
    public final /* synthetic */ HomeSearchViewManager a;

    public /* synthetic */ b0(HomeSearchViewManager homeSearchViewManager) {
        this.a = homeSearchViewManager;
    }

    public final Object invoke(Object object) {
        HomeSearchViewManager homeSearchViewManager = this.a;
        object = (UpdateResultEvent)object;
        return HomeSearchViewManager.e(homeSearchViewManager, (UpdateResultEvent)object);
    }
}

