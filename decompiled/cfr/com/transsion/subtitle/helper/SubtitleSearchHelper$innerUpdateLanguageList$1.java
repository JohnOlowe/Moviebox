/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import com.transsion.subtitle.helper.SubtitleSearchHelper;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SubtitleSearchHelper$innerUpdateLanguageList$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubtitleSearchHelper this$0;

    SubtitleSearchHelper$innerUpdateLanguageList$1(SubtitleSearchHelper subtitleSearchHelper, Continuation continuation) {
        this.this$0 = subtitleSearchHelper;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return SubtitleSearchHelper.d(this.this$0, this);
    }
}

