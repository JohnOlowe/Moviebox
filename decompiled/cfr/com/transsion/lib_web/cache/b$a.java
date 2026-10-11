/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.lib_web.cache.b;
import gm.i;
import gm.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class b$a
extends WebViewClient {
    final /* synthetic */ BridgeWebView a;

    b$a(BridgeWebView bridgeWebView) {
        this.a = bridgeWebView;
    }

    public void onPageFinished(WebView object, String string2) {
        super.onPageFinished((WebView)object, string2);
        object = b.a;
        BridgeWebView bridgeWebView = this.a;
        b.a((b)object, bridgeWebView, string2);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return n.a.c(webView, renderProcessGoneDetail, "preload");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest object) {
        Exception exception2;
        String string2;
        Object object2;
        block4: {
            String string3;
            block3: {
                if (object == null || (object = object.getUrl()) == null || (object = ((Uri)object).toString()) == null) {
                    object = "";
                }
                object2 = "http";
                boolean bl = false;
                string2 = null;
                int n8 = 2;
                string3 = null;
                boolean bl2 = StringsKt.W((String)object, (String)object2, false, n8, null);
                if (bl2) return bl;
                object2 = "https";
                bl2 = StringsKt.W((String)object, (String)object2, false, n8, null);
                if (bl2) return bl;
                object2 = "file";
                boolean bl3 = StringsKt.W((String)object, (String)object2, false, n8, null);
                if (bl3) return bl;
                try {
                    object = b.a;
                    object2 = this.a;
                    if (webView == null) break block3;
                    string3 = webView.getUrl();
                }
                catch (Exception exception2) {
                    break block4;
                }
            }
            b.a((b)object, (BridgeWebView)object2, string3);
            return true;
        }
        object = i.a;
        String string4 = exception2.getMessage();
        object2 = new StringBuilder();
        string2 = "TWebViewProvider --> loadFinish failed: ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(string4);
        string4 = ((StringBuilder)object2).toString();
        ((i)object).d(string4);
        return true;
    }

    public boolean shouldOverrideUrlLoading(WebView object, String object2) {
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "url");
        object = "http";
        boolean bl = false;
        Object object3 = null;
        int n8 = 2;
        boolean bl2 = StringsKt.W((String)object2, (String)object, false, n8, null);
        if (!(bl2 || (bl2 = StringsKt.W((String)object2, (String)(object = "https"), false, n8, null)) || (bl2 = StringsKt.W((String)object2, (String)(object = "file"), false, n8, null)))) {
            object = b.a;
            object3 = this.a;
            try {
                b.a((b)object, (BridgeWebView)object3, (String)object2);
            }
            catch (Exception exception) {
                object2 = i.a;
                String string2 = exception.getMessage();
                object3 = new StringBuilder();
                String string3 = "TWebViewProvider --> loadFinish failed: ";
                ((StringBuilder)object3).append(string3);
                ((StringBuilder)object3).append(string2);
                string2 = ((StringBuilder)object3).toString();
                ((i)object2).d(string2);
            }
            bl = true;
        }
        return bl;
    }
}

