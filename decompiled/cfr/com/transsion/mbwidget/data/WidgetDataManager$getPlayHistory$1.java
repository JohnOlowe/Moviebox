/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.WidgetDataManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class WidgetDataManager$getPlayHistory$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WidgetDataManager this$0;

    WidgetDataManager$getPlayHistory$1(WidgetDataManager widgetDataManager, Continuation continuation) {
        this.this$0 = widgetDataManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.p(this);
    }
}

