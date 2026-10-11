package com.transsion.postdetail.shorttv;

import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class ShortTvWatchAdDialog$interstitialListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ ShortTvWatchAdDialog f58084d;

    ShortTvWatchAdDialog$interstitialListener$1(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        this.f58084d = shortTvWatchAdDialog;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.f58084d.f0().i("ad_load_fail");
        this.f58084d.dismissAllowingStateLoss();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        t1 unused = k.d(v.a(this.f58084d), (CoroutineContext) null, (CoroutineStart) null, new ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1(this.f58084d, biddingIntermediateMaterialBean, (Continuation<? super ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1>) null), 3, (Object) null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        this.f58084d.f0().i("ad_success");
        this.f58084d.dismissAllowingStateLoss();
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        this.f58084d.f0().i("ad_load_fail");
        this.f58084d.dismissAllowingStateLoss();
    }
}
