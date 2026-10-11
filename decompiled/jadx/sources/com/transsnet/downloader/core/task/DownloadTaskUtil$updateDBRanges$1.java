package com.transsnet.downloader.core.task;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.downloader.core.task.DownloadTaskUtil", f = "DownloadTaskUtil.kt", l = {160}, m = "updateDBRanges")
/* compiled from: source */
final class DownloadTaskUtil$updateDBRanges$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadTaskUtil this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTaskUtil$updateDBRanges$1(DownloadTaskUtil downloadTaskUtil, Continuation<? super DownloadTaskUtil$updateDBRanges$1> continuation) {
        super(continuation);
        this.this$0 = downloadTaskUtil;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n((List) null, this);
    }
}
