/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.wrapperad.view.NativeSlideshowView;
import com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1;
import com.transsion.wrapperad.view.m;
import di.a;
import kotlinx.coroutines.i;

public final class NativeSlideshowView$loadBottomAd$1
extends a {
    final /* synthetic */ NativeSlideshowView d;

    NativeSlideshowView$loadBottomAd$1(NativeSlideshowView nativeSlideshowView) {
        this.d = nativeSlideshowView;
    }

    public static /* synthetic */ void x(NativeSlideshowView nativeSlideshowView) {
        NativeSlideshowView$loadBottomAd$1.y(nativeSlideshowView);
    }

    private static final void y(NativeSlideshowView nativeSlideshowView) {
        int n8;
        Object object = NativeSlideshowView.access$getVTop$p(nativeSlideshowView);
        if (object != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
        if ((object = NativeSlideshowView.access$getVBottom$p(nativeSlideshowView)) != null) {
            n8 = 0;
            ((View)object).setVisibility(0);
        }
        if ((object = NativeSlideshowView.access$getTopNative$p(nativeSlideshowView)) != null) {
            ((BiddingNativeManager)object).V();
        }
        NativeSlideshowView.access$setTopNative$p(nativeSlideshowView, null);
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        NativeSlideshowView.access$postDelayedLoadAd(this.d, true);
    }

    public void j(BiddingIntermediateMaterialBean object) {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Object object2;
        boolean bl;
        Context context;
        super.j((BiddingIntermediateMaterialBean)object);
        Object object3 = this.d.getContext();
        if (object3 != null && (context = (bl = (context = ((View)(object2 = this.d)).getContext()) instanceof AppCompatActivity) ? (AppCompatActivity)context : null) != null && (lifecycleCoroutineScope = v.a((u)((Object)context))) != null) {
            NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1 nativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1 = new NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1((Context)object3, (NativeSlideshowView)object2, (BiddingIntermediateMaterialBean)object, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, nativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1, n8, null);
        }
        object = NativeSlideshowView.access$getMHandler$p(this.d);
        object3 = this.d;
        object2 = new m((NativeSlideshowView)object3);
        ((Handler)object).postDelayed((Runnable)object2, 300L);
        NativeSlideshowView.j(this.d, false, 1, null);
    }
}

