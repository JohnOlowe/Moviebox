/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import com.transsion.home.bean.HotSubjectEntity;
import com.transsion.home.fragment.home.HomeSearchViewManager;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ HomeSearchViewManager a;

    public /* synthetic */ a0(HomeSearchViewManager homeSearchViewManager) {
        this.a = homeSearchViewManager;
    }

    public final Object invoke(Object object) {
        HomeSearchViewManager homeSearchViewManager = this.a;
        object = (HotSubjectEntity)object;
        return HomeSearchViewManager.i(homeSearchViewManager, (HotSubjectEntity)object);
    }
}

