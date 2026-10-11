package com.transsion.lib_web.cache;

import android.webkit.ValueCallback;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.n0;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
final class TWebViewAdCacheManager$getAdStatus$2$1$1 implements Runnable {
    final /* synthetic */ n0 $$this$withTimeoutOrNull;
    final /* synthetic */ n $continuation;

    /* compiled from: source */
    static final class a implements ValueCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f55097a;

        a(n nVar) {
            this.f55097a = nVar;
        }

        /* renamed from: a */
        public final void onReceiveValue(String str) {
            Intrinsics.e(str);
            String K0 = StringsKt.K0(str, "\"");
            if (Intrinsics.c("fail", K0)) {
                BridgeWebView a11 = TWebViewAdCacheManager.f55095c;
                if (a11 != null) {
                    a11.reload();
                }
                K0 = K0 + " reload 可以先关闭页面几秒后打开";
            }
            if (this.f55097a.isActive()) {
                this.f55097a.resumeWith(Result.m1constructorimpl(K0));
            }
        }
    }

    TWebViewAdCacheManager$getAdStatus$2$1$1(n0 n0Var, n nVar) {
        this.$$this$withTimeoutOrNull = n0Var;
        this.$continuation = nVar;
    }

    public final void run() {
        BridgeWebView a11 = TWebViewAdCacheManager.f55095c;
        if (a11 != null) {
            a11.evaluateJavascript("window.getAdStatus()", new a(this.$continuation));
            return;
        }
        n nVar = this.$continuation;
        if (nVar.isActive()) {
            nVar.resumeWith(Result.m1constructorimpl("webview null"));
        }
    }
}
