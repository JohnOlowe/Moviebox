/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.widget.FrameLayout;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import di.a;

public final class t$a
extends a {
    final /* synthetic */ FrameLayout d;

    t$a(FrameLayout frameLayout) {
        this.d = frameLayout;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.d.setVisibility(8);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        this.d.setVisibility(0);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        this.d.setVisibility(8);
    }
}

