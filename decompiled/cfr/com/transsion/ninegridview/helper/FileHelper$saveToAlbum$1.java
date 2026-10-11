/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import com.transsion.ninegridview.helper.FileHelper;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class FileHelper$saveToAlbum$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileHelper this$0;

    FileHelper$saveToAlbum$1(FileHelper fileHelper, Continuation continuation) {
        this.this$0 = fileHelper;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return FileHelper.c(this.this$0, null, null, null, null, false, this);
    }
}

