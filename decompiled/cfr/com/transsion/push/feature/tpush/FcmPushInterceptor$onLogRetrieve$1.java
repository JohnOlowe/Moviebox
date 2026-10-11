/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.tpush;

import com.transsion.upload.log.UploadLoggerManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FcmPushInterceptor$onLogRetrieve$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $shouldRetrieve;
    int label;

    FcmPushInterceptor$onLogRetrieve$1(boolean bl, Continuation continuation) {
        this.$shouldRetrieve = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$shouldRetrieve;
        object = new FcmPushInterceptor$onLogRetrieve$1(bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FcmPushInterceptor$onLogRetrieve$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FcmPushInterceptor$onLogRetrieve$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            boolean bl = this.$shouldRetrieve;
            if (bl) {
                object = UploadLoggerManager.a;
                n8 = 1;
                UploadLoggerManager.l((UploadLoggerManager)object, null, n8, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

