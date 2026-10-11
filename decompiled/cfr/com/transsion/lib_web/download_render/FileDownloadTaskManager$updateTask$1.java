/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render;

import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class FileDownloadTaskManager$updateTask$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FileDownloadTaskManager this$0;

    FileDownloadTaskManager$updateTask$1(FileDownloadTaskManager fileDownloadTaskManager, Continuation continuation) {
        this.this$0 = fileDownloadTaskManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return FileDownloadTaskManager.f(this.this$0, null, this);
    }
}

