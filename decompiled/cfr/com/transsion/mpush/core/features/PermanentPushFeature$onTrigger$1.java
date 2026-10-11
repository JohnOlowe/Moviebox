/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.PermanentPushFeature;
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

final class PermanentPushFeature$onTrigger$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    PermanentPushFeature$onTrigger$1(PermanentPushFeature permanentPushFeature, int n8, Continuation continuation) {
        this.this$0 = permanentPushFeature;
        this.$source = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PermanentPushFeature permanentPushFeature = this.this$0;
        int n8 = this.$source;
        PermanentPushFeature$onTrigger$1 permanentPushFeature$onTrigger$1 = new PermanentPushFeature$onTrigger$1(permanentPushFeature, n8, continuation);
        permanentPushFeature$onTrigger$1.L$0 = object;
        return permanentPushFeature$onTrigger$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PermanentPushFeature$onTrigger$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PermanentPushFeature$onTrigger$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        int n8;
        Object object3;
        block8: {
            block7: {
                object3 = IntrinsicsKt.f();
                n8 = this.label;
                int n9 = 1;
                if (n8 != 0) {
                    if (n8 != n9) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block7;
                    }
                    finally {
                        break block8;
                    }
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.this$0;
                n8 = this.$source;
                try {
                    object2 = Result.Companion;
                    this.label = n9;
                    object = PermanentPushFeature.g((PermanentPushFeature)object, n8, this);
                    if (object != object3) break block7;
                    return object3;
                }
                catch (Throwable throwable2) {}
            }
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object3 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object3 = this.this$0;
        n8 = this.$source;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        a$a a$a = a.a;
        object2 = PermanentPushFeature.f((PermanentPushFeature)object3);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("\u3010\u5e38\u9a7b\u63a8\u9001\u3011\u5904\u7406\u89e6\u53d1\u5f02\u5e38\uff0c\u89e6\u53d1\u6e90\uff1a");
        ((StringBuilder)object3).append(n8);
        String string2 = "\uff0c\u5f02\u5e38\uff1a";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(object);
        String string3 = ((StringBuilder)object3).toString();
        int n10 = 4;
        a$a.l(a$a, (String)object2, string3, false, n10, null);
        return Unit.a;
    }
}

