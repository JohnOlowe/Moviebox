/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import di.a;

public final class BiddingListManager$getDelegate$1$1$a
extends a {
    final /* synthetic */ BiddingListManager d;

    BiddingListManager$getDelegate$1$1$a(BiddingListManager biddingListManager) {
        this.d = biddingListManager;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = BiddingListManager.b(this.d);
        if (object != null) {
            ((BiddingNativeManager)object).V();
        }
        BiddingListManager.l(this.d, null);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        object = this.d;
        boolean bl = BiddingListManager.j((BiddingListManager)object);
        if (bl) {
            object = this.d;
            BiddingListManager.h((BiddingListManager)object);
        }
    }
}

