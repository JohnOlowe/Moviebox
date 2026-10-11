/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView;
import di.a;

public final class BiddingFloatingIrregularView$a
extends a {
    final /* synthetic */ BiddingFloatingIrregularView d;

    BiddingFloatingIrregularView$a(BiddingFloatingIrregularView biddingFloatingIrregularView) {
        this.d = biddingFloatingIrregularView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        BiddingFloatingIrregularView.access$hideAdView(this.d);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularView.access$setMMaxEcpmObject$p(this.d, biddingIntermediateMaterialBean);
        this.d.showAd();
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.l(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularView.access$setMMaxEcpmObject$p(this.d, null);
        BiddingFloatingIrregularView.access$setLastRefreshTime$p(this.d, 0L);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularView.access$hideAdView(this.d);
    }
}

