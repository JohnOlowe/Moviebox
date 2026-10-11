package com.transsion.ad.bidding.base;

import ce.b;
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
@DebugMetadata(c = "com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager$enterScene$1", f = "AbsBiddingInterceptHiSavanaAdManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class AbsBiddingInterceptHiSavanaAdManager$enterScene$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ AbsBiddingInterceptHiSavanaAdManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbsBiddingInterceptHiSavanaAdManager$enterScene$1(AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, String str, Continuation<? super AbsBiddingInterceptHiSavanaAdManager$enterScene$1> continuation) {
        super(2, continuation);
        this.this$0 = absBiddingInterceptHiSavanaAdManager;
        this.$sceneId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsBiddingInterceptHiSavanaAdManager$enterScene$1(this.this$0, this.$sceneId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            b e11 = this.this$0.e();
            if (e11 != null) {
                e11.enterScene(this.$sceneId, 1);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AbsBiddingInterceptHiSavanaAdManager$enterScene$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
