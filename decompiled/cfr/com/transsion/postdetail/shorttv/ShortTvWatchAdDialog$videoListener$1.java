/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog$videoListener$1$onBiddingLoad$1;
import di.a;
import kotlinx.coroutines.i;

public final class ShortTvWatchAdDialog$videoListener$1
extends a {
    private boolean d;
    final /* synthetic */ ShortTvWatchAdDialog e;

    ShortTvWatchAdDialog$videoListener$1(ShortTvWatchAdDialog shortTvWatchAdDialog) {
        this.e = shortTvWatchAdDialog;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        ShortTvWatchAdDialog.e0(this.e);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.e);
        ShortTvWatchAdDialog shortTvWatchAdDialog = this.e;
        ShortTvWatchAdDialog$videoListener$1$onBiddingLoad$1 shortTvWatchAdDialog$videoListener$1$onBiddingLoad$1 = new ShortTvWatchAdDialog$videoListener$1$onBiddingLoad$1(shortTvWatchAdDialog, biddingIntermediateMaterialBean, null);
        i.d(lifecycleCoroutineScope, null, null, shortTvWatchAdDialog$videoListener$1$onBiddingLoad$1, 3, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        boolean bl = this.d;
        if (bl) {
            object = ShortTvWatchAdDialog.c0(this.e);
            String string2 = "ad_success";
            ((ShortTvPlayListViewModel)object).i(string2);
        } else {
            object = ShortTvWatchAdDialog.c0(this.e);
            String string3 = "ad_cancel";
            ((ShortTvPlayListViewModel)object).i(string3);
        }
        this.e.dismissAllowingStateLoss();
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.o(biddingIntermediateMaterialBean);
        this.d = true;
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        ShortTvWatchAdDialog.e0(this.e);
    }
}

