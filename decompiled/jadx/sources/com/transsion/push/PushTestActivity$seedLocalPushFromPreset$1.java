package com.transsion.push;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.push.PushTestActivity", f = "PushTestActivity.kt", l = {319}, m = "seedLocalPushFromPreset")
/* compiled from: source */
final class PushTestActivity$seedLocalPushFromPreset$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PushTestActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PushTestActivity$seedLocalPushFromPreset$1(PushTestActivity pushTestActivity, Continuation<? super PushTestActivity$seedLocalPushFromPreset$1> continuation) {
        super(continuation);
        this.this$0 = pushTestActivity;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.s0(this);
    }
}
