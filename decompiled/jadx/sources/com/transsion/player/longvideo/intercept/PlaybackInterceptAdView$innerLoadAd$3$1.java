package com.transsion.player.longvideo.intercept;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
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
@DebugMetadata(c = "com.transsion.player.longvideo.intercept.PlaybackInterceptAdView$innerLoadAd$3$1", f = "PlaybackInterceptAdView.kt", l = {357}, m = "invokeSuspend")
/* compiled from: source */
final class PlaybackInterceptAdView$innerLoadAd$3$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PlaybackInterceptAdView$innerLoadAd$3$1(PlaybackInterceptAdView playbackInterceptAdView, String str, AppCompatActivity appCompatActivity, Continuation<? super PlaybackInterceptAdView$innerLoadAd$3$1> continuation) {
        super(2, continuation);
        this.this$0 = playbackInterceptAdView;
        this.$sceneId = str;
        this.$activity = appCompatActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlaybackInterceptAdView$innerLoadAd$3$1(this.this$0, this.$sceneId, this.$activity, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f56925b = new BiddingNativeManager();
            BiddingNativeManager access$getLandAd$p = this.this$0.f56925b;
            if (access$getLandAd$p != null) {
                access$getLandAd$p.O0(this.$sceneId);
            }
            BiddingNativeManager access$getLandAd$p2 = this.this$0.f56925b;
            if (access$getLandAd$p2 != null) {
                access$getLandAd$p2.M0(d.f51589a.a(this.this$0.f56927d));
            }
            BiddingNativeManager access$getLandAd$p3 = this.this$0.f56925b;
            if (access$getLandAd$p3 != null) {
                access$getLandAd$p3.L0(this.$activity);
            }
            BiddingNativeManager access$getLandAd$p4 = this.this$0.f56925b;
            if (access$getLandAd$p4 != null) {
                access$getLandAd$p4.N0(this.this$0.f56934k);
            }
            BiddingNativeManager access$getLandAd$p5 = this.this$0.f56925b;
            if (access$getLandAd$p5 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(access$getLandAd$p5, 0, false, this, 3, (Object) null) == f11) {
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
        return ((PlaybackInterceptAdView$innerLoadAd$3$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
