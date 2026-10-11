/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import ko.l0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalVideoNotExistUtil$delete$2$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resourceId;
    int label;

    LocalVideoNotExistUtil$delete$2$2(String string2, Continuation continuation) {
        this.$resourceId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        object = new LocalVideoNotExistUtil$delete$2$2(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoNotExistUtil$delete$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoNotExistUtil$delete$2$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = l0.a;
            String string2 = this.$resourceId;
            ((l0)object).y(string2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

