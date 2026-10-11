/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly;

import com.transsion.ad.monopoly.MonopolyAdManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class MonopolyAdManager$init$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MonopolyAdManager this$0;

    MonopolyAdManager$init$1(MonopolyAdManager monopolyAdManager, Continuation continuation) {
        this.this$0 = monopolyAdManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.b(null, null, this);
    }
}

