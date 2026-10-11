/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.bean.SubOperateData;
import com.transsion.home.fragment.tab.SubTabFragment;
import kotlin.jvm.functions.Function1;

public final class m0
implements Function1 {
    public final /* synthetic */ SubTabFragment a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ m0(SubTabFragment subTabFragment, Function1 function1) {
        this.a = subTabFragment;
        this.b = function1;
    }

    public final Object invoke(Object object) {
        SubTabFragment subTabFragment = this.a;
        Function1 function1 = this.b;
        object = (SubOperateData)object;
        return SubTabFragment.y0(subTabFragment, function1, (SubOperateData)object);
    }
}

