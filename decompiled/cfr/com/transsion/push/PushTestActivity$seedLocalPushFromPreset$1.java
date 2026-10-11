/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.push.PushTestActivity;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PushTestActivity$seedLocalPushFromPreset$1
extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PushTestActivity this$0;

    PushTestActivity$seedLocalPushFromPreset$1(PushTestActivity pushTestActivity, Continuation continuation) {
        this.this$0 = pushTestActivity;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PushTestActivity.b0(this.this$0, this);
    }
}

