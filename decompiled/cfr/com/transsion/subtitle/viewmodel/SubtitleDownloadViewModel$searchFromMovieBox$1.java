/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SubtitleDownloadViewModel$searchFromMovieBox$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$searchFromMovieBox$1(SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation continuation) {
        this.this$0 = subtitleDownloadViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return SubtitleDownloadViewModel.e(this.this$0, null, null, null, null, 0, this);
    }
}

