package com.transsion.rewardscenter.model;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.rewardscenter.utils.n;
import com.transsion.rewardscenterapi.RewardsCenterData;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import up.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.model.RewardsCenterModel$fetchRewardsCenterData$1", f = "RewardsCenterModel.kt", l = {94}, m = "invokeSuspend")
/* compiled from: source */
final class RewardsCenterModel$fetchRewardsCenterData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RewardsCenterModel$fetchRewardsCenterData$1(Function0<Unit> function0, RewardsCenterModel rewardsCenterModel, Continuation<? super RewardsCenterModel$fetchRewardsCenterData$1> continuation) {
        super(2, continuation);
        this.$callback = function0;
        this.this$0 = rewardsCenterModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RewardsCenterModel$fetchRewardsCenterData$1 rewardsCenterModel$fetchRewardsCenterData$1 = new RewardsCenterModel$fetchRewardsCenterData$1(this.$callback, this.this$0, continuation);
        rewardsCenterModel$fetchRewardsCenterData$1.L$0 = obj;
        return rewardsCenterModel$fetchRewardsCenterData$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            RewardsCenterModel rewardsCenterModel = this.this$0;
            Result.Companion companion = Result.Companion;
            a d11 = rewardsCenterModel.s();
            this.label = 1;
            obj3 = a.C0728a.d(d11, (String) null, this, 1, (Object) null);
            if (obj3 == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
                obj3 = obj;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl((BaseDto) obj3);
        RewardsCenterModel rewardsCenterModel2 = this.this$0;
        if (Result.m8isSuccessimpl(obj2)) {
            BaseDto baseDto = (BaseDto) obj2;
            if (n.a(baseDto)) {
                RewardsCenterData rewardsCenterData = (RewardsCenterData) baseDto.getData();
                if (rewardsCenterData != null) {
                    rewardsCenterModel2.p().q(rewardsCenterData.getLottery());
                    rewardsCenterModel2.x().q(rewardsCenterData.getUser());
                    rewardsCenterModel2.r().q(rewardsCenterData.getRedeem());
                    rewardsCenterModel2.v().q(rewardsCenterData.getTask());
                    rewardsCenterModel2.t().q(rewardsCenterData.getRule());
                    a.C0299a aVar = lg.a.f27369a;
                    a.C0299a.f(aVar, "RewardsCenter", "fetchRewardsCenterData onSuccess: " + rewardsCenterData, false, 4, (Object) null);
                }
            } else {
                a.C0299a aVar2 = lg.a.f27369a;
                String code = baseDto.getCode();
                String msg = baseDto.getMsg();
                a.C0299a.f(aVar2, "RewardsCenter", "fetchRewardsCenterData onFailure: " + code + ", " + msg, false, 4, (Object) null);
            }
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj2);
        if (r02 != null) {
            a.C0299a aVar3 = lg.a.f27369a;
            String message = r02.getMessage();
            a.C0299a.f(aVar3, "RewardsCenter", "fetchRewardsCenterData error: " + message, false, 4, (Object) null);
        }
        Function0<Unit> function0 = this.$callback;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RewardsCenterModel$fetchRewardsCenterData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
