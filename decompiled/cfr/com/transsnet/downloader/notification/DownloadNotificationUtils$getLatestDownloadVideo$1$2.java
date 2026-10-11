/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class DownloadNotificationUtils$getLatestDownloadVideo$1$2
extends SuspendLambda
implements Function3 {
    int label;

    DownloadNotificationUtils$getLatestDownloadVideo$1$2(Continuation continuation) {
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        object = new DownloadNotificationUtils$getLatestDownloadVideo$1$2(continuation);
        object2 = Unit.a;
        return ((DownloadNotificationUtils$getLatestDownloadVideo$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            a$a.f(a.a, "download_notify", "error in getLatestDownloadVideo", false, 4, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

