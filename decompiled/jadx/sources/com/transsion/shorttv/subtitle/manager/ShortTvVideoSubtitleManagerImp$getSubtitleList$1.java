package com.transsion.shorttv.subtitle.manager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp", f = "ShortTvVideoSubtitleManagerImp.kt", l = {212}, m = "getSubtitleList")
/* compiled from: source */
final class ShortTvVideoSubtitleManagerImp$getSubtitleList$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvVideoSubtitleManagerImp$getSubtitleList$1(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Continuation<? super ShortTvVideoSubtitleManagerImp$getSubtitleList$1> continuation) {
        super(continuation);
        this.this$0 = shortTvVideoSubtitleManagerImp;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a((String) null, this);
    }
}
