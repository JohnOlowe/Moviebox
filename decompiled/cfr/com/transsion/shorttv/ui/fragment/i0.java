/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.functions.Function2;

public final class i0
implements Function2 {
    public final /* synthetic */ ShortTvDetailListFragment a;

    public /* synthetic */ i0(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public final Object invoke(Object object, Object object2) {
        ShortTvDetailListFragment shortTvDetailListFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return ShortTvDetailListFragment.u0(shortTvDetailListFragment, n8, (BiddingNativeManager)object2);
    }
}

