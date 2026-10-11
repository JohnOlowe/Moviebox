/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import com.therouter.TheRouter;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RewardsCenterModel$drawTask$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $orderId;
    final /* synthetic */ boolean $showToast;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    RewardsCenterModel$drawTask$1(RewardsCenterModel rewardsCenterModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = rewardsCenterModel;
        this.$orderId = string2;
        this.$showToast = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RewardsCenterModel rewardsCenterModel = this.this$0;
        String string2 = this.$orderId;
        boolean bl = this.$showToast;
        object = new RewardsCenterModel$drawTask$1(rewardsCenterModel, string2, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RewardsCenterModel$drawTask$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RewardsCenterModel$drawTask$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        String string2;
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
        object = new Object[]{};
        Object object3 = ITaskCenterApi.class;
        object = (ITaskCenterApi)TheRouter.d(object3, (Object[])object);
        if (object == null) return Unit.a;
        object3 = this.this$0.k();
        String string3 = "";
        if (object3 == null) {
            object3 = string3;
        }
        if ((string2 = this.$orderId) != null) {
            string3 = string2;
        }
        boolean bl = this.$showToast;
        this.label = n9;
        object = object.a((String)object3, string3, bl, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

