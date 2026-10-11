/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.PermanentPushFeature;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PermanentPushFeature$fetchPushData$1
extends ContinuationImpl {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PermanentPushFeature this$0;

    PermanentPushFeature$fetchPushData$1(PermanentPushFeature permanentPushFeature, Continuation continuation) {
        this.this$0 = permanentPushFeature;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PermanentPushFeature.b(this.this$0, this);
    }
}

