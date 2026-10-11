package com.transsnet.downloader.fragment;

import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class DownloadReDetectorShortTVADFragment$videoListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    private boolean f71055d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ DownloadReDetectorShortTVADFragment f71056e;

    DownloadReDetectorShortTVADFragment$videoListener$1(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        this.f71056e = downloadReDetectorShortTVADFragment;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.f71056e.R0();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        t1 unused = k.d(v.a(this.f71056e), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1(this.f71056e, biddingIntermediateMaterialBean, (Continuation<? super DownloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1>) null), 3, (Object) null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        b0 p11;
        super.m(biddingIntermediateMaterialBean);
        if (this.f71055d) {
            DownloadResourcesDetectorViewModel s02 = this.f71056e.s0();
            if (s02 != null) {
                s02.K("ad_success");
            }
        } else {
            DownloadResourcesDetectorViewModel s03 = this.f71056e.s0();
            if (s03 != null) {
                s03.K("ad_cancel");
            }
        }
        DownloadResourcesDetectorViewModel s04 = this.f71056e.s0();
        if (s04 != null && (p11 = s04.p()) != null) {
            p11.q(5);
        }
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        this.f71055d = true;
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        this.f71056e.R0();
    }
}
