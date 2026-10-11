/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.BiddingFloatingIrregularAnimationView;
import di.a;

public final class BiddingFloatingIrregularAnimationView$a
extends a {
    final /* synthetic */ BiddingFloatingIrregularAnimationView d;

    BiddingFloatingIrregularAnimationView$a(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        this.d = biddingFloatingIrregularAnimationView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        BiddingFloatingIrregularAnimationView.access$hideAdView(this.d);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularAnimationView.access$setMMaxEcpmObject$p(this.d, biddingIntermediateMaterialBean);
        this.d.showAd();
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.l(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularAnimationView.access$setMMaxEcpmObject$p(this.d, null);
        BiddingFloatingIrregularAnimationView.access$setLastRefreshTime$p(this.d, 0L);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularAnimationView.access$hideAdView(this.d);
    }
}

