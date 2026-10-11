/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.strategy.d;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class VideoResolutionRatioInterceptView$loadRewardedAd$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatActivity $activity;
    int label;
    final /* synthetic */ VideoResolutionRatioInterceptView this$0;

    VideoResolutionRatioInterceptView$loadRewardedAd$1$1(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, AppCompatActivity appCompatActivity, Continuation continuation) {
        this.this$0 = videoResolutionRatioInterceptView;
        this.$activity = appCompatActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoResolutionRatioInterceptView videoResolutionRatioInterceptView = this.this$0;
        AppCompatActivity appCompatActivity = this.$activity;
        object = new VideoResolutionRatioInterceptView$loadRewardedAd$1$1(videoResolutionRatioInterceptView, appCompatActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoResolutionRatioInterceptView$loadRewardedAd$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoResolutionRatioInterceptView$loadRewardedAd$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p(this.this$0);
        if (object == null) {
            object = this.this$0;
            Object object4 = new BiddingVideoManager();
            VideoResolutionRatioInterceptView.access$setRewardedAdManager$p((VideoResolutionRatioInterceptView)object, (BiddingVideoManager)object4);
            object = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p(this.this$0);
            if (object != null) {
                object4 = "StreamVideoInterceptRewarded";
                ((AbsAdBidding)object).O0((String)object4);
            }
            if ((object = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p(this.this$0)) != null) {
                object4 = d.a;
                object2 = VideoResolutionRatioInterceptView.access$getGenre$p(this.this$0);
                object4 = ((d)object4).a((String)object2);
                ((AbsAdBidding)object).M0((Map)object4);
            }
            if ((object = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p(this.this$0)) != null) {
                object4 = this.$activity;
                ((AbsAdBidding)object).L0((Context)object4);
            }
            if ((object = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p(this.this$0)) != null) {
                object4 = VideoResolutionRatioInterceptView.access$getRewardInterceptListener$p(this.this$0);
                ((AbsAdBidding)object).N0((a)object4);
            }
        }
        if ((object2 = VideoResolutionRatioInterceptView.access$getRewardedAdManager$p((VideoResolutionRatioInterceptView)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object2, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

