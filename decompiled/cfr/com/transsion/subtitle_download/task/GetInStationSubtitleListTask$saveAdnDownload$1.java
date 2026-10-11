/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.task.GetInStationSubtitleListTask;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class GetInStationSubtitleListTask$saveAdnDownload$1
extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetInStationSubtitleListTask this$0;

    GetInStationSubtitleListTask$saveAdnDownload$1(GetInStationSubtitleListTask getInStationSubtitleListTask, Continuation continuation) {
        this.this$0 = getInStationSubtitleListTask;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return GetInStationSubtitleListTask.e(this.this$0, null, null, null, 0, 0, 0, null, false, null, null, null, this);
    }
}

