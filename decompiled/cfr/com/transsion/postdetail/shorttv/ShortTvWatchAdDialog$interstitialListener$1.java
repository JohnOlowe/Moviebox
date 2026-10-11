/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1;
import di.a;
import kotlinx.coroutines.i;

public final class ShortTvWatchAdDialog$interstitialListener$1
extends a {
    final /* synthetic */ ShortTvWatchAdDialog d;

    ShortTvWatchAdDialog$interstitialListener$1(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        this.d = shortTvWatchAdDialog;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        ShortTvWatchAdDialog.c0(this.d).i("ad_load_fail");
        this.d.dismissAllowingStateLoss();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.d);
        ShortTvWatchAdDialog shortTvWatchAdDialog = this.d;
        ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1 shortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1 = new ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1(shortTvWatchAdDialog, biddingIntermediateMaterialBean, null);
        i.d(lifecycleCoroutineScope, null, null, shortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1, 3, null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        ShortTvWatchAdDialog.c0(this.d).i("ad_success");
        this.d.dismissAllowingStateLoss();
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        ShortTvWatchAdDialog.c0(this.d).i("ad_load_fail");
        this.d.dismissAllowingStateLoss();
    }
}

