/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.helper;

import com.transsion.subtitle.helper.SubtitleSearchHelper;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SubtitleSearchHelper$initLocalLanguage$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubtitleSearchHelper this$0;

    SubtitleSearchHelper$initLocalLanguage$1(SubtitleSearchHelper subtitleSearchHelper, Continuation continuation) {
        this.this$0 = subtitleSearchHelper;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return SubtitleSearchHelper.c(this.this$0, this);
    }
}

