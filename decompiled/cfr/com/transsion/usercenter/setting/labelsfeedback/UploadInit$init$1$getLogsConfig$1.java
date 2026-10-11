/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import yw.a;

final class UploadInit$init$1$getLogsConfig$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    int label;

    UploadInit$init$1$getLogsConfig$1(Function1 function1, Continuation continuation) {
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        object = new UploadInit$init$1$getLogsConfig$1(function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UploadInit$init$1$getLogsConfig$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UploadInit$init$1$getLogsConfig$1)object).invokeSuspend(object2);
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
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = UploadInit.d(UploadInit.a);
            this.label = n9;
            n8 = 0;
            string2 = null;
            object = yw.a$a.a((a)object, null, this, n9, null);
            if (object == object2) {
                return object2;
            }
        }
        object = (BaseDto)object;
        object2 = lg.a.a;
        string2 = ((BaseDto)object).getCode();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getLogsConfig code=");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.f((a$a)object2, "UploadLoggerManager", string3, false, 4, null);
        object2 = this.$callback;
        object = ((BaseDto)object).getData();
        object2.invoke(object);
        return Unit.a;
    }
}

