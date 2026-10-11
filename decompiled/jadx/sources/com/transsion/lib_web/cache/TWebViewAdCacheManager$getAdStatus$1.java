package com.transsion.lib_web.cache;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.lib_web.cache.TWebViewAdCacheManager", f = "TWebViewAdCacheManager.kt", l = {235}, m = "getAdStatus")
/* compiled from: source */
final class TWebViewAdCacheManager$getAdStatus$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TWebViewAdCacheManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TWebViewAdCacheManager$getAdStatus$1(TWebViewAdCacheManager tWebViewAdCacheManager, Continuation<? super TWebViewAdCacheManager$getAdStatus$1> continuation) {
        super(continuation);
        this.this$0 = tWebViewAdCacheManager;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(this);
    }
}
