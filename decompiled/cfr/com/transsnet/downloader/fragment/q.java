/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsnet.downloader.fragment.AllHistoricalPlayRecordFragment;
import kotlin.jvm.functions.Function2;

public final class q
implements Function2 {
    public final /* synthetic */ AllHistoricalPlayRecordFragment a;

    public /* synthetic */ q(AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment) {
        this.a = allHistoricalPlayRecordFragment;
    }

    public final Object invoke(Object object, Object object2) {
        AllHistoricalPlayRecordFragment allHistoricalPlayRecordFragment = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return AllHistoricalPlayRecordFragment.t0(allHistoricalPlayRecordFragment, n8, (BiddingNativeManager)object2);
    }
}

