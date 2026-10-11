/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function1;

public final class z
implements Function1 {
    public final /* synthetic */ ShortTvDetailListFragment a;

    public /* synthetic */ z(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public final Object invoke(Object object) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        object = (DubsInfoData)object;
        return ShortTvDetailListFragment.v0(shortTvDetailListFragment, (DubsInfoData)object);
    }
}

