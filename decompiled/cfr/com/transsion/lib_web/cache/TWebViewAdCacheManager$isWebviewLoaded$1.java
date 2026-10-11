/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class TWebViewAdCacheManager$isWebviewLoaded$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TWebViewAdCacheManager this$0;

    TWebViewAdCacheManager$isWebviewLoaded$1(TWebViewAdCacheManager tWebViewAdCacheManager, Continuation continuation) {
        this.this$0 = tWebViewAdCacheManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.j(null, this);
    }
}

