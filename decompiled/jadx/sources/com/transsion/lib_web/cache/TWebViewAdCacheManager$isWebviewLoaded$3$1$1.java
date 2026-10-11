package com.transsion.lib_web.cache;

import android.webkit.ValueCallback;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.n0;

@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
final class TWebViewAdCacheManager$isWebviewLoaded$3$1$1 implements Runnable {
    final /* synthetic */ n0 $$this$withTimeoutOrNull;
    final /* synthetic */ n $continuation;

    /* compiled from: source */
    static final class a implements ValueCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f55098a;

        a(n nVar) {
            this.f55098a = nVar;
        }

        /* renamed from: a */
        public final void onReceiveValue(String str) {
            BridgeWebView a11;
            Intrinsics.e(str);
            String K0 = StringsKt.K0(str, "\"");
            b bVar = b.f55102a;
            bVar.g("isWebviewLoaded adStatus = " + K0);
            if (Intrinsics.c("fail", K0) && (a11 = TWebViewAdCacheManager.f55095c) != null) {
                a11.reload();
            }
            if (this.f55098a.isActive()) {
                n nVar = this.f55098a;
                Result.Companion companion = Result.Companion;
                nVar.resumeWith(Result.m1constructorimpl(Boolean.valueOf(Intrinsics.c(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, K0))));
            }
        }
    }

    TWebViewAdCacheManager$isWebviewLoaded$3$1$1(n0 n0Var, n nVar) {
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
            Result.Companion companion = Result.Companion;
            nVar.resumeWith(Result.m1constructorimpl(Boolean.FALSE));
        }
    }
}
