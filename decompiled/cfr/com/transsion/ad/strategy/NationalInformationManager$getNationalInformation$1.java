/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.transsion.ad.strategy.NationalInformationManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class NationalInformationManager$getNationalInformation$1
extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ NationalInformationManager this$0;

    NationalInformationManager$getNationalInformation$1(NationalInformationManager nationalInformationManager, Continuation continuation) {
        this.this$0 = nationalInformationManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.g(null, this);
    }
}

