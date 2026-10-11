/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.treasure;

import com.therouter.TheRouter;
import com.transsion.commercialization.task.treasure.TreasureStyleADialog;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.commercializationapi.ITaskCenterApi$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class TreasureStyleADialog$typePay$1$1$2$1$1$success$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $orderId;
    int label;
    final /* synthetic */ TreasureStyleADialog this$0;

    TreasureStyleADialog$typePay$1$1$2$1$1$success$1(String string2, TreasureStyleADialog treasureStyleADialog, Continuation continuation) {
        this.$orderId = string2;
        this.this$0 = treasureStyleADialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$orderId;
        TreasureStyleADialog treasureStyleADialog = this.this$0;
        object = new TreasureStyleADialog$typePay$1$1$2$1$1$success$1(string2, treasureStyleADialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TreasureStyleADialog$typePay$1$1$2$1$1$success$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TreasureStyleADialog$typePay$1$1$2$1$1$success$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw illegalStateException;
            }
            ResultKt.b(object);
        } else {
            Object object3;
            ResultKt.b(object);
            Object[] objectArray = new Object[]{};
            Class<ITaskCenterApi> clazz = ITaskCenterApi.class;
            Object object4 = object3 = TheRouter.d(clazz, objectArray);
            ITaskCenterApi iTaskCenterApi = (ITaskCenterApi)object3;
            if (iTaskCenterApi != null) {
                void var1_7;
                String string2 = this.$orderId;
                if (string2 == null) {
                    String string3 = "";
                }
                this.label = n9;
                String string4 = "";
                int n10 = 4;
                Object object5 = ITaskCenterApi$a.a(iTaskCenterApi, string4, (String)var1_7, false, this, n10, null);
                if (object5 == object2) {
                    return object2;
                }
            }
        }
        this.this$0.dismissAllowingStateLoss();
        return Unit.a;
    }
}

