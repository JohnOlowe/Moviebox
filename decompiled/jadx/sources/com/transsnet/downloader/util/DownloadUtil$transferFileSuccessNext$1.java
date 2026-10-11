package com.transsnet.downloader.util;

import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.downloader.util.DownloadUtil", f = "DownloadUtil.kt", l = {900}, m = "transferFileSuccessNext")
/* compiled from: source */
final class DownloadUtil$transferFileSuccessNext$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadUtil this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadUtil$transferFileSuccessNext$1(DownloadUtil downloadUtil, Continuation<? super DownloadUtil$transferFileSuccessNext$1> continuation) {
        super(continuation);
        this.this$0 = downloadUtil;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Q((DownloadBean) null, (String) null, (String) null, 0, (String) null, 0, (String) null, false, this);
    }
}
