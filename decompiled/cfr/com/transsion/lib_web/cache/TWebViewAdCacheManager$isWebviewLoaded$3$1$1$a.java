/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import com.transsion.lib_web.cache.b;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

final class TWebViewAdCacheManager$isWebviewLoaded$3$1$1$a
implements ValueCallback {
    final /* synthetic */ n a;

    TWebViewAdCacheManager$isWebviewLoaded$3$1$1$a(n n8) {
        this.a = n8;
    }

    public final void a(String object) {
        Intrinsics.e(object);
        object = StringsKt.K0((String)object, "\"");
        Object object2 = b.a;
        Object object3 = new StringBuilder();
        String string2 = "isWebviewLoaded adStatus = ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object);
        object3 = ((StringBuilder)object3).toString();
        ((b)object2).g((String)object3);
        object2 = "fail";
        boolean bl = Intrinsics.c(object2, object);
        if (bl && (object2 = TWebViewAdCacheManager.a()) != null) {
            ((WebView)object2).reload();
        }
        if (bl = (object2 = this.a).isActive()) {
            object2 = this.a;
            object3 = Result.Companion;
            object3 = "success";
            boolean bl2 = Intrinsics.c(object3, object);
            object = Result.constructor-impl(bl2);
            object2.resumeWith(object);
        }
    }
}

