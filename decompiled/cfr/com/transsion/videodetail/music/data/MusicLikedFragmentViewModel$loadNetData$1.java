/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class MusicLikedFragmentViewModel$loadNetData$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$loadNetData$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        this.this$0 = musicLikedFragmentViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return MusicLikedFragmentViewModel.o(this.this$0, this);
    }
}

