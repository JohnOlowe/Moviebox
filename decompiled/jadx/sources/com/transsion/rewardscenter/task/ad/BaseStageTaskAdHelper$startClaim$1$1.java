package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper$startClaim$1$1", f = "BaseStageTaskAdHelper.kt", l = {268}, m = "invokeSuspend")
/* compiled from: source */
final class BaseStageTaskAdHelper$startClaim$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ MemberTaskItem $it;
    final /* synthetic */ v $item;
    int label;
    final /* synthetic */ BaseStageTaskAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseStageTaskAdHelper$startClaim$1$1(MemberTaskItem memberTaskItem, BaseStageTaskAdHelper baseStageTaskAdHelper, v vVar, Function0<Unit> function0, Continuation<? super BaseStageTaskAdHelper$startClaim$1$1> continuation) {
        super(2, continuation);
        this.$it = memberTaskItem;
        this.this$0 = baseStageTaskAdHelper;
        this.$item = vVar;
        this.$callback = function0;
    }

    /* access modifiers changed from: private */
    public static final Unit g(BaseStageTaskAdHelper baseStageTaskAdHelper, String str, String str2) {
        BaseStageTaskAdHelper.a a11 = baseStageTaskAdHelper.f59891d;
        if (a11 != null) {
            a11.b();
        }
        if (str2 == null) {
            str2 = baseStageTaskAdHelper.f59888a.getString(R$string.claim_failed);
            Intrinsics.g(str2, "getString(...)");
        }
        p.a(false, str2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(v vVar, BaseStageTaskAdHelper baseStageTaskAdHelper, Function0 function0, TaskRewards taskRewards) {
        if (taskRewards != null) {
            String tips = taskRewards.getTips();
            if (tips != null) {
                p.a(true, tips);
            }
            a.C0299a aVar = a.f27369a;
            MemberTaskItem taskInfo = taskRewards.getTaskInfo();
            Integer currentPoint = taskRewards.getCurrentPoint();
            a.C0299a.f(aVar, "StageTaskAd", "----> claimMemberShipReward: " + taskInfo + ", " + currentPoint, false, 4, (Object) null);
            u.f59977a.b(vVar, taskRewards.getTaskInfo());
            BaseStageTaskAdHelper.a a11 = baseStageTaskAdHelper.f59891d;
            if (a11 != null) {
                a11.a(taskRewards.getCurrentPoint());
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseStageTaskAdHelper$startClaim$1$1(this.$it, this.this$0, this.$item, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
            String taskId = this.$it.getTaskId();
            b bVar = new b(this.this$0);
            c cVar = new c(this.$item, this.this$0, this.$callback);
            this.label = 1;
            if (rewardsCenterApiHelper.u(taskId, bVar, cVar, this) == f11) {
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
        return ((BaseStageTaskAdHelper$startClaim$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
