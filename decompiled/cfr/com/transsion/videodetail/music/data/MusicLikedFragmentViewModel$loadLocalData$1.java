/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.data;

import com.transsion.videodetail.music.data.MusicLikedFragmentViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class MusicLikedFragmentViewModel$loadLocalData$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MusicLikedFragmentViewModel this$0;

    MusicLikedFragmentViewModel$loadLocalData$1(MusicLikedFragmentViewModel musicLikedFragmentViewModel, Continuation continuation) {
        this.this$0 = musicLikedFragmentViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return MusicLikedFragmentViewModel.n(this.this$0, this);
    }
}

