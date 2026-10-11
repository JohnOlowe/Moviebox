package com.transsion.player.longvideo.intercept;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.strategy.d;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView$loadRewardedAd$1$1", f = "VideoResolutionRatioInterceptView.kt", l = {207}, m = "invokeSuspend")
/* compiled from: source */
final class VideoResolutionRatioInterceptView$loadRewardedAd$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    int label;
    final /* synthetic */ VideoResolutionRatioInterceptView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoResolutionRatioInterceptView$loadRewardedAd$1$1(VideoResolutionRatioInterceptView videoResolutionRatioInterceptView, AppCompatActivity appCompatActivity, Continuation<? super VideoResolutionRatioInterceptView$loadRewardedAd$1$1> continuation) {
        super(2, continuation);
        this.this$0 = videoResolutionRatioInterceptView;
        this.$activity = appCompatActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoResolutionRatioInterceptView$loadRewardedAd$1$1(this.this$0, this.$activity, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (this.this$0.f56986a == null) {
                this.this$0.f56986a = new BiddingVideoManager();
                BiddingVideoManager access$getRewardedAdManager$p = this.this$0.f56986a;
                if (access$getRewardedAdManager$p != null) {
                    access$getRewardedAdManager$p.O0("StreamVideoInterceptRewarded");
                }
                BiddingVideoManager access$getRewardedAdManager$p2 = this.this$0.f56986a;
                if (access$getRewardedAdManager$p2 != null) {
                    access$getRewardedAdManager$p2.M0(d.f51589a.a(this.this$0.f56987b));
                }
                BiddingVideoManager access$getRewardedAdManager$p3 = this.this$0.f56986a;
                if (access$getRewardedAdManager$p3 != null) {
                    access$getRewardedAdManager$p3.L0(this.$activity);
                }
                BiddingVideoManager access$getRewardedAdManager$p4 = this.this$0.f56986a;
                if (access$getRewardedAdManager$p4 != null) {
                    access$getRewardedAdManager$p4.N0(this.this$0.f56995j);
                }
            }
            BiddingVideoManager access$getRewardedAdManager$p5 = this.this$0.f56986a;
            if (access$getRewardedAdManager$p5 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(access$getRewardedAdManager$p5, 0, false, this, 3, (Object) null) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoResolutionRatioInterceptView$loadRewardedAd$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
