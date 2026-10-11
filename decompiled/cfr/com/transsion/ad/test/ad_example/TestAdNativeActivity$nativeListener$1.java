/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.test.ad_example.TestAdNativeActivity;
import com.transsion.ad.test.ad_example.TestAdNativeActivity$nativeListener$1$onBiddingLoad$1;
import di.a;
import kotlinx.coroutines.i;

public final class TestAdNativeActivity$nativeListener$1
extends a {
    final /* synthetic */ TestAdNativeActivity d;

    TestAdNativeActivity$nativeListener$1(TestAdNativeActivity testAdNativeActivity) {
        this.d = testAdNativeActivity;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        TestAdNativeActivity testAdNativeActivity = this.d;
        TestAdNativeActivity$nativeListener$1$onBiddingLoad$1 testAdNativeActivity$nativeListener$1$onBiddingLoad$1 = new TestAdNativeActivity$nativeListener$1$onBiddingLoad$1(testAdNativeActivity, biddingIntermediateMaterialBean, null);
        i.d(lifecycleCoroutineScope, null, null, testAdNativeActivity$nativeListener$1$onBiddingLoad$1, 3, null);
    }
}

