package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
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
@DebugMetadata(c = "com.transsion.rewardscenter.model.RewardsCenterModel$claim$1", f = "RewardsCenterModel.kt", l = {207}, m = "invokeSuspend")
/* compiled from: source */
final class RewardsCenterModel$claim$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $drawResultId;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RewardsCenterModel$claim$1(String str, RewardsCenterModel rewardsCenterModel, Continuation<? super RewardsCenterModel$claim$1> continuation) {
        super(2, continuation);
        this.$drawResultId = str;
        this.this$0 = rewardsCenterModel;
    }

    /* access modifiers changed from: private */
    public static final Unit g(RewardsCenterModel rewardsCenterModel, String str, String str2, String str3) {
        b0 o11 = rewardsCenterModel.o();
        Boolean bool = Boolean.FALSE;
        o11.n(bool);
        rewardsCenterModel.A((String) null);
        rewardsCenterModel.n().n(new Pair(str, bool));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(RewardsCenterModel rewardsCenterModel, String str, ClaimResultData claimResultData) {
        rewardsCenterModel.o().n(Boolean.FALSE);
        rewardsCenterModel.A((String) null);
        rewardsCenterModel.n().n(new Pair(str, Boolean.TRUE));
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardsCenterModel$claim$1(this.$drawResultId, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
            String str = this.$drawResultId;
            f fVar = new f(this.this$0, str);
            g gVar = new g(this.this$0, this.$drawResultId);
            this.label = 1;
            if (rewardsCenterApiHelper.l(str, fVar, gVar, this) == f11) {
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
        return ((RewardsCenterModel$claim$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
