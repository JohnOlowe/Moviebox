package com.transsion.subtitle_download.task;

import com.tn.lib.net.bean.BaseDto;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.subtitle_download.task.GetInStationSubtitleListTask", f = "GetInStationSubtitleListTask.kt", l = {220, 226, 232, 254, 310, 333}, m = "disposeResponse")
/* compiled from: source */
final class GetInStationSubtitleListTask$disposeResponse$1 extends ContinuationImpl {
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

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GetInStationSubtitleListTask$disposeResponse$1(GetInStationSubtitleListTask getInStationSubtitleListTask, Continuation<? super GetInStationSubtitleListTask$disposeResponse$1> continuation) {
        super(continuation);
        this.this$0 = getInStationSubtitleListTask;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g((BaseDto) null, (Function1) null, (String) null, (String) null, (String) null, 0, 0, 0, (String) null, (String) null, (String) null, this);
    }
}
