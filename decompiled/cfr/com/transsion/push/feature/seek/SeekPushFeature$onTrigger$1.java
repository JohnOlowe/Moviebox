/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.seek;

import com.transsion.push.feature.seek.SeekPushFeature;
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

final class SeekPushFeature$onTrigger$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $source;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SeekPushFeature this$0;

    SeekPushFeature$onTrigger$1(SeekPushFeature seekPushFeature, int n8, Continuation continuation) {
        this.this$0 = seekPushFeature;
        this.$source = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SeekPushFeature seekPushFeature = this.this$0;
        int n8 = this.$source;
        SeekPushFeature$onTrigger$1 seekPushFeature$onTrigger$1 = new SeekPushFeature$onTrigger$1(seekPushFeature, n8, continuation);
        seekPushFeature$onTrigger$1.L$0 = object;
        return seekPushFeature$onTrigger$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SeekPushFeature$onTrigger$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SeekPushFeature$onTrigger$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.this$0;
            n8 = this.$source;
            Object object3 = Result.Companion;
            SeekPushFeature.a((SeekPushFeature)object, n8);
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            n8 = this.$source;
            object = Result.exceptionOrNull-impl(object);
            if (object != null) {
                object3 = a.a;
                CharSequence charSequence = new StringBuilder();
                charSequence.append("\u3010\u6c42\u7247\u63a8\u9001\u3011\u5904\u7406\u89e6\u53d1\u5f02\u5e38\uff0c\u89e6\u53d1\u6e90\uff1a");
                charSequence.append(n8);
                object2 = "\uff0c\u5f02\u5e38\uff1a";
                charSequence.append((String)object2);
                charSequence.append(object);
                String string2 = charSequence.toString();
                int n9 = 4;
                charSequence = "PushRegisterManager";
                a$a.l((a$a)object3, (String)charSequence, string2, false, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

