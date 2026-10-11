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
public final class DownloadReDetectorShortTVADFragment$interstitialListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ DownloadReDetectorShortTVADFragment f71054d;

    DownloadReDetectorShortTVADFragment$interstitialListener$1(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        this.f71054d = downloadReDetectorShortTVADFragment;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        b0 p11;
        super.i(tAdErrorCode);
        DownloadResourcesDetectorViewModel s02 = this.f71054d.s0();
        if (s02 != null) {
            s02.K("ad_load_fail");
        }
        DownloadResourcesDetectorViewModel s03 = this.f71054d.s0();
        if (s03 != null && (p11 = s03.p()) != null) {
            p11.q(5);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        t1 unused = k.d(v.a(this.f71054d), (CoroutineContext) null, (CoroutineStart) null, new DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1(this.f71054d, biddingIntermediateMaterialBean, (Continuation<? super DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1>) null), 3, (Object) null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        b0 p11;
        super.m(biddingIntermediateMaterialBean);
        DownloadResourcesDetectorViewModel s02 = this.f71054d.s0();
        if (s02 != null) {
            s02.K("ad_success");
        }
        DownloadResourcesDetectorViewModel s03 = this.f71054d.s0();
        if (s03 != null && (p11 = s03.p()) != null) {
            p11.q(5);
        }
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        b0 p11;
        super.p(biddingIntermediateMaterialBean);
        DownloadResourcesDetectorViewModel s02 = this.f71054d.s0();
        if (s02 != null) {
            s02.K("ad_load_fail");
        }
        DownloadResourcesDetectorViewModel s03 = this.f71054d.s0();
        if (s03 != null && (p11 = s03.p()) != null) {
            p11.q(5);
        }
    }
}
