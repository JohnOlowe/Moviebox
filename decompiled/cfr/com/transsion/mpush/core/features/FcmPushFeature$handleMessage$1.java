/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.FcmPushFeature;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class FcmPushFeature$handleMessage$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FcmPushFeature this$0;

    FcmPushFeature$handleMessage$1(FcmPushFeature fcmPushFeature, Continuation continuation) {
        this.this$0 = fcmPushFeature;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return FcmPushFeature.a(this.this$0, null, null, this);
    }
}

