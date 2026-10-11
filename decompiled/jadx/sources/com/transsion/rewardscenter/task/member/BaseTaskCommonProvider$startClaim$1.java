package com.transsion.rewardscenter.task.member;

import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskRewards;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.task.member.BaseTaskCommonProvider$startClaim$1", f = "BaseTaskCommonProvider.kt", l = {122}, m = "invokeSuspend")
/* compiled from: source */
final class BaseTaskCommonProvider$startClaim$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MemberTaskItem $item;
    int label;
    final /* synthetic */ BaseTaskCommonProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseTaskCommonProvider$startClaim$1(MemberTaskItem memberTaskItem, BaseTaskCommonProvider baseTaskCommonProvider, Continuation<? super BaseTaskCommonProvider$startClaim$1> continuation) {
        super(2, continuation);
        this.$item = memberTaskItem;
        this.this$0 = baseTaskCommonProvider;
    }

    /* access modifiers changed from: private */
    public static final Unit g(BaseTaskCommonProvider baseTaskCommonProvider, String str, String str2) {
        baseTaskCommonProvider.B().c().o().n(Boolean.FALSE);
        String string = baseTaskCommonProvider.k().getString(R$string.claim_points_failed_tips);
        Intrinsics.g(string, "getString(...)");
        p.a(false, string);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(BaseTaskCommonProvider baseTaskCommonProvider, TaskRewards taskRewards) {
        int i11;
        List<Object> data;
        MemberTaskItem memberTaskItem;
        Integer rewardAmount;
        Integer currentPoint;
        List<Object> data2;
        String str;
        MemberTaskItem memberTaskItem2;
        List<Object> data3;
        MemberTaskItem memberTaskItem3;
        Integer num;
        Integer num2;
        MemberTaskItem taskInfo;
        baseTaskCommonProvider.B().c().o().n(Boolean.FALSE);
        BaseProviderMultiAdapter g11 = baseTaskCommonProvider.g();
        int i12 = -1;
        if (!(g11 == null || (data2 = g11.getData()) == null)) {
            int i13 = 0;
            for (Object next : data2) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    CollectionsKt.u();
                }
                MemberTaskItem memberTaskItem4 = (MemberTaskItem) next;
                String taskId = memberTaskItem4.getTaskId();
                Integer num3 = null;
                if (taskRewards == null || (taskInfo = taskRewards.getTaskInfo()) == null) {
                    str = null;
                } else {
                    str = taskInfo.getTaskId();
                }
                if (Intrinsics.c(taskId, str) && memberTaskItem4.getTaskId() != null) {
                    if (taskRewards != null) {
                        memberTaskItem2 = taskRewards.getTaskInfo();
                    } else {
                        memberTaskItem2 = null;
                    }
                    BaseProviderMultiAdapter g12 = baseTaskCommonProvider.g();
                    if (!(g12 == null || (data3 = g12.getData()) == null || (memberTaskItem3 = (MemberTaskItem) data3.get(i13)) == null)) {
                        if (memberTaskItem2 != null) {
                            num = memberTaskItem2.getStatus();
                        } else {
                            num = null;
                        }
                        memberTaskItem3.setStatus(num);
                        if (memberTaskItem2 != null) {
                            num2 = memberTaskItem2.getProgress();
                        } else {
                            num2 = null;
                        }
                        memberTaskItem3.setProgress(num2);
                        if (memberTaskItem2 != null) {
                            num3 = memberTaskItem2.getTotalProgress();
                        }
                        memberTaskItem3.setTotalProgress(num3);
                    }
                    i12 = i13;
                }
                i13 = i14;
            }
        }
        if (!(taskRewards == null || (currentPoint = taskRewards.getCurrentPoint()) == null)) {
            baseTaskCommonProvider.B().c().C(currentPoint.intValue());
        }
        if (i12 < 0) {
            return Unit.f74408a;
        }
        BaseProviderMultiAdapter g13 = baseTaskCommonProvider.g();
        if (g13 == null || (data = g13.getData()) == null || (memberTaskItem = (MemberTaskItem) data.get(i12)) == null || (rewardAmount = memberTaskItem.getRewardAmount()) == null) {
            i11 = 0;
        } else {
            i11 = rewardAmount.intValue();
        }
        b.a aVar = b.f35468a;
        int i15 = R$layout.claim_succeed_layout;
        String string = baseTaskCommonProvider.k().getString(R$string.claim_points_receive_tips, new Object[]{Integer.valueOf(i11)});
        Intrinsics.g(string, "getString(...)");
        b.a.h(aVar, i15, string, 80, 0, a0.a(66.0f), 8, (Object) null);
        baseTaskCommonProvider.G();
        BaseProviderMultiAdapter g14 = baseTaskCommonProvider.g();
        if (g14 != null) {
            g14.notifyItemChanged(i12);
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseTaskCommonProvider$startClaim$1(this.$item, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
            String taskId = this.$item.getTaskId();
            b bVar = new b(this.this$0);
            c cVar = new c(this.this$0);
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
        return ((BaseTaskCommonProvider$startClaim$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
