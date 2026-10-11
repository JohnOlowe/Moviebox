/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.transsion.lib_web.BaseLibWebFragment;
import kotlin.jvm.internal.Intrinsics;

public final class BaseLibWebFragment$e
extends WebChromeClient {
    final /* synthetic */ BaseLibWebFragment a;

    BaseLibWebFragment$e(BaseLibWebFragment baseLibWebFragment) {
        this.a = baseLibWebFragment;
    }

    public void onHideCustomView() {
        super.onHideCustomView();
        this.a.G0();
    }

    public void onProgressChanged(WebView webView, int n8) {
        Intrinsics.h(webView, "view");
        super.onProgressChanged(webView, n8);
        this.a.H0(webView, n8);
    }

    public void onReceivedTitle(WebView webView, String string2) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(string2, "title");
        super.onReceivedTitle(webView, string2);
        this.a.X0(string2);
        this.a.I0(webView, string2);
    }

    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
        this.a.J0(view, customViewCallback);
    }
}

