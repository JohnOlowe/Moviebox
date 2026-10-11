/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import com.transsion.home.tv.bean.TvChannelLoadMoreResult;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ TVChannelHomeFragment a;

    public /* synthetic */ m(TVChannelHomeFragment tVChannelHomeFragment) {
        this.a = tVChannelHomeFragment;
    }

    public final Object invoke(Object object) {
        TVChannelHomeFragment tVChannelHomeFragment = this.a;
        object = (TvChannelLoadMoreResult)object;
        return TVChannelHomeFragment.u0(tVChannelHomeFragment, (TvChannelLoadMoreResult)object);
    }
}

