package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.model.ClaimRewardViewModel$claim$1", f = "ClaimRewardViewModel.kt", l = {45}, m = "invokeSuspend")
/* compiled from: source */
final class ClaimRewardViewModel$claim$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $drawResultId;
    int label;
    final /* synthetic */ ClaimRewardViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ClaimRewardViewModel$claim$1(String str, ClaimRewardViewModel claimRewardViewModel, Continuation<? super ClaimRewardViewModel$claim$1> continuation) {
        super(2, continuation);
        this.$drawResultId = str;
        this.this$0 = claimRewardViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit g(ClaimRewardViewModel claimRewardViewModel, String str, String str2) {
        claimRewardViewModel.g().n(Boolean.FALSE);
        claimRewardViewModel.f().n(new Pair(str, str2));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(ClaimRewardViewModel claimRewardViewModel, ClaimResultData claimResultData) {
        claimRewardViewModel.g().n(Boolean.FALSE);
        claimRewardViewModel.e().n(Boolean.TRUE);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClaimRewardViewModel$claim$1(this.$drawResultId, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
            String str = this.$drawResultId;
            a aVar = new a(this.this$0);
            b bVar = new b(this.this$0);
            this.label = 1;
            if (rewardsCenterApiHelper.l(str, aVar, bVar, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ClaimRewardViewModel$claim$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
