/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.content.Context;
import androidx.lifecycle.b0;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.rewardscenter.R$layout;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.task.member.BaseTaskCommonProvider;
import com.transsion.rewardscenter.task.member.b;
import com.transsion.rewardscenter.task.member.c;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import uh.b$a;

final class BaseTaskCommonProvider$startClaim$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ MemberTaskItem $item;
    int label;
    final /* synthetic */ BaseTaskCommonProvider this$0;

    BaseTaskCommonProvider$startClaim$1(MemberTaskItem memberTaskItem, BaseTaskCommonProvider baseTaskCommonProvider, Continuation continuation) {
        this.$item = memberTaskItem;
        this.this$0 = baseTaskCommonProvider;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(BaseTaskCommonProvider baseTaskCommonProvider, TaskRewards taskRewards) {
        return BaseTaskCommonProvider$startClaim$1.h(baseTaskCommonProvider, taskRewards);
    }

    public static /* synthetic */ Unit d(BaseTaskCommonProvider baseTaskCommonProvider, String string2, String string3) {
        return BaseTaskCommonProvider$startClaim$1.g(baseTaskCommonProvider, string2, string3);
    }

    private static final Unit g(BaseTaskCommonProvider object, String object2, String object3) {
        object2 = ((BaseTaskCommonProvider)object).B().c().o();
        object3 = Boolean.FALSE;
        ((b0)object2).n(object3);
        object = ((BaseItemProvider)object).k();
        int n8 = R$string.claim_points_failed_tips;
        object = ((Context)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        p.a(false, (String)object);
        return Unit.a;
    }

    private static final Unit h(BaseTaskCommonProvider object, TaskRewards object2) {
        float f9;
        int n8;
        int n9;
        int n10;
        Integer n11;
        int n12;
        int n13;
        b$a b$a;
        int n14 = 1;
        Object object3 = ((BaseTaskCommonProvider)object).B().c().o();
        Boolean bl = Boolean.FALSE;
        ((b0)object3).n(bl);
        object3 = ((BaseItemProvider)object).g();
        bl = null;
        int n15 = -1;
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            object3 = ((Iterable)object3).iterator();
            int n16 = 0;
            b$a = null;
            while ((n13 = object3.hasNext()) != 0) {
                Object object4;
                Object object5 = object3.next();
                n12 = n16 + 1;
                if (n16 < 0) {
                    CollectionsKt.u();
                }
                object5 = (MemberTaskItem)object5;
                Object object6 = ((MemberTaskItem)object5).getTaskId();
                n11 = null;
                if (object2 != null && (object4 = ((TaskRewards)object2).getTaskInfo()) != null) {
                    object4 = ((MemberTaskItem)object4).getTaskId();
                } else {
                    n10 = 0;
                    object4 = null;
                }
                n9 = Intrinsics.c(object6, object4);
                if (n9 != 0 && (object5 = ((MemberTaskItem)object5).getTaskId()) != null) {
                    MemberTaskItem memberTaskItem;
                    if (object2 != null) {
                        memberTaskItem = ((TaskRewards)object2).getTaskInfo();
                    } else {
                        n15 = 0;
                        memberTaskItem = null;
                    }
                    object5 = ((BaseItemProvider)object).g();
                    if (object5 != null && (object5 = ((BaseQuickAdapter)object5).getData()) != null && (object5 = (MemberTaskItem)object5.get(n16)) != null) {
                        if (memberTaskItem != null) {
                            object6 = memberTaskItem.getStatus();
                        } else {
                            n9 = 0;
                            object6 = null;
                        }
                        ((MemberTaskItem)object5).setStatus((Integer)object6);
                        if (memberTaskItem != null) {
                            object6 = memberTaskItem.getProgress();
                        } else {
                            n9 = 0;
                            object6 = null;
                        }
                        ((MemberTaskItem)object5).setProgress((Integer)object6);
                        if (memberTaskItem != null) {
                            n11 = memberTaskItem.getTotalProgress();
                        }
                        ((MemberTaskItem)object5).setTotalProgress(n11);
                    }
                    n15 = n16;
                }
                n16 = n12;
            }
        }
        if (object2 != null && (object2 = ((TaskRewards)object2).getCurrentPoint()) != null) {
            n8 = ((Number)object2).intValue();
            object3 = ((BaseTaskCommonProvider)object).B().c();
            ((RewardsCenterModel)object3).C(n8);
        }
        if (n15 < 0) {
            return Unit.a;
        }
        object2 = ((BaseItemProvider)object).g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null && (object2 = (MemberTaskItem)object2.get(n15)) != null && (object2 = ((MemberTaskItem)object2).getRewardAmount()) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        b$a = uh.b.a;
        n13 = R$layout.claim_succeed_layout;
        object3 = ((BaseItemProvider)object).k();
        n12 = R$string.claim_points_receive_tips;
        object2 = n8;
        Object[] objectArray = new Object[n14];
        objectArray[0] = object2;
        String string2 = ((Context)object3).getString(n12, objectArray);
        object2 = "getString(...)";
        Intrinsics.g(string2, (String)object2);
        n8 = 1115947008;
        f9 = 66.0f;
        n10 = a0.a(f9);
        int n17 = 8;
        n9 = 80;
        n11 = null;
        b$a.h(b$a, n13, string2, n9, 0, n10, n17, null);
        ((BaseTaskCommonProvider)object).G();
        object = ((BaseItemProvider)object).g();
        if (object != null) {
            ((RecyclerView$Adapter)object).notifyItemChanged(n15);
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberTaskItem memberTaskItem = this.$item;
        BaseTaskCommonProvider baseTaskCommonProvider = this.this$0;
        object = new BaseTaskCommonProvider$startClaim$1(memberTaskItem, baseTaskCommonProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseTaskCommonProvider$startClaim$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseTaskCommonProvider$startClaim$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = RewardsCenterApiHelper.a;
            String string2 = this.$item.getTaskId();
            BaseTaskCommonProvider baseTaskCommonProvider = this.this$0;
            b b9 = new b(baseTaskCommonProvider);
            baseTaskCommonProvider = this.this$0;
            c c9 = new c(baseTaskCommonProvider);
            this.label = n9;
            object = ((RewardsCenterApiHelper)object).u(string2, b9, c9, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

