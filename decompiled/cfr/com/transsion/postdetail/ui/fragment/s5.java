/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;
import kotlin.jvm.functions.Function2;

public final class s5
implements Function2 {
    public final /* synthetic */ ShortTvVideoFragment a;

    public /* synthetic */ s5(ShortTvVideoFragment shortTvVideoFragment) {
        this.a = shortTvVideoFragment;
    }

    public final Object invoke(Object object, Object object2) {
        ShortTvVideoFragment shortTvVideoFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return ShortTvVideoFragment.k0(shortTvVideoFragment, n8, (BiddingNativeManager)object2);
    }
}

