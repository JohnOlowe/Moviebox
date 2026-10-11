/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.SportWidgetDataManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SportWidgetDataManager$requestMatch$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportWidgetDataManager this$0;

    SportWidgetDataManager$requestMatch$1(SportWidgetDataManager sportWidgetDataManager, Continuation continuation) {
        this.this$0 = sportWidgetDataManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return SportWidgetDataManager.c(this.this$0, this);
    }
}

