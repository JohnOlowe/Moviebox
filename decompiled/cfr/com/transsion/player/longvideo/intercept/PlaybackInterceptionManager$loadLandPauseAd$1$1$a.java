/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import di.a;

public final class PlaybackInterceptionManager$loadLandPauseAd$1$1$a
extends a {
    final /* synthetic */ PlaybackInterceptAdView d;
    final /* synthetic */ PlaybackInterceptionManager e;

    PlaybackInterceptionManager$loadLandPauseAd$1$1$a(PlaybackInterceptAdView playbackInterceptAdView, PlaybackInterceptionManager playbackInterceptionManager) {
        this.d = playbackInterceptAdView;
        this.e = playbackInterceptionManager;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = PlaybackInterceptionManager.q(this.e);
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        PlaybackInterceptionManager.u(this.e, null);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        PlaybackInterceptionManager playbackInterceptionManager;
        BiddingInterstitialManager biddingInterstitialManager;
        super.j(biddingIntermediateMaterialBean);
        Context context = this.d.getContext();
        if (context != null && (biddingInterstitialManager = PlaybackInterceptionManager.q(playbackInterceptionManager = this.e)) != null) {
            Context context2 = context;
            context2 = (AppCompatActivity)context;
            int n8 = 4;
            AbsAdBidding.R0(biddingInterstitialManager, (Activity)context2, biddingIntermediateMaterialBean, false, n8, null);
        }
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = PlaybackInterceptionManager.q(this.e);
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        PlaybackInterceptionManager.u(this.e, null);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = PlaybackInterceptionManager.q(this.e);
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        PlaybackInterceptionManager.u(this.e, null);
    }
}

