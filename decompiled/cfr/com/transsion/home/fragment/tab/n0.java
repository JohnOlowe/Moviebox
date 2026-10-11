/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.fragment.tab.SubTabFragment;
import kotlin.jvm.functions.Function1;

public final class n0
implements Function1 {
    public final /* synthetic */ SubTabFragment a;

    public /* synthetic */ n0(SubTabFragment subTabFragment) {
        this.a = subTabFragment;
    }

    public final Object invoke(Object object) {
        SubTabFragment subTabFragment = this.a;
        object = (TrendingRespData)object;
        return SubTabFragment.L0(subTabFragment, (TrendingRespData)object);
    }
}

