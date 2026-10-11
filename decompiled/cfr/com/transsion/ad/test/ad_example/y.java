/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity;
import kotlin.jvm.functions.Function2;

public final class y
implements Function2 {
    public final /* synthetic */ TestAdNativeListActivity a;

    public /* synthetic */ y(TestAdNativeListActivity testAdNativeListActivity) {
        this.a = testAdNativeListActivity;
    }

    public final Object invoke(Object object, Object object2) {
        TestAdNativeListActivity testAdNativeListActivity = this.a;
        int n8 = (Integer)object;
        object2 = (BiddingNativeManager)object2;
        return TestAdNativeListActivity.T(testAdNativeListActivity, n8, (BiddingNativeManager)object2);
    }
}

