package com.transsion.ad.test.ad_example;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class y implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TestAdNativeListActivity f51715a;

    public /* synthetic */ y(TestAdNativeListActivity testAdNativeListActivity) {
        this.f51715a = testAdNativeListActivity;
    }

    public final Object invoke(Object obj, Object obj2) {
        return TestAdNativeListActivity.W(this.f51715a, ((Integer) obj).intValue(), (BiddingNativeManager) obj2);
    }
}
