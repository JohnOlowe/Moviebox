/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import com.transsion.home.tv.bean.TvChannelRefreshResult;
import com.transsion.home.tv.fragment.TVChannelHomeFragment;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ TVChannelHomeFragment a;

    public /* synthetic */ l(TVChannelHomeFragment tVChannelHomeFragment) {
        this.a = tVChannelHomeFragment;
    }

    public final Object invoke(Object object) {
        TVChannelHomeFragment tVChannelHomeFragment = this.a;
        object = (TvChannelRefreshResult)object;
        return TVChannelHomeFragment.v0(tVChannelHomeFragment, (TvChannelRefreshResult)object);
    }
}

