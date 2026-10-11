/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ TVChannelHomeFragment a;

    public /* synthetic */ k(TVChannelHomeFragment tVChannelHomeFragment) {
        this.a = tVChannelHomeFragment;
    }

    public final Object invoke(Object object) {
        TVChannelHomeFragment tVChannelHomeFragment = this.a;
        object = (CountryItem)object;
        return TVChannelHomeFragment.o0(tVChannelHomeFragment, (CountryItem)object);
    }
}

