/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.commercialization.task.treasure.TreasureAdView;
import com.transsion.commercialization.task.treasure.d;
import di.a;
import java.util.concurrent.atomic.AtomicBoolean;

public final class TreasureAdView$a
extends a {
    final /* synthetic */ TreasureAdView d;

    TreasureAdView$a(TreasureAdView treasureAdView) {
        this.d = treasureAdView;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = TreasureAdView.access$isLoading$p(this.d);
        Boolean bl = null;
        ((AtomicBoolean)object).set(false);
        object = TreasureAdView.access$getAdCallback$p(this.d);
        if (object != null) {
            bl = Boolean.FALSE;
            object.invoke(bl);
        }
        TreasureAdView.access$stopRefreshAnimation(this.d);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        TreasureAdView.access$setMaxEcpmObject$p(this.d, (BiddingIntermediateMaterialBean)object);
        Object object2 = TreasureAdView.access$getBinding$p((TreasureAdView)this.d).d;
        BiddingNativeManager biddingNativeManager = TreasureAdView.access$getNativeManager$p(this.d);
        d d9 = TreasureAdView.access$getViewBinder$p(this.d);
        ((NativeWrapperAdView)object2).bindNativeView(biddingNativeManager, d9, (BiddingIntermediateMaterialBean)object);
        object = TreasureAdView.access$isLoading$p(this.d);
        object2 = null;
        ((AtomicBoolean)object).set(false);
        TreasureAdView.access$stopRefreshAnimation(this.d);
        object = TreasureAdView.access$getAdCallback$p(this.d);
        if (object != null) {
            object2 = Boolean.TRUE;
            object.invoke(object2);
        }
    }

    public void l(BiddingIntermediateMaterialBean object) {
        super.l((BiddingIntermediateMaterialBean)object);
        object = TreasureAdView.access$getListener$p(this.d);
        if (object != null) {
            object.a();
        }
    }
}

