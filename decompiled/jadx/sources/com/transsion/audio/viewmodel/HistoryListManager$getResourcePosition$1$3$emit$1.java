package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1;
import com.transsnet.downloader.bean.DownloadListBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.audio.viewmodel.HistoryListManager$getResourcePosition$1$3", f = "HistoryListManager.kt", l = {155, 164}, m = "emit")
/* compiled from: source */
final class HistoryListManager$getResourcePosition$1$3$emit$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryListManager$getResourcePosition$1.AnonymousClass3 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HistoryListManager$getResourcePosition$1$3$emit$1(HistoryListManager$getResourcePosition$1.AnonymousClass3 r12, Continuation<? super HistoryListManager$getResourcePosition$1$3$emit$1> continuation) {
        super(continuation);
        this.this$0 = r12;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((DownloadListBean) null, this);
    }
}
