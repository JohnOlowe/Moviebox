package com.transsion.postdetail.layer.local;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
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
@DebugMetadata(c = "com.transsion.postdetail.layer.local.LocalBackAdHelper$show$1", f = "LocalBackAdHelper.kt", l = {140}, m = "invokeSuspend")
/* compiled from: source */
final class LocalBackAdHelper$show$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $genre;
    int label;
    final /* synthetic */ LocalBackAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalBackAdHelper$show$1(LocalBackAdHelper localBackAdHelper, String str, Continuation<? super LocalBackAdHelper$show$1> continuation) {
        super(2, continuation);
        this.this$0 = localBackAdHelper;
        this.$genre = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalBackAdHelper$show$1(this.this$0, this.$genre, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BiddingInterstitialManager e11 = this.this$0.f57825f;
            if (e11 != null) {
                e11.V();
            }
            this.this$0.f57825f = new BiddingInterstitialManager();
            BiddingInterstitialManager e12 = this.this$0.f57825f;
            if (e12 != null) {
                e12.O0(this.this$0.f57820a);
            }
            BiddingInterstitialManager e13 = this.this$0.f57825f;
            if (e13 != null) {
                e13.N0(this.this$0.n());
            }
            BiddingInterstitialManager e14 = this.this$0.f57825f;
            if (e14 != null) {
                e14.M0(d.f51589a.a(this.$genre));
            }
            BiddingInterstitialManager e15 = this.this$0.f57825f;
            if (e15 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(e15, 0, false, this, 3, (Object) null) == f11) {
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
        return ((LocalBackAdHelper$show$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
