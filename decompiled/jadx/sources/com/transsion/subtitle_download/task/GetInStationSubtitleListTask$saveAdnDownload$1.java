package com.transsion.subtitle_download.task;

import com.transsion.subtitle_download.bean.SubtitleItem;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.subtitle_download.task.GetInStationSubtitleListTask", f = "GetInStationSubtitleListTask.kt", l = {394}, m = "saveAdnDownload")
/* compiled from: source */
final class GetInStationSubtitleListTask$saveAdnDownload$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetInStationSubtitleListTask this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GetInStationSubtitleListTask$saveAdnDownload$1(GetInStationSubtitleListTask getInStationSubtitleListTask, Continuation<? super GetInStationSubtitleListTask$saveAdnDownload$1> continuation) {
        super(continuation);
        this.this$0 = getInStationSubtitleListTask;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o((String) null, (String) null, (String) null, 0, 0, 0, (SubtitleItem) null, false, (String) null, (String) null, (String) null, this);
    }
}
