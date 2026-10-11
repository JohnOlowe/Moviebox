/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.TextView;
import com.transsion.usercenter.setting.WebViewActivity;
import fw.d1;
import kotlin.jvm.internal.Intrinsics;

public final class WebViewActivity$b
extends WebChromeClient {
    final /* synthetic */ WebViewActivity a;

    WebViewActivity$b(WebViewActivity webViewActivity) {
        this.a = webViewActivity;
    }

    public void onProgressChanged(WebView webView, int n8) {
        Intrinsics.h(webView, "view");
        super.onProgressChanged(webView, n8);
    }

    public void onReceivedTitle(WebView object, String string2) {
        Intrinsics.h(object, "view");
        String string3 = "title";
        Intrinsics.h(string2, string3);
        super.onReceivedTitle((WebView)object, string2);
        object = (d1)this.a.getMViewBinding();
        if (object != null && (object = ((d1)object).d) != null) {
            ((TextView)object).setText(string2);
        }
    }
}

