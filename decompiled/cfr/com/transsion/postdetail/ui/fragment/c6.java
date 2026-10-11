/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import kotlin.jvm.functions.Function2;

public final class c6
implements Function2 {
    public final /* synthetic */ VideoFragment a;

    public /* synthetic */ c6(VideoFragment videoFragment) {
        this.a = videoFragment;
    }

    public final Object invoke(Object object, Object object2) {
        VideoFragment videoFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return VideoFragment.i0(videoFragment, n8, (BiddingNativeManager)object2);
    }
}

