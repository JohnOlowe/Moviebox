/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.DownloadTopIrregularView;
import di.a;

public final class DownloadTopIrregularView$a
extends a {
    final /* synthetic */ DownloadTopIrregularView d;

    DownloadTopIrregularView$a(DownloadTopIrregularView downloadTopIrregularView) {
        this.d = downloadTopIrregularView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        DownloadTopIrregularView.access$setMMaxEcpmObject$p(this.d, null);
        this.d.setVisibility(8);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        DownloadTopIrregularView.access$setMMaxEcpmObject$p(this.d, biddingIntermediateMaterialBean);
        this.d.showAd();
        DownloadTopIrregularView.access$setDefaultHeight(this.d);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        DownloadTopIrregularView.access$setMMaxEcpmObject$p(this.d, null);
        this.d.setVisibility(8);
    }
}

