/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv_pugc.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.functions.Function2;

public final class m
implements Function2 {
    public final /* synthetic */ ShortTVDiscoverFragment a;

    public /* synthetic */ m(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public final Object invoke(Object object, Object object2) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return ShortTVDiscoverFragment.m0(shortTVDiscoverFragment, n8, (BiddingNativeManager)object2);
    }
}

