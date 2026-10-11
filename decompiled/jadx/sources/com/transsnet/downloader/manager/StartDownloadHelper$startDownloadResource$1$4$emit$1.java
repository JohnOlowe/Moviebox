package com.transsnet.downloader.manager;

import com.transsnet.downloader.bean.StartResponseBean;
import com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.downloader.manager.StartDownloadHelper$startDownloadResource$1$4", f = "StartDownloadHelper.kt", l = {108}, m = "emit")
/* compiled from: source */
final class StartDownloadHelper$startDownloadResource$1$4$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StartDownloadHelper$startDownloadResource$1.AnonymousClass4 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    StartDownloadHelper$startDownloadResource$1$4$emit$1(StartDownloadHelper$startDownloadResource$1.AnonymousClass4 r12, Continuation<? super StartDownloadHelper$startDownloadResource$1$4$emit$1> continuation) {
        super(continuation);
        this.this$0 = r12;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((StartResponseBean) null, this);
    }
}
