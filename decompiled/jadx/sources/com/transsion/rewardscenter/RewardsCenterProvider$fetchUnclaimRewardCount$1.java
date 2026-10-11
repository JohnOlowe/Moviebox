package com.transsion.rewardscenter;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.rewardscenter.utils.n;
import com.transsion.rewardscenterapi.MineLotteryInfo;
import com.transsion.rewardscenterapi.PriceInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import up.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.RewardsCenterProvider$fetchUnclaimRewardCount$1", f = "RewardsCenterProvider.kt", l = {57}, m = "invokeSuspend")
/* compiled from: source */
final class RewardsCenterProvider$fetchUnclaimRewardCount$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RewardsCenterProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RewardsCenterProvider$fetchUnclaimRewardCount$1(RewardsCenterProvider rewardsCenterProvider, Continuation<? super RewardsCenterProvider$fetchUnclaimRewardCount$1> continuation) {
        super(2, continuation);
        this.this$0 = rewardsCenterProvider;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RewardsCenterProvider$fetchUnclaimRewardCount$1 rewardsCenterProvider$fetchUnclaimRewardCount$1 = new RewardsCenterProvider$fetchUnclaimRewardCount$1(this.this$0, continuation);
        rewardsCenterProvider$fetchUnclaimRewardCount$1.L$0 = obj;
        return rewardsCenterProvider$fetchUnclaimRewardCount$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        int i11;
        List<PriceInfo> priceItems;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            RewardsCenterProvider rewardsCenterProvider = this.this$0;
            Result.Companion companion = Result.Companion;
            a g11 = rewardsCenterProvider.k();
            this.label = 1;
            obj = a.C0728a.e(g11, (String) null, this, 1, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i12 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl((BaseDto) obj);
        RewardsCenterProvider rewardsCenterProvider2 = this.this$0;
        if (Result.m8isSuccessimpl(obj2)) {
            BaseDto baseDto = (BaseDto) obj2;
            if (n.a(baseDto)) {
                MineLotteryInfo mineLotteryInfo = (MineLotteryInfo) baseDto.getData();
                if (mineLotteryInfo == null || (priceItems = mineLotteryInfo.getPriceItems()) == null) {
                    i11 = 0;
                } else {
                    i11 = priceItems.size();
                }
                rewardsCenterProvider2.f59805c.n(Boxing.d(i11));
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.f(aVar, "RewardsCenter", "fetchUnclaimRewardCount: " + i11, false, 4, (Object) null);
            }
        }
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            a.C0299a aVar2 = lg.a.f27369a;
            String message = r102.getMessage();
            a.C0299a.f(aVar2, "RewardsCenter", "fetchUnclaimRewardCount error: " + message, false, 4, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RewardsCenterProvider$fetchUnclaimRewardCount$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
