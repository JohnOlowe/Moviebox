package com.transsion.commercialization.task;

import android.content.Context;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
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
@DebugMetadata(c = "com.transsion.commercialization.task.DownloadInterceptDialog$loadInterstitialAd$1$1", f = "DownloadInterceptDialog.kt", l = {497}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadInterceptDialog$loadInterstitialAd$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $it;
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadInterceptDialog$loadInterstitialAd$1$1(DownloadInterceptDialog downloadInterceptDialog, Context context, Continuation<? super DownloadInterceptDialog$loadInterstitialAd$1$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadInterceptDialog;
        this.$it = context;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadInterceptDialog$loadInterstitialAd$1$1(this.this$0, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BiddingInterstitialManager A0 = this.this$0.f53063t;
            if (A0 != null) {
                A0.V();
            }
            this.this$0.f53063t = new BiddingInterstitialManager();
            BiddingInterstitialManager A02 = this.this$0.f53063t;
            if (A02 != null) {
                A02.O0(this.this$0.f53061r);
            }
            BiddingInterstitialManager A03 = this.this$0.f53063t;
            if (A03 != null) {
                A03.L0(this.$it);
            }
            BiddingInterstitialManager A04 = this.this$0.f53063t;
            if (A04 != null) {
                A04.N0(this.this$0.f53066w);
            }
            BiddingInterstitialManager A05 = this.this$0.f53063t;
            if (A05 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(A05, 0, false, this, 3, (Object) null) == f11) {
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
        return ((DownloadInterceptDialog$loadInterstitialAd$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
