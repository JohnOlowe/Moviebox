/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.task.GetInStationSubtitleListTask;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class GetInStationSubtitleListTask$disposeResponse$1
extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetInStationSubtitleListTask this$0;

    GetInStationSubtitleListTask$disposeResponse$1(GetInStationSubtitleListTask getInStationSubtitleListTask, Continuation continuation) {
        this.this$0 = getInStationSubtitleListTask;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return GetInStationSubtitleListTask.b(this.this$0, null, null, null, null, null, 0, 0, 0, null, null, null, this);
    }
}

