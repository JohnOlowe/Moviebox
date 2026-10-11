/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.SportWidgetPeriodicWorker;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class SportWidgetPeriodicWorker$doWork$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportWidgetPeriodicWorker this$0;

    SportWidgetPeriodicWorker$doWork$1(SportWidgetPeriodicWorker sportWidgetPeriodicWorker, Continuation continuation) {
        this.this$0 = sportWidgetPeriodicWorker;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.n(this);
    }
}

