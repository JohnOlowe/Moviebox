/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.viewmodel;

import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1(SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation continuation) {
        this.this$0 = subtitleDownloadViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return SubtitleDownloadViewModel.f(this.this$0, null, null, null, this);
    }
}

