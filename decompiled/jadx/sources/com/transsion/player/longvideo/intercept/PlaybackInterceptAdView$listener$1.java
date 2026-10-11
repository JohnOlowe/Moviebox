package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.player.longvideo.ui.LongVodUiType;
import cy.b;
import di.a;
import ho.j;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class PlaybackInterceptAdView$listener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ PlaybackInterceptAdView f56937d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ Context f56938e;

    PlaybackInterceptAdView$listener$1(PlaybackInterceptAdView playbackInterceptAdView, Context context) {
        this.f56937d = playbackInterceptAdView;
        this.f56938e = context;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        a.C0299a aVar = lg.a.f27369a;
        String access$getClassTag = this.f56937d.getClassTag();
        a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> listener --> onBiddingError() --> p0 = " + tAdErrorCode, false, 4, (Object) null);
        this.f56937d.n();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AppCompatActivity appCompatActivity;
        AppCompatActivity appCompatActivity2;
        String str;
        String str2;
        String str3;
        String str4;
        super.j(biddingIntermediateMaterialBean);
        this.f56937d.getBinding().f61849d.setVisibility(0);
        this.f56937d.setVisibility(0);
        Context context = this.f56938e;
        String str5 = null;
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            PlaybackInterceptAdView playbackInterceptAdView = this.f56937d;
            if (appCompatActivity.isDestroyed() || appCompatActivity.isFinishing()) {
                appCompatActivity2 = null;
            } else {
                appCompatActivity2 = appCompatActivity;
            }
            if (appCompatActivity2 != null) {
                b bVar = b.f72870a;
                BiddingNativeManager access$getLandAd$p = playbackInterceptAdView.f56925b;
                if (access$getLandAd$p != null) {
                    str = access$getLandAd$p.getSceneId();
                } else {
                    str = null;
                }
                playbackInterceptAdView.getBinding().f61850e.bindNativeView(playbackInterceptAdView.f56925b, bVar.a(appCompatActivity, str), biddingIntermediateMaterialBean);
                playbackInterceptAdView.onUiTypeChanged(LongVodUiType.PORTRAIT, (j) null);
                BiddingNativeManager access$getLandAd$p2 = playbackInterceptAdView.f56925b;
                if (access$getLandAd$p2 != null) {
                    str2 = access$getLandAd$p2.getSceneId();
                } else {
                    str2 = null;
                }
                if (!Intrinsics.c(str2, "VideoStartBidScene")) {
                    BiddingNativeManager access$getLandAd$p3 = playbackInterceptAdView.f56925b;
                    if (access$getLandAd$p3 != null) {
                        str4 = access$getLandAd$p3.getSceneId();
                    } else {
                        str4 = null;
                    }
                    if (!Intrinsics.c(str4, "VideoEndBidScene")) {
                        BiddingNativeManager access$getLandAd$p4 = playbackInterceptAdView.f56925b;
                        if (access$getLandAd$p4 != null) {
                            str5 = access$getLandAd$p4.getSceneId();
                        }
                        if (Intrinsics.c(str5, "VerticalPauseScene")) {
                            playbackInterceptAdView.getBinding().f61848c.setVisibility(8);
                            playbackInterceptAdView.getBinding().f61847b.setVisibility(0);
                            return;
                        }
                        return;
                    }
                }
                playbackInterceptAdView.getBinding().f61848c.setVisibility(0);
                playbackInterceptAdView.getBinding().f61847b.setVisibility(8);
                playbackInterceptAdView.p();
                BiddingNativeManager access$getLandAd$p5 = playbackInterceptAdView.f56925b;
                if (access$getLandAd$p5 == null || (str3 = access$getLandAd$p5.getSceneId()) == null) {
                    str3 = "";
                }
                playbackInterceptAdView.h(str3);
            }
        }
    }

    public void l(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        String str;
        super.l(biddingIntermediateMaterialBean);
        a.C0299a aVar = lg.a.f27369a;
        String access$getClassTag = this.f56937d.getClassTag();
        a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> listener --> onBiddingWrapperAdClick()", false, 4, (Object) null);
        if (biddingIntermediateMaterialBean != null) {
            str = biddingIntermediateMaterialBean.getSceneId();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, "VideoStartBidScene")) {
            this.f56937d.n();
        }
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.n(biddingIntermediateMaterialBean);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1(this.f56937d, biddingIntermediateMaterialBean, this.f56938e, (Continuation<? super PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1>) null), 3, (Object) null);
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        a.C0299a aVar = lg.a.f27369a;
        String access$getClassTag = this.f56937d.getClassTag();
        a.C0299a.f(aVar, "premium_p", access$getClassTag + " --> listener --> onBiddingWrapperAdShowError()", false, 4, (Object) null);
        this.f56937d.n();
    }
}
