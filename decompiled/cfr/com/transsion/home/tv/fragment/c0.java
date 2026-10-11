/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.fragment.TvLiveDetailFragment;
import kotlin.jvm.functions.Function1;

public final class c0
implements Function1 {
    public final /* synthetic */ TvLiveDetailFragment a;

    public /* synthetic */ c0(TvLiveDetailFragment tvLiveDetailFragment) {
        this.a = tvLiveDetailFragment;
    }

    public final Object invoke(Object object) {
        TvLiveDetailFragment tvLiveDetailFragment = this.a;
        object = (TvChannelItem)object;
        return TvLiveDetailFragment.A0(tvLiveDetailFragment, (TvChannelItem)object);
    }
}

