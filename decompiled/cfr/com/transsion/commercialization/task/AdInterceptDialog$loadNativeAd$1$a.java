/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.commercialization.task.AdInterceptDialog;
import di.a;

public final class AdInterceptDialog$loadNativeAd$1$a
extends a {
    final /* synthetic */ AdInterceptDialog d;

    AdInterceptDialog$loadNativeAd$1$a(AdInterceptDialog adInterceptDialog) {
        this.d = adInterceptDialog;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        AdInterceptDialog.x0(this.d);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        AdInterceptDialog.u0(this.d, biddingIntermediateMaterialBean);
        AdInterceptDialog.x0(this.d);
        AdInterceptDialog.r0(this.d);
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.l(biddingIntermediateMaterialBean);
        this.d.E0();
    }
}

