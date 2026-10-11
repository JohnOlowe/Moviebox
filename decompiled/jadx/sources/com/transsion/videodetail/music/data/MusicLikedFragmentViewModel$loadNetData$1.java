package com.transsion.videodetail.music.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.videodetail.music.data.MusicLikedFragmentViewModel", f = "MusicLikedFragmentViewModel.kt", l = {310, 320, 326, 329}, m = "loadNetData")
/* compiled from: source */
final class MusicLikedFragmentViewModel$loadNetData$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MusicLikedFragmentViewModel$loadNetData$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation<? super MusicLikedFragmentViewModel$loadNetData$1> continuation) {
        super(continuation);
        this.this$0 = musicLikedFragmentViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I(this);
    }
}
