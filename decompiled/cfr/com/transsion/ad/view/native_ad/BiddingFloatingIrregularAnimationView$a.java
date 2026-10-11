/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;
import di.a;

public final class BiddingFloatingIrregularAnimationView$a
extends a {
    final /* synthetic */ BiddingFloatingIrregularAnimationView d;

    BiddingFloatingIrregularAnimationView$a(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView) {
        this.d = biddingFloatingIrregularAnimationView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.d.setVisibility(8);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        BiddingFloatingIrregularAnimationView.access$setMMaxEcpmObject$p(this.d, biddingIntermediateMaterialBean);
        this.d.setEcpmObject(biddingIntermediateMaterialBean);
        this.d.showMedia();
        BiddingFloatingIrregularAnimationView.access$getCloseImg$p(this.d).setVisibility(0);
        this.d.setVisibility(0);
    }
}

