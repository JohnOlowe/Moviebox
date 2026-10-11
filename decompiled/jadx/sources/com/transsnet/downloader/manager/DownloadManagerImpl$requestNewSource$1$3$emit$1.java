package com.transsnet.downloader.manager;

import com.transsnet.downloader.bean.DownloadListBean;
import com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.downloader.manager.DownloadManagerImpl$requestNewSource$1$3", f = "DownloadManagerImpl.kt", l = {1539, 1540}, m = "emit")
/* compiled from: source */
final class DownloadManagerImpl$requestNewSource$1$3$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadManagerImpl$requestNewSource$1.AnonymousClass3 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$requestNewSource$1$3$emit$1(DownloadManagerImpl$requestNewSource$1.AnonymousClass3 r12, Continuation<? super DownloadManagerImpl$requestNewSource$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = r12;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((DownloadListBean) null, this);
    }
}
