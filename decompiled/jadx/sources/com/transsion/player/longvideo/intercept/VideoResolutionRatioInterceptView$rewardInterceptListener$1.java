package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public final class VideoResolutionRatioInterceptView$rewardInterceptListener$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ Context f56996d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ VideoResolutionRatioInterceptView f56997e;

    VideoResolutionRatioInterceptView$rewardInterceptListener$1(Context context, VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        this.f56996d = context;
        this.f56997e = videoResolutionRatioInterceptView;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        this.f56997e.g();
        d access$getCallback$p = this.f56997e.f56988c;
        if (access$getCallback$p != null) {
            access$getCallback$p.a();
        }
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AppCompatActivity appCompatActivity;
        BiddingVideoManager access$getRewardedAdManager$p;
        Context context = this.f56996d;
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        AppCompatActivity appCompatActivity2 = appCompatActivity;
        if (appCompatActivity2 != null && (access$getRewardedAdManager$p = this.f56997e.f56986a) != null) {
            AbsAdBidding.R0(access$getRewardedAdManager$p, appCompatActivity2, biddingIntermediateMaterialBean, false, 4, (Object) null);
        }
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f56997e.g();
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        PlaybackRecordTable access$getVideoDetailPlayBean$p = this.f56997e.f56991f;
        if (access$getVideoDetailPlayBean$p != null) {
            Context context = this.f56996d;
            VideoResolutionRatioInterceptView videoResolutionRatioInterceptView = this.f56997e;
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            if (!(appCompatActivity == null || (a11 = v.a(appCompatActivity)) == null)) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1(videoResolutionRatioInterceptView, access$getVideoDetailPlayBean$p, (Continuation<? super VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1>) null), 3, (Object) null);
            }
        }
        a.C0299a.f(lg.a.f27369a, "premium_p", this.f56997e.getClassTag() + " --> onBiddingWrapperAdRewarded() --> 获取激励 --> 回调出去", false, 4, (Object) null);
        this.f56997e.setVisibility(8);
        d access$getCallback$p = this.f56997e.f56988c;
        if (access$getCallback$p != null) {
            access$getCallback$p.d();
        }
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        this.f56997e.g();
        d access$getCallback$p = this.f56997e.f56988c;
        if (access$getCallback$p != null) {
            access$getCallback$p.a();
        }
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
    }
}
