/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.LocalPushFeature;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class LocalPushFeature$pullFromNetwork$1
extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LocalPushFeature this$0;

    LocalPushFeature$pullFromNetwork$1(LocalPushFeature localPushFeature, Continuation continuation) {
        this.this$0 = localPushFeature;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return LocalPushFeature.d(this.this$0, 0, this);
    }
}

