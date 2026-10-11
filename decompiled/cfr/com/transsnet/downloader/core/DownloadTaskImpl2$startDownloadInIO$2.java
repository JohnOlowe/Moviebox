/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.thread.e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadTaskImpl2$startDownloadInIO$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ e $runnable;
    int label;

    DownloadTaskImpl2$startDownloadInIO$2(e e9, Continuation continuation) {
        this.$runnable = e9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        e e9 = this.$runnable;
        object = new DownloadTaskImpl2$startDownloadInIO$2(e9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl2$startDownloadInIO$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl2$startDownloadInIO$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            this.$runnable.startDownload();
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

