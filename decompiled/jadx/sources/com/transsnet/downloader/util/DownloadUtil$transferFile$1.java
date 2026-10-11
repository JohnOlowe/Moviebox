package com.transsnet.downloader.util;

import android.content.Context;
import com.transsion.baselib.db.download.DownloadBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsnet.downloader.util.DownloadUtil", f = "DownloadUtil.kt", l = {785, 791, 822, 828}, m = "transferFile")
/* compiled from: source */
final class DownloadUtil$transferFile$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DownloadUtil this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadUtil$transferFile$1(DownloadUtil downloadUtil, Continuation<? super DownloadUtil$transferFile$1> continuation) {
        super(continuation);
        this.this$0 = downloadUtil;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.J((Context) null, false, (DownloadBean) null, (String) null, 0, (String) null, 0, (Function2) null, (Function1) null, false, this);
    }
}
