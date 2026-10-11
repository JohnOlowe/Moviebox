/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

final class TWebViewAdCacheManager$getAdStatus$2$1$1$a
implements ValueCallback {
    final /* synthetic */ n a;

    TWebViewAdCacheManager$getAdStatus$2$1$1$a(n n8) {
        this.a = n8;
    }

    public final void a(String object) {
        Intrinsics.e(object);
        object = StringsKt.K0((String)object, "\"");
        Object object2 = "fail";
        boolean bl = Intrinsics.c(object2, object);
        if (bl) {
            object2 = TWebViewAdCacheManager.a();
            if (object2 != null) {
                ((WebView)object2).reload();
            }
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" reload \u53ef\u4ee5\u5148\u5173\u95ed\u9875\u9762\u51e0\u79d2\u540e\u6253\u5f00");
            object = ((StringBuilder)object2).toString();
        }
        if (bl = (object2 = this.a).isActive()) {
            object2 = this.a;
            object = Result.constructor-impl(object);
            object2.resumeWith(object);
        }
    }
}

