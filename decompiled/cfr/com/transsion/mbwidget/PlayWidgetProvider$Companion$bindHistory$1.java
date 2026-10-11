/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import com.transsion.mbwidget.PlayWidgetProvider$Companion;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PlayWidgetProvider$Companion$bindHistory$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PlayWidgetProvider$Companion this$0;

    PlayWidgetProvider$Companion$bindHistory$1(PlayWidgetProvider$Companion companion, Continuation continuation) {
        this.this$0 = companion;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PlayWidgetProvider$Companion.a(this.this$0, null, null, 0, this);
    }
}

