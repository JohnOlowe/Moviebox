/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.dada;

import android.content.Context;
import android.view.View;
import com.transsion.rewardscenter.R$string;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.task.dada.DadaActivateView;
import com.transsion.rewardscenter.task.dada.DadaTaskState;
import com.transsion.rewardscenter.task.dada.n;
import com.transsion.rewardscenter.task.dada.o;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenter.utils.p;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskRewards;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import wp.a;

final class DadaActivateView$handleActionClick$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DadaActivateView this$0;

    DadaActivateView$handleActionClick$2(DadaActivateView dadaActivateView, Continuation continuation) {
        this.this$0 = dadaActivateView;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(DadaActivateView dadaActivateView, String string2, String string3) {
        return DadaActivateView$handleActionClick$2.g(dadaActivateView, string2, string3);
    }

    public static /* synthetic */ Unit d(DadaActivateView dadaActivateView, TaskRewards taskRewards) {
        return DadaActivateView$handleActionClick$2.h(dadaActivateView, taskRewards);
    }

    private static final Unit g(DadaActivateView object, String string2, String string3) {
        if (string3 == null) {
            object = ((View)object).getContext();
            int n8 = R$string.claim_failed;
            string3 = ((Context)object).getString(n8);
            object = "getString(...)";
            Intrinsics.g(string3, (String)object);
        }
        p.a(false, string3);
        return Unit.a;
    }

    private static final Unit h(DadaActivateView object, TaskRewards object2) {
        boolean bl = true;
        Object object3 = DadaTaskState.COMPLETED;
        DadaActivateView.access$setTaskState((DadaActivateView)object, (DadaTaskState)((Object)object3));
        if (object2 != null && (object2 = ((TaskRewards)object2).getCurrentPoint()) != null) {
            int n8 = ((Number)object2).intValue();
            object3 = DadaActivateView.access$getCtxConfig$p((DadaActivateView)object);
            if (object3 != null && (object3 = ((a)object3).c()) != null) {
                ((RewardsCenterModel)object3).C(n8);
            }
        }
        object2 = ((View)object).getContext();
        int n9 = R$string.claim_points_receive_tips;
        int n10 = (object = ((DadaActivateView)object).getStage2ndTaskInfo()) != null && (object = ((MemberTaskItem)object).getRewardAmount()) != null ? (Integer)object : 10;
        object = n10;
        Object[] objectArray = new Object[bl];
        objectArray[0] = object;
        object = ((Context)object2).getString(n9, objectArray);
        Intrinsics.g(object, "getString(...)");
        p.a(bl, (String)object);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        DadaActivateView dadaActivateView = this.this$0;
        object = new DadaActivateView$handleActionClick$2(dadaActivateView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DadaActivateView$handleActionClick$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DadaActivateView$handleActionClick$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = RewardsCenterApiHelper.a;
        Object object3 = this.this$0.getStage2ndTaskInfo();
        if (object3 != null) {
            object3 = ((MemberTaskItem)object3).getTaskId();
        } else {
            n8 = 0;
            object3 = null;
        }
        DadaActivateView dadaActivateView = this.this$0;
        n n10 = new n(dadaActivateView);
        dadaActivateView = this.this$0;
        o o8 = new o(dadaActivateView);
        this.label = n9;
        object = ((RewardsCenterApiHelper)object).u((String)object3, n10, o8, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

