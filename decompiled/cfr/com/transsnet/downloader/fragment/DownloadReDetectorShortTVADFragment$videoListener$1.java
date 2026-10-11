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
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1;
import com.transsnet.downloader.viewmodel.DownloadResourcesDetectorViewModel;
import di.a;
import kotlinx.coroutines.i;

public final class DownloadReDetectorShortTVADFragment$videoListener$1
extends a {
    private boolean d;
    final /* synthetic */ DownloadReDetectorShortTVADFragment e;

    DownloadReDetectorShortTVADFragment$videoListener$1(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment) {
        this.e = downloadReDetectorShortTVADFragment;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        DownloadReDetectorShortTVADFragment.M0(this.e);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.e);
        DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment = this.e;
        DownloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1 downloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1 = new DownloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1(downloadReDetectorShortTVADFragment, biddingIntermediateMaterialBean, null);
        i.d(lifecycleCoroutineScope, null, null, downloadReDetectorShortTVADFragment$videoListener$1$onBiddingLoad$1, 3, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        Object object2;
        super.m((BiddingIntermediateMaterialBean)object);
        boolean bl = this.d;
        if (bl) {
            object = this.e.s0();
            if (object != null) {
                object2 = "ad_success";
                ((DownloadResourcesDetectorViewModel)object).K((String)object2);
            }
        } else {
            object = this.e.s0();
            if (object != null) {
                object2 = "ad_cancel";
                ((DownloadResourcesDetectorViewModel)object).K((String)object2);
            }
        }
        if ((object = this.e.s0()) != null && (object = ((DownloadResourcesDetectorViewModel)object).p()) != null) {
            int n8 = 5;
            object2 = n8;
            ((b0)object).q(object2);
        }
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        this.d = true;
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        DownloadReDetectorShortTVADFragment.M0(this.e);
    }
}

