/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function1;

public final class k0
implements Function1 {
    public final /* synthetic */ ShortTvDetailListFragment a;

    public /* synthetic */ k0(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public final Object invoke(Object object) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        object = (ShortTvInfoEpisodeList)object;
        return ShortTvDetailListFragment.f0(shortTvDetailListFragment, (ShortTvInfoEpisodeList)object);
    }
}

