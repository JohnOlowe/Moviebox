package com.transsion.mpush.core.renderer;

import android.content.Context;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer", f = "AbsPermanentNotificationRenderer.kt", l = {226, 235}, m = "loadImages$suspendImpl")
/* compiled from: source */
final class AbsPermanentNotificationRenderer$loadImages$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsPermanentNotificationRenderer this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbsPermanentNotificationRenderer$loadImages$1(AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Continuation<? super AbsPermanentNotificationRenderer$loadImages$1> continuation) {
        super(continuation);
        this.this$0 = absPermanentNotificationRenderer;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbsPermanentNotificationRenderer.H(this.this$0, (Context) null, (List) null, this);
    }
}
