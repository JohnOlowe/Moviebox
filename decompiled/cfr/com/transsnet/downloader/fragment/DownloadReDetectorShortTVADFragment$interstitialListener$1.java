/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import di.a;
import kotlinx.coroutines.i;

public final class DownloadReDetectorShortTVADFragment$interstitialListener$1
extends a {
    final /* synthetic */ DownloadReDetectorShortTVADFragment d;

    DownloadReDetectorShortTVADFragment$interstitialListener$1(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        this.d = downloadReDetectorShortTVADFragment;
    }

    public void i(TAdErrorCode object) {
        Object object2;
        super.i((TAdErrorCode)object);
        object = this.d.s0();
        if (object != null) {
            object2 = "ad_load_fail";
            ((DownloadResourcesDetectorViewModel)object).K((String)object2);
        }
        if ((object = this.d.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 5;
            object2 = n8;
            ((b0)object).q(object2);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment = this.d;
        DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1 downloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1 = new DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1(downloadReDetectorShortTVADFragment, biddingIntermediateMaterialBean, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1, 3, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        Object object2;
        super.m((BiddingIntermediateMaterialBean)object);
        object = this.d.s0();
        if (object != null) {
            object2 = "ad_success";
            ((DownloadResourcesDetectorViewModel)object).K((String)object2);
        }
        if ((object = this.d.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 5;
            object2 = n8;
            ((b0)object).q(object2);
        }
    }

    public void p(BiddingIntermediateMaterialBean object) {
        Object object2;
        super.p((BiddingIntermediateMaterialBean)object);
        object = this.d.s0();
        if (object != null) {
            object2 = "ad_load_fail";
            ((DownloadResourcesDetectorViewModel)object).K((String)object2);
        }
        if ((object = this.d.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 5;
            object2 = n8;
            ((b0)object).q(object2);
        }
    }
}

