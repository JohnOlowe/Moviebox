package com.transsion.ad.test.ad_example;

import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class TestAdNativeActivity$nativeListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ TestAdNativeActivity f51661d;

    TestAdNativeActivity$nativeListener$1(TestAdNativeActivity testAdNativeActivity) {
        this.f51661d = testAdNativeActivity;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        t1 unused = k.d(v.a(this.f51661d), (CoroutineContext) null, (CoroutineStart) null, new TestAdNativeActivity$nativeListener$1$onBiddingLoad$1(this.f51661d, biddingIntermediateMaterialBean, (Continuation<? super TestAdNativeActivity$nativeListener$1$onBiddingLoad$1>) null), 3, (Object) null);
    }
}
