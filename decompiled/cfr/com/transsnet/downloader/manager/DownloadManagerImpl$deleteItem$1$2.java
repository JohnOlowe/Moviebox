/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadManagerImpl$deleteItem$1$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    int label;

    DownloadManagerImpl$deleteItem$1$2(Function1 function1, Continuation continuation) {
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        object = new DownloadManagerImpl$deleteItem$1$2(function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$deleteItem$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$deleteItem$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = this.$callback;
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

