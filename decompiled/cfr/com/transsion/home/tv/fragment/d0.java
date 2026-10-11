/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.fragment.TvLiveDetailFragment;
import kotlin.jvm.functions.Function1;

public final class d0
implements Function1 {
    public final /* synthetic */ TvLiveDetailFragment a;

    public /* synthetic */ d0(TvLiveDetailFragment tvLiveDetailFragment) {
        this.a = tvLiveDetailFragment;
    }

    public final Object invoke(Object object) {
        TvLiveDetailFragment tvLiveDetailFragment = this.a;
        object = (TvChannelListDataBean)object;
        return TvLiveDetailFragment.t0(tvLiveDetailFragment, (TvChannelListDataBean)object);
    }
}

