/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import com.transsion.startup.StartupManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class StartupManager$startupNetworkProbe$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StartupManager this$0;

    StartupManager$startupNetworkProbe$1(StartupManager startupManager, Continuation continuation) {
        this.this$0 = startupManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return StartupManager.y(this.this$0, this);
    }
}

