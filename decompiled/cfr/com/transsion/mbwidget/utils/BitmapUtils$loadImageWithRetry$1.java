/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.utils;

import com.transsion.mbwidget.utils.BitmapUtils;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class BitmapUtils$loadImageWithRetry$1
extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BitmapUtils this$0;

    BitmapUtils$loadImageWithRetry$1(BitmapUtils bitmapUtils, Continuation continuation) {
        this.this$0 = bitmapUtils;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return BitmapUtils.a(this.this$0, null, null, 0, this);
    }
}

