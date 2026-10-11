package com.transsion.rewardscenter.task.dada;

import android.content.Context;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import wp.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.task.dada.DadaActivateView$handleActionClick$1", f = "DaDaActivateView.kt", l = {251}, m = "invokeSuspend")
/* compiled from: source */
final class DadaActivateView$handleActionClick$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DadaActivateView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DadaActivateView$handleActionClick$1(DadaActivateView dadaActivateView, Continuation<? super DadaActivateView$handleActionClick$1> continuation) {
        super(2, continuation);
        this.this$0 = dadaActivateView;
    }

    /* access modifiers changed from: private */
    public static final Unit g(DadaActivateView dadaActivateView, String str, String str2) {
        if (str2 == null) {
            str2 = dadaActivateView.getContext().getString(R$string.claim_failed);
            Intrinsics.g(str2, "getString(...)");
        }
        p.a(false, str2);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(DadaActivateView dadaActivateView, TaskRewards taskRewards) {
        int i11;
        Integer rewardAmount;
        Integer currentPoint;
        RewardsCenterModel c11;
        dadaActivateView.setTaskState(DadaTaskState.CLAIMED_STAGE1);
        if (!(taskRewards == null || (currentPoint = taskRewards.getCurrentPoint()) == null)) {
            int intValue = currentPoint.intValue();
            a access$getCtxConfig$p = dadaActivateView.f60012b;
            if (!(access$getCtxConfig$p == null || (c11 = access$getCtxConfig$p.c()) == null)) {
                c11.C(intValue);
            }
        }
        Context context = dadaActivateView.getContext();
        int i12 = R$string.claim_points_receive_tips;
        MemberTaskItem stage1stTaskInfo = dadaActivateView.getStage1stTaskInfo();
        if (stage1stTaskInfo == null || (rewardAmount = stage1stTaskInfo.getRewardAmount()) == null) {
            i11 = 3;
        } else {
            i11 = rewardAmount.intValue();
        }
        String string = context.getString(i12, new Object[]{Integer.valueOf(i11)});
        Intrinsics.g(string, "getString(...)");
        p.a(true, string);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DadaActivateView$handleActionClick$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
            MemberTaskItem stage1stTaskInfo = this.this$0.getStage1stTaskInfo();
            if (stage1stTaskInfo != null) {
                str = stage1stTaskInfo.getTaskId();
            } else {
                str = null;
            }
            l lVar = new l(this.this$0);
            m mVar = new m(this.this$0);
            this.label = 1;
            if (rewardsCenterApiHelper.u(str, lVar, mVar, this) == f11) {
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
        return ((DadaActivateView$handleActionClick$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
