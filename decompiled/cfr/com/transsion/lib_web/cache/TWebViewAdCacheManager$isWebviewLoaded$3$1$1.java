/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.webkit.WebView;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$3$1$1$a;
import kotlin.Result;
import kotlinx.coroutines.n;
import kotlinx.coroutines.n0;

final class TWebViewAdCacheManager$isWebviewLoaded$3$1$1
implements Runnable {
    final /* synthetic */ n0 $$this$withTimeoutOrNull;
    final /* synthetic */ n $continuation;

    TWebViewAdCacheManager$isWebviewLoaded$3$1$1(n0 n02, n n8) {
        this.$$this$withTimeoutOrNull = n02;
        this.$continuation = n8;
    }

    public final void run() {
        Object object = TWebViewAdCacheManager.a();
        if (object != null) {
            Object object2 = this.$continuation;
            TWebViewAdCacheManager$isWebviewLoaded$3$1$1$a tWebViewAdCacheManager$isWebviewLoaded$3$1$1$a = new TWebViewAdCacheManager$isWebviewLoaded$3$1$1$a((n)object2);
            object2 = "window.getAdStatus()";
            ((WebView)object).evaluateJavascript((String)object2, tWebViewAdCacheManager$isWebviewLoaded$3$1$1$a);
        } else {
            object = this.$continuation;
            boolean bl = object.isActive();
            if (bl) {
                Object object3 = Result.Companion;
                object3 = Result.constructor-impl(Boolean.FALSE);
                object.resumeWith(object3);
            }
        }
    }
}

