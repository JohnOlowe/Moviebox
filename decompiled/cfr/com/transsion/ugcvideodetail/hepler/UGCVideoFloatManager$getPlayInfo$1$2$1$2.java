/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import com.tn.lib.net.bean.BaseDto;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UGCVideoFloatManager$getPlayInfo$1$2$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ BaseDto $it;
    int label;

    UGCVideoFloatManager$getPlayInfo$1$2$1$2(Function1 function1, BaseDto baseDto, Continuation continuation) {
        this.$callback = function1;
        this.$it = baseDto;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        BaseDto baseDto = this.$it;
        object = new UGCVideoFloatManager$getPlayInfo$1$2$1$2(function1, baseDto, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoFloatManager$getPlayInfo$1$2$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoFloatManager$getPlayInfo$1$2$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$callback;
            Object object2 = this.$it.getData();
            object.invoke(object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

