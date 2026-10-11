/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import kotlin.jvm.functions.Function2;

public final class a
implements Function2 {
    public final /* synthetic */ BaseHomeSubFragment a;

    public /* synthetic */ a(BaseHomeSubFragment baseHomeSubFragment) {
        this.a = baseHomeSubFragment;
    }

    public final Object invoke(Object object, Object object2) {
        BaseHomeSubFragment baseHomeSubFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return BaseHomeSubFragment.a0(baseHomeSubFragment, n8, (BiddingNativeManager)object2);
    }
}

