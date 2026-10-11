/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.LocalPushFeature;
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

final class LocalPushFeature$onTrigger$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LocalPushFeature this$0;

    LocalPushFeature$onTrigger$1(LocalPushFeature localPushFeature, int n8, Continuation continuation) {
        this.this$0 = localPushFeature;
        this.$source = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalPushFeature localPushFeature = this.this$0;
        int n8 = this.$source;
        LocalPushFeature$onTrigger$1 localPushFeature$onTrigger$1 = new LocalPushFeature$onTrigger$1(localPushFeature, n8, continuation);
        localPushFeature$onTrigger$1.L$0 = object;
        return localPushFeature$onTrigger$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalPushFeature$onTrigger$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalPushFeature$onTrigger$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        Object object3;
        block8: {
            block7: {
                object3 = IntrinsicsKt.f();
                int n8 = this.label;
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
                    object = LocalPushFeature.c((LocalPushFeature)object, n8, this);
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
        int n10 = this.$source;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        a$a a$a = a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u5904\u7406\u89e6\u53d1\u5f02\u5e38\uff0c\u89e6\u53d1\u6e90\uff1a");
        charSequence.append(n10);
        object3 = "\uff0c\u5f02\u5e38\uff1a";
        charSequence.append((String)object3);
        charSequence.append(object);
        object2 = charSequence.toString();
        int n11 = 4;
        charSequence = "M_PUSH_SDK";
        a$a.l(a$a, (String)charSequence, (String)object2, false, n11, null);
        return Unit.a;
    }
}

