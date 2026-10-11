/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1;
import di.a;
import kotlinx.coroutines.i;
import lg.a$a;

public final class VideoResolutionRatioInterceptView$rewardInterceptListener$1
extends a {
    final /* synthetic */ Context d;
    final /* synthetic */ VideoResolutionRatioInterceptView e;

    VideoResolutionRatioInterceptView$rewardInterceptListener$1(Context context, VideoResolutionRatioInterceptView videoResolutionRatioInterceptView) {
        this.d = context;
        this.e = videoResolutionRatioInterceptView;
    }

    public void i(TAdErrorCode object) {
        VideoResolutionRatioInterceptView.access$destroy(this.e);
        object = VideoResolutionRatioInterceptView.access$getCallback$p(this.e);
        if (object != null) {
            object.a();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object = this.d;
        boolean bl = object instanceof AppCompatActivity;
        if (!bl) return;
        object = (AppCompatActivity)object;
        Context context = object;
        if (object == null) return;
        object = this.e;
        BiddingVideoManager biddingVideoManager = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p((VideoResolutionRatioInterceptView)object);
        if (biddingVideoManager == null) return;
        int n8 = 4;
        AbsAdBidding.R0(biddingVideoManager, (Activity)context, biddingIntermediateMaterialBean, false, n8, null);
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        VideoResolutionRatioInterceptView.access$destroy(this.e);
    }

    public void n(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
    }

    public void o(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        int n8;
        Object object;
        VideoResolutionRatioInterceptView$rewardInterceptListener$1 videoResolutionRatioInterceptView$rewardInterceptListener$1 = this;
        Object object2 = VideoResolutionRatioInterceptView.access$getVideoDetailPlayBean$p(this.e);
        if (object2 != null) {
            LifecycleCoroutineScope lifecycleCoroutineScope;
            object = this.d;
            VideoResolutionRatioInterceptView videoResolutionRatioInterceptView = this.e;
            boolean bl = object instanceof AppCompatActivity;
            if (bl) {
                object = (AppCompatActivity)object;
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (lifecycleCoroutineScope = v.a((u)object)) != null) {
                VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1 videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1 = new VideoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1(videoResolutionRatioInterceptView, (PlaybackRecordTable)object2, null);
                int n9 = 3;
                i.d(lifecycleCoroutineScope, null, null, videoResolutionRatioInterceptView$rewardInterceptListener$1$onBiddingWrapperAdRewarded$1$1, n9, null);
            }
        }
        a$a a$a = lg.a.a;
        object2 = VideoResolutionRatioInterceptView.access$getClassTag(videoResolutionRatioInterceptView$rewardInterceptListener$1.e);
        object = new StringBuilder();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(" --> onBiddingWrapperAdRewarded() --> \u83b7\u53d6\u6fc0\u52b1 --> \u56de\u8c03\u51fa\u53bb");
        String string2 = ((StringBuilder)object).toString();
        int n10 = 4;
        String string3 = "premium_p";
        a$a.f(a$a, string3, string2, false, n10, null);
        object2 = videoResolutionRatioInterceptView$rewardInterceptListener$1.e;
        n8 = 8;
        ((View)object2).setVisibility(n8);
        object2 = VideoResolutionRatioInterceptView.access$getCallback$p(videoResolutionRatioInterceptView$rewardInterceptListener$1.e);
        if (object2 != null) {
            object2.d();
        }
    }

    public void p(BiddingIntermediateMaterialBean object) {
        VideoResolutionRatioInterceptView.access$destroy(this.e);
        object = VideoResolutionRatioInterceptView.access$getCallback$p(this.e);
        if (object != null) {
            object.a();
        }
    }
}

