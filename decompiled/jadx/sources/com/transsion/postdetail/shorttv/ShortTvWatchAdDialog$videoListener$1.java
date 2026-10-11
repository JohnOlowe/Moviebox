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
public final class ShortTvWatchAdDialog$videoListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    private boolean f58085d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ ShortTvWatchAdDialog f58086e;

    ShortTvWatchAdDialog$videoListener$1(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        this.f58086e = shortTvWatchAdDialog;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.f58086e.g0();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        t1 unused = k.d(v.a(this.f58086e), (CoroutineContext) null, (CoroutineStart) null, new ShortTvWatchAdDialog$videoListener$1$onBiddingLoad$1(this.f58086e, biddingIntermediateMaterialBean, (Continuation<? super ShortTvWatchAdDialog$videoListener$1$onBiddingLoad$1>) null), 3, (Object) null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        if (this.f58085d) {
            this.f58086e.f0().i("ad_success");
        } else {
            this.f58086e.f0().i("ad_cancel");
        }
        this.f58086e.dismissAllowingStateLoss();
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        this.f58085d = true;
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        this.f58086e.g0();
    }
}
