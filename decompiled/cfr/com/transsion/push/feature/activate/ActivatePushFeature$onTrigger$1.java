/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.activate;

import com.transsion.push.feature.activate.ActivatePushFeature;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class ActivatePushFeature$onTrigger$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ActivatePushFeature this$0;

    ActivatePushFeature$onTrigger$1(ActivatePushFeature activatePushFeature, Continuation continuation) {
        this.this$0 = activatePushFeature;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ActivatePushFeature activatePushFeature = this.this$0;
        ActivatePushFeature$onTrigger$1 activatePushFeature$onTrigger$1 = new ActivatePushFeature$onTrigger$1(activatePushFeature, continuation);
        activatePushFeature$onTrigger$1.L$0 = object;
        return activatePushFeature$onTrigger$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ActivatePushFeature$onTrigger$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ActivatePushFeature$onTrigger$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.this$0;
            Object object2 = Result.Companion;
            ActivatePushFeature.a((ActivatePushFeature)object);
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            object = Result.exceptionOrNull-impl(object);
            if (object != null) {
                object2 = a.a;
                CharSequence charSequence = new StringBuilder();
                charSequence.append("\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u5904\u7406\u5f02\u5e38\uff1a");
                charSequence.append(object);
                String string2 = charSequence.toString();
                int n9 = 4;
                charSequence = "PushRegisterManager";
                a$a.l((a$a)object2, (String)charSequence, string2, false, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

