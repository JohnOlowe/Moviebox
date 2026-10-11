/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget;

import com.transsion.mbwidget.HotSubjectWidgetProvider$Companion;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HotSubjectWidgetProvider$Companion$bindList$1
extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HotSubjectWidgetProvider$Companion this$0;

    HotSubjectWidgetProvider$Companion$bindList$1(HotSubjectWidgetProvider$Companion companion, Continuation continuation) {
        this.this$0 = companion;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return HotSubjectWidgetProvider$Companion.a(this.this$0, null, null, 0, null, this);
    }
}

