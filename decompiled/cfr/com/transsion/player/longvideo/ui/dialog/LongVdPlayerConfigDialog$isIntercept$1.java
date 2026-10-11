/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui.dialog;

import com.transsion.player.longvideo.ui.dialog.LongVdPlayerConfigDialog;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class LongVdPlayerConfigDialog$isIntercept$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LongVdPlayerConfigDialog this$0;

    LongVdPlayerConfigDialog$isIntercept$1(LongVdPlayerConfigDialog longVdPlayerConfigDialog, Continuation continuation) {
        this.this$0 = longVdPlayerConfigDialog;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return LongVdPlayerConfigDialog.v0(this.this$0, null, null, this);
    }
}

