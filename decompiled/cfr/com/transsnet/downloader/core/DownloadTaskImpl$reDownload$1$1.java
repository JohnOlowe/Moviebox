/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.DownloadTaskImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadTaskImpl$reDownload$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadTaskImpl this$0;

    DownloadTaskImpl$reDownload$1$1(DownloadTaskImpl downloadTaskImpl, Continuation continuation) {
        this.this$0 = downloadTaskImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadTaskImpl downloadTaskImpl = this.this$0;
        object = new DownloadTaskImpl$reDownload$1$1(downloadTaskImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl$reDownload$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl$reDownload$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            DownloadTaskImpl.p(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

