/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.view.View;
import android.widget.FrameLayout;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import di.a;

public final class t$b
extends a {
    final /* synthetic */ View d;
    final /* synthetic */ FrameLayout e;

    t$b(View view, FrameLayout frameLayout) {
        this.d = view;
        this.e = frameLayout;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.e.setVisibility(8);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        this.d.setVisibility(8);
        this.e.setVisibility(0);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        this.e.setVisibility(8);
    }
}

