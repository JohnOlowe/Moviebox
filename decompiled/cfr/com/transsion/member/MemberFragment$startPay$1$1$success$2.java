/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.therouter.TheRouter;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.commercializationapi.ITaskCenterApi$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberFragment$startPay$1$1$success$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $orderId;
    int label;

    MemberFragment$startPay$1$1$success$2(String string2, Continuation continuation) {
        this.$orderId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$orderId;
        object = new MemberFragment$startPay$1$1$success$2(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberFragment$startPay$1$1$success$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberFragment$startPay$1$1$success$2)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        void var1_7;
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw illegalStateException;
        }
        ResultKt.b(object);
        Object[] objectArray = new Object[]{};
        Class<ITaskCenterApi> clazz = ITaskCenterApi.class;
        Object object4 = object2 = TheRouter.d(clazz, objectArray);
        ITaskCenterApi iTaskCenterApi = (ITaskCenterApi)object2;
        if (iTaskCenterApi == null) return Unit.a;
        String string2 = this.$orderId;
        if (string2 == null) {
            String string3 = "";
        }
        this.label = n9;
        String string4 = "";
        int n10 = 4;
        Object object5 = ITaskCenterApi$a.a(iTaskCenterApi, string4, (String)var1_7, false, this, n10, null);
        if (object5 != object3) return Unit.a;
        return object3;
    }
}

