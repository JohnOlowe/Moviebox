/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.wrapperadapi.IWrapperAdApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import rm.e;

final class AppLifeStatusInterceptor$requestForBackToForeground$1
extends SuspendLambda
implements Function2 {
    int label;

    AppLifeStatusInterceptor$requestForBackToForeground$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new AppLifeStatusInterceptor$requestForBackToForeground$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AppLifeStatusInterceptor$requestForBackToForeground$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AppLifeStatusInterceptor$requestForBackToForeground$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object[] objectArray = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = e.a;
            n8 = 3;
            e.p((e)object, null, null, n8, null);
            Object[] objectArray2 = new Object[]{};
            object = (IWrapperAdApi)TheRouter.d(IWrapperAdApi.class, objectArray2);
            if (object != null) {
                this.label = n9;
                if ((object = object.c(this)) == objectArray) {
                    return objectArray;
                }
            }
        }
        objectArray = new Object[]{};
        object = (IMemberApi)TheRouter.d(IMemberApi.class, objectArray);
        if (object != null) {
            IMemberApi$a.a((IMemberApi)object, null, n9, null);
        }
        return Unit.a;
    }
}

