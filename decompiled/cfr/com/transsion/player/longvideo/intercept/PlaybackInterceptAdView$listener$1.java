/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1;
import com.transsion.player.longvideo.ui.LongVodUiType;
import cy.b;
import di.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class PlaybackInterceptAdView$listener$1
extends a {
    final /* synthetic */ PlaybackInterceptAdView d;
    final /* synthetic */ Context e;

    PlaybackInterceptAdView$listener$1(PlaybackInterceptAdView playbackInterceptAdView, Context context) {
        this.d = playbackInterceptAdView;
        this.e = context;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        a$a a$a = lg.a.a;
        String string2 = PlaybackInterceptAdView.access$getClassTag(this.d);
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> listener --> onBiddingError() --> p0 = ");
        charSequence.append(tAdErrorCode);
        charSequence = charSequence.toString();
        a$a.f(a$a, "premium_p", (String)charSequence, false, 4, null);
        PlaybackInterceptAdView.access$onComplete(this.d);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void j(BiddingIntermediateMaterialBean object) {
        boolean bl;
        int n8;
        super.j((BiddingIntermediateMaterialBean)object);
        this.d.getBinding().d.setVisibility(0);
        this.d.setVisibility(0);
        Object object2 = this.e;
        boolean bl2 = object2 instanceof AppCompatActivity;
        String string2 = null;
        if (bl2) {
            object2 = (AppCompatActivity)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 == null) return;
        PlaybackInterceptAdView playbackInterceptAdView = this.d;
        boolean bl3 = ((Activity)object2).isDestroyed();
        if (bl3) return;
        bl3 = ((Activity)object2).isFinishing();
        if (bl3) return;
        Object object3 = object2;
        if (object3 == null) {
            return;
        }
        object3 = b.a;
        Object object4 = PlaybackInterceptAdView.access$getLandAd$p(playbackInterceptAdView);
        object4 = object4 != null ? ((AbsAdBidding)object4).getSceneId() : null;
        object2 = ((b)object3).a((Context)object2, (String)object4);
        object3 = playbackInterceptAdView.getBinding().e;
        object4 = PlaybackInterceptAdView.access$getLandAd$p(playbackInterceptAdView);
        ((NativeWrapperAdView)object3).bindNativeView((BiddingNativeManager)object4, (r)object2, (BiddingIntermediateMaterialBean)object);
        object = LongVodUiType.PORTRAIT;
        playbackInterceptAdView.onUiTypeChanged((LongVodUiType)((Object)object), null);
        object = PlaybackInterceptAdView.access$getLandAd$p(playbackInterceptAdView);
        if (object != null) {
            object = ((AbsAdBidding)object).getSceneId();
        } else {
            bl = false;
            object = null;
        }
        object2 = "VideoStartBidScene";
        bl = Intrinsics.c(object, object2);
        n8 = 8;
        if (!bl) {
            object = PlaybackInterceptAdView.access$getLandAd$p(playbackInterceptAdView);
            if (object != null) {
                object = ((AbsAdBidding)object).getSceneId();
            } else {
                bl = false;
                object = null;
            }
            object3 = "VideoEndBidScene";
            bl = Intrinsics.c(object, object3);
            if (!bl) {
                object = PlaybackInterceptAdView.access$getLandAd$p(playbackInterceptAdView);
                if (object != null) {
                    string2 = ((AbsAdBidding)object).getSceneId();
                }
                if (!(bl = Intrinsics.c(string2, object = "VerticalPauseScene"))) return;
                playbackInterceptAdView.getBinding().c.setVisibility(n8);
                object = playbackInterceptAdView.getBinding().b;
                ((View)object).setVisibility(0);
                return;
            }
        }
        playbackInterceptAdView.getBinding().c.setVisibility(0);
        ((View)playbackInterceptAdView.getBinding().b).setVisibility(n8);
        PlaybackInterceptAdView.access$startBubbleTipAnimation(playbackInterceptAdView);
        object = PlaybackInterceptAdView.access$getLandAd$p(playbackInterceptAdView);
        if (object == null || (object = ((AbsAdBidding)object).getSceneId()) == null) {
            object = "";
        }
        PlaybackInterceptAdView.access$adShowCountDown(playbackInterceptAdView, (String)object);
    }

    public void l(BiddingIntermediateMaterialBean object) {
        boolean bl;
        super.l((BiddingIntermediateMaterialBean)object);
        Object object2 = lg.a.a;
        String string2 = PlaybackInterceptAdView.access$getClassTag(this.d);
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> listener --> onBiddingWrapperAdClick()");
        charSequence = charSequence.toString();
        int n8 = 4;
        string2 = "premium_p";
        a$a.f((a$a)object2, string2, (String)charSequence, false, n8, null);
        if (object != null) {
            object = ((BiddingIntermediateMaterialBean)object).getSceneId();
        } else {
            bl = false;
            object = null;
        }
        object2 = "VideoStartBidScene";
        bl = Intrinsics.c(object, object2);
        if (bl) {
            object = this.d;
            PlaybackInterceptAdView.access$onComplete((PlaybackInterceptAdView)object);
        }
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.n(biddingIntermediateMaterialBean);
        n0 n02 = o0.a(y0.b());
        PlaybackInterceptAdView playbackInterceptAdView = this.d;
        Context context = this.e;
        PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1 playbackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1 = new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1(playbackInterceptAdView, biddingIntermediateMaterialBean, context, null);
        i.d(n02, null, null, playbackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1, 3, null);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        a$a a$a = lg.a.a;
        object = PlaybackInterceptAdView.access$getClassTag(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> listener --> onBiddingWrapperAdShowError()");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "premium_p", string2, false, 4, null);
        PlaybackInterceptAdView.access$onComplete(this.d);
    }
}

