/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class GetInStationSubtitleListTask$disposeResponse$2$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $resultCallback;
    int label;

    GetInStationSubtitleListTask$disposeResponse$2$2(Function1 function1, Continuation continuation) {
        this.$resultCallback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$resultCallback;
        object = new GetInStationSubtitleListTask$disposeResponse$2$2(function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GetInStationSubtitleListTask$disposeResponse$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GetInStationSubtitleListTask$disposeResponse$2$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = this.$resultCallback;
            if (object != null) {
                boolean bl2 = true;
                Boolean bl3 = Boxing.a(bl2);
                object.invoke(bl3);
                object = Unit.a;
            } else {
                object = null;
            }
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

