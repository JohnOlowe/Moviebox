/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.postdetail.ui.fragment.PostRecommendFragment;
import kotlin.jvm.functions.Function2;

public final class q3
implements Function2 {
    public final /* synthetic */ PostRecommendFragment a;

    public /* synthetic */ q3(PostRecommendFragment postRecommendFragment) {
        this.a = postRecommendFragment;
    }

    public final Object invoke(Object object, Object object2) {
        PostRecommendFragment postRecommendFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return PostRecommendFragment.T0(postRecommendFragment, n8, (BiddingNativeManager)object2);
    }
}

