/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.content.Context;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.task.ad.BaseStageTaskAdHelper;
import com.transsion.rewardscenter.task.ad.b;
import com.transsion.rewardscenter.task.ad.c;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.task.ad.v;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskRewards;
import java.io.Serializable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class BaseStageTaskAdHelper$startClaim$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ MemberTaskItem $it;
    final /* synthetic */ v $item;
    int label;
    final /* synthetic */ BaseStageTaskAdHelper this$0;

    BaseStageTaskAdHelper$startClaim$1$1(MemberTaskItem memberTaskItem, BaseStageTaskAdHelper baseStageTaskAdHelper, v v8, Function0 function0, Continuation continuation) {
        this.$it = memberTaskItem;
        this.this$0 = baseStageTaskAdHelper;
        this.$item = v8;
        this.$callback = function0;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(v v8, BaseStageTaskAdHelper baseStageTaskAdHelper, Function0 function0, TaskRewards taskRewards) {
        return BaseStageTaskAdHelper$startClaim$1$1.h(v8, baseStageTaskAdHelper, function0, taskRewards);
    }

    public static /* synthetic */ Unit d(BaseStageTaskAdHelper baseStageTaskAdHelper, String string2, String string3) {
        return BaseStageTaskAdHelper$startClaim$1$1.g(baseStageTaskAdHelper, string2, string3);
    }

    private static final Unit g(BaseStageTaskAdHelper object, String object2, String string2) {
        object2 = BaseStageTaskAdHelper.a((BaseStageTaskAdHelper)object);
        if (object2 != null) {
            object2.b();
        }
        if (string2 == null) {
            object = BaseStageTaskAdHelper.b((BaseStageTaskAdHelper)object);
            int n8 = R$string.claim_failed;
            string2 = ((Context)object).getString(n8);
            object = "getString(...)";
            Intrinsics.g(string2, (String)object);
        }
        p.a(false, string2);
        return Unit.a;
    }

    private static final Unit h(v object, BaseStageTaskAdHelper object2, Function0 function0, TaskRewards taskRewards) {
        if (taskRewards != null) {
            Object object3 = taskRewards.getTips();
            if (object3 != null) {
                boolean bl = true;
                p.a(bl, (String)object3);
            }
            a$a a$a = a.a;
            object3 = taskRewards.getTaskInfo();
            Serializable serializable = taskRewards.getCurrentPoint();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("----> claimMemberShipReward: ");
            charSequence.append(object3);
            charSequence.append(", ");
            charSequence.append(serializable);
            String string2 = charSequence.toString();
            int n8 = 4;
            charSequence = "StageTaskAd";
            a$a.f(a$a, (String)charSequence, string2, false, n8, null);
            object3 = u.a;
            serializable = taskRewards.getTaskInfo();
            ((u)object3).b((v)object, (MemberTaskItem)serializable);
            object = BaseStageTaskAdHelper.a((BaseStageTaskAdHelper)object2);
            if (object != null) {
                object2 = taskRewards.getCurrentPoint();
                object.a((Integer)object2);
            }
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberTaskItem memberTaskItem = this.$it;
        BaseStageTaskAdHelper baseStageTaskAdHelper = this.this$0;
        v v8 = this.$item;
        Function0 function0 = this.$callback;
        object = new BaseStageTaskAdHelper$startClaim$1$1(memberTaskItem, baseStageTaskAdHelper, v8, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseStageTaskAdHelper$startClaim$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseStageTaskAdHelper$startClaim$1$1)object).invokeSuspend(object2);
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
            String string2 = this.$it.getTaskId();
            Object object3 = this.this$0;
            b b9 = new b((BaseStageTaskAdHelper)object3);
            object3 = this.$item;
            BaseStageTaskAdHelper baseStageTaskAdHelper = this.this$0;
            Function0 function0 = this.$callback;
            c c9 = new c((v)object3, baseStageTaskAdHelper, function0);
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

