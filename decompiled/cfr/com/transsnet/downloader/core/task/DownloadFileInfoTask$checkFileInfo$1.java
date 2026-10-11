/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core.task;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.task.DownloadFileInfoTask;
import com.transsnet.downloader.core.task.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadFileInfoTask$checkFileInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    final /* synthetic */ a $callback;
    int label;
    final /* synthetic */ DownloadFileInfoTask this$0;

    DownloadFileInfoTask$checkFileInfo$1(DownloadFileInfoTask downloadFileInfoTask, DownloadBean downloadBean, a a9, Continuation continuation) {
        this.this$0 = downloadFileInfoTask;
        this.$bean = downloadBean;
        this.$callback = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadFileInfoTask downloadFileInfoTask = this.this$0;
        DownloadBean downloadBean = this.$bean;
        a a9 = this.$callback;
        object = new DownloadFileInfoTask$checkFileInfo$1(downloadFileInfoTask, downloadBean, a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadFileInfoTask$checkFileInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadFileInfoTask$checkFileInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            DownloadBean downloadBean = this.$bean;
            a a9 = this.$callback;
            this.label = n9;
            object = DownloadFileInfoTask.a((DownloadFileInfoTask)object, downloadBean, a9, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

