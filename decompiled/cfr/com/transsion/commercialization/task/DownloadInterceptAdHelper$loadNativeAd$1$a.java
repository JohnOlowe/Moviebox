/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.commercialization.task.AdInterceptDialog;
import com.transsion.commercialization.task.DownloadInterceptAdHelper;
import di.a;

public final class DownloadInterceptAdHelper$loadNativeAd$1$a
extends a {
    final /* synthetic */ DownloadInterceptAdHelper d;

    DownloadInterceptAdHelper$loadNativeAd$1$a(DownloadInterceptAdHelper downloadInterceptAdHelper) {
        this.d = downloadInterceptAdHelper;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        DownloadInterceptAdHelper.f(this.d);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        this.d.o(biddingIntermediateMaterialBean);
    }

    public void l(BiddingIntermediateMaterialBean object) {
        super.l((BiddingIntermediateMaterialBean)object);
        object = DownloadInterceptAdHelper.c(this.d);
        if (object != null) {
            ((AdInterceptDialog)object).E0();
        }
    }
}

