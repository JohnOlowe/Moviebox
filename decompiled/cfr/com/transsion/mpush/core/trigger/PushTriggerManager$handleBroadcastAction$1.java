/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import com.transsion.mpush.core.trigger.PushTriggerManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;

final class PushTriggerManager$handleBroadcastAction$1
extends SuspendLambda
implements Function2 {
    int label;

    PushTriggerManager$handleBroadcastAction$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new PushTriggerManager$handleBroadcastAction$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTriggerManager$handleBroadcastAction$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTriggerManager$handleBroadcastAction$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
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
            this.label = n9;
            long l8 = 2000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        a$a a$a = a.a;
        String[] stringArray = new String[]{"\u3010\u89e6\u53d1\u7ba1\u7406\u3011\u5ef6\u8fdf\u5b8c\u6210\uff0c\u89e6\u53d1\u89e3\u9501\u63a8\u9001\u68c0\u6d4b"};
        a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
        PushTriggerManager.a.g("\u89e3\u9501", 2);
        return Unit.a;
    }
}

