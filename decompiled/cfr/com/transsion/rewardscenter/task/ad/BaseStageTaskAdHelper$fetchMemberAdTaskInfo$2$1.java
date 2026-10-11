/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.rewardscenter.task.ad.a;
import com.transsion.rewardscenter.task.ad.u;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.AdTaskInfo;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    int label;

    BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1(Function0 function0, Continuation continuation) {
        this.$callback = function0;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(Function0 function0, AdTaskInfo adTaskInfo) {
        return BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1.d(function0, adTaskInfo);
    }

    private static final Unit d(Function0 function0, AdTaskInfo object) {
        if (object != null && (object = ((AdTaskInfo)object).getList()) != null) {
            u u8 = u.a;
            u8.r((List)object);
        }
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function0 function0 = this.$callback;
        object = new BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1(function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseStageTaskAdHelper$fetchMemberAdTaskInfo$2$1)object).invokeSuspend(object2);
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
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.a;
            object = this.$callback;
            a a9 = new a((Function0)object);
            this.label = n9;
            n9 = 0;
            int n10 = 1;
            object = RewardsCenterApiHelper.o(rewardsCenterApiHelper, null, a9, this, n10, null);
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

