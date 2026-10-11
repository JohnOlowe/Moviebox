/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.SubOperateData;
import com.transsion.home.fragment.tab.SubTabFragment;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ SubTabFragment a;

    public /* synthetic */ y(SubTabFragment subTabFragment) {
        this.a = subTabFragment;
    }

    public final Object invoke(Object object) {
        SubTabFragment subTabFragment = this.a;
        object = (SubOperateData)object;
        return SubTabFragment.z0(subTabFragment, (SubOperateData)object);
    }
}

