package com.transsnet.downloader.core.task;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.downloader.core.task.DownloadFileInfoTask", f = "DownloadFileInfoTask.kt", l = {55, 55, 55}, m = "checkWithOkhttp")
/* compiled from: source */
final class DownloadFileInfoTask$checkWithOkhttp$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadFileInfoTask this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadFileInfoTask$checkWithOkhttp$1(DownloadFileInfoTask downloadFileInfoTask, Continuation<? super DownloadFileInfoTask$checkWithOkhttp$1> continuation) {
        super(continuation);
        this.this$0 = downloadFileInfoTask;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d((DownloadBean) null, (a) null, this);
    }
}
