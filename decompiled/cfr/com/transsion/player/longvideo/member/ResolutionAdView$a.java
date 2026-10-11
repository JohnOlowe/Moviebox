/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.player.longvideo.member.ResolutionAdView;
import com.transsion.player.longvideo.member.e;
import di.a;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ResolutionAdView$a
extends a {
    final /* synthetic */ ResolutionAdView d;

    ResolutionAdView$a(ResolutionAdView resolutionAdView) {
        this.d = resolutionAdView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        ResolutionAdView.access$isLoading$p(this.d).set(false);
        ResolutionAdView.access$stopRefreshAnimation(this.d);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        ResolutionAdView.access$setMaxEcpmObject$p(this.d, (BiddingIntermediateMaterialBean)object);
        Object object2 = ResolutionAdView.access$getBinding$p((ResolutionAdView)this.d).h;
        BiddingNativeManager biddingNativeManager = ResolutionAdView.access$getNativeManager$p(this.d);
        e e9 = ResolutionAdView.access$getViewBinder$p(this.d);
        ((NativeWrapperAdView)object2).bindNativeView(biddingNativeManager, e9, (BiddingIntermediateMaterialBean)object);
        object = ResolutionAdView.access$isLoading$p(this.d);
        object2 = null;
        ((AtomicBoolean)object).set(false);
        ResolutionAdView.access$stopRefreshAnimation(this.d);
        object = ResolutionAdView.access$getAdCallback$p(this.d);
        if (object != null) {
            object2 = Boolean.TRUE;
            object.invoke(object2);
        }
    }

    public void l(BiddingIntermediateMaterialBean object) {
        super.l((BiddingIntermediateMaterialBean)object);
        object = ResolutionAdView.access$getListener$p(this.d);
        if (object != null) {
            object.onSuccess();
        }
    }
}

