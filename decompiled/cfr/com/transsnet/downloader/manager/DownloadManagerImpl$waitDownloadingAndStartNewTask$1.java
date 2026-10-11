/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadManagerImpl$waitDownloadingAndStartNewTask$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    DownloadManagerImpl$waitDownloadingAndStartNewTask$1(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Continuation continuation) {
        this.this$0 = downloadManagerImpl;
        this.$downloadInfo = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadManagerImpl downloadManagerImpl = this.this$0;
        DownloadBean downloadBean = this.$downloadInfo;
        object = new DownloadManagerImpl$waitDownloadingAndStartNewTask$1(downloadManagerImpl, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadManagerImpl$waitDownloadingAndStartNewTask$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadManagerImpl$waitDownloadingAndStartNewTask$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            DownloadBean downloadBean = this.$downloadInfo;
            DownloadManagerImpl.h0((DownloadManagerImpl)object, downloadBean);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

