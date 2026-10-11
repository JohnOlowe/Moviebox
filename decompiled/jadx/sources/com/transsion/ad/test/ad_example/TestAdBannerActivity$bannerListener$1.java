package com.transsion.ad.test.ad_example;

import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

/* compiled from: source */
public final class TestAdBannerActivity$bannerListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ TestAdBannerActivity f51637d;

    TestAdBannerActivity$bannerListener$1(TestAdBannerActivity testAdBannerActivity) {
        this.f51637d = testAdBannerActivity;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        String str;
        super.i(tAdErrorCode);
        TestAdBannerActivity testAdBannerActivity = this.f51637d;
        if (tAdErrorCode != null) {
            str = tAdErrorCode.getErrorMessage();
        } else {
            str = null;
        }
        b.a.c(testAdBannerActivity, 6, "onBiddingError() --> Banner 广告加载失败 --> errorMessage = " + str, (String) null, false, 12, (Object) null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        t1 unused = k.d(v.a(this.f51637d), (CoroutineContext) null, (CoroutineStart) null, new TestAdBannerActivity$bannerListener$1$onBiddingLoad$1(biddingIntermediateMaterialBean, this.f51637d, (Continuation<? super TestAdBannerActivity$bannerListener$1$onBiddingLoad$1>) null), 3, (Object) null);
    }
}
