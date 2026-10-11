/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy.ui;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.TextView;
import com.transsion.payment.lib.strategy.ui.PayWebFragment;
import kotlin.jvm.internal.Intrinsics;
import rn.b;

public final class PayWebFragment$b
extends WebChromeClient {
    final /* synthetic */ PayWebFragment a;

    PayWebFragment$b(PayWebFragment payWebFragment) {
        this.a = payWebFragment;
    }

    public void onProgressChanged(WebView webView, int n8) {
        Intrinsics.h(webView, "view");
        super.onProgressChanged(webView, n8);
    }

    public void onReceivedTitle(WebView object, String object2) {
        Intrinsics.h(object, "view");
        String string2 = "title";
        Intrinsics.h(object2, string2);
        super.onReceivedTitle((WebView)object, (String)object2);
        PayWebFragment.o0(this.a, (String)object2);
        object = PayWebFragment.g0(this.a);
        if (object != null && (object2 = (b)this.a.getMViewBinding()) != null && (object2 = ((b)object2).i) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
    }
}

