/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import kotlin.jvm.functions.Function2;

public final class f
implements Function2 {
    public final /* synthetic */ TVChannelHomeFragment a;

    public /* synthetic */ f(TVChannelHomeFragment tVChannelHomeFragment) {
        this.a = tVChannelHomeFragment;
    }

    public final Object invoke(Object object, Object object2) {
        TVChannelHomeFragment tVChannelHomeFragment = this.a;
        object = (TvChannelItem)object;
        int n8 = (Integer)object2;
        return TVChannelHomeFragment.r0(tVChannelHomeFragment, (TvChannelItem)object, n8);
    }
}

