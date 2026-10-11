/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.secondfloor;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.secondfloor.TrendingTwoLevelIrregularView;
import di.a;

public final class TrendingTwoLevelIrregularView$a
extends a {
    final /* synthetic */ TrendingTwoLevelIrregularView d;

    TrendingTwoLevelIrregularView$a(TrendingTwoLevelIrregularView trendingTwoLevelIrregularView) {
        this.d = trendingTwoLevelIrregularView;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        TrendingTwoLevelIrregularView.access$setMMaxEcpmObject$p(this.d, null);
        object = this.d;
        Boolean bl = null;
        TrendingTwoLevelIrregularView.access$setAdLoading$p((TrendingTwoLevelIrregularView)object, false);
        object = TrendingTwoLevelIrregularView.access$getLoadedCallback$p(this.d);
        if (object != null) {
            bl = Boolean.FALSE;
            object.invoke(bl);
        }
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        TrendingTwoLevelIrregularView.access$setMMaxEcpmObject$p(this.d, (BiddingIntermediateMaterialBean)object);
        object = this.d;
        Boolean bl = null;
        TrendingTwoLevelIrregularView.access$setAdLoading$p((TrendingTwoLevelIrregularView)object, false);
        object = TrendingTwoLevelIrregularView.access$getLoadedCallback$p(this.d);
        if (object != null) {
            bl = Boolean.TRUE;
            object.invoke(bl);
        }
    }

    public void l(BiddingIntermediateMaterialBean object) {
        super.l((BiddingIntermediateMaterialBean)object);
        object = TrendingTwoLevelIrregularView.access$getClickCallback$p(this.d);
        if (object != null) {
            object.invoke();
        }
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        TrendingTwoLevelIrregularView.access$setMMaxEcpmObject$p(this.d, null);
    }
}

