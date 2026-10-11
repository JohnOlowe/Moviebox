/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.view.View;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.BiddingRectangleIrregularView;
import di.a;

public final class BiddingRectangleIrregularView$a
extends a {
    final /* synthetic */ BiddingRectangleIrregularView d;

    BiddingRectangleIrregularView$a(BiddingRectangleIrregularView biddingRectangleIrregularView) {
        this.d = biddingRectangleIrregularView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        BiddingRectangleIrregularView.access$setMMaxEcpmObject$p(this.d, null);
        Object object = this.d;
        int n8 = 8;
        ((View)object).setVisibility(n8);
        object = BiddingRectangleIrregularView.access$getMIrregularAdListener$p(this.d);
        if (object != null) {
            ((a)object).i(tAdErrorCode);
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        BiddingRectangleIrregularView.access$setMMaxEcpmObject$p(this.d, biddingIntermediateMaterialBean);
        this.d.showAd();
    }
}

