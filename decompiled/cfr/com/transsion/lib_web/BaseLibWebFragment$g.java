/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.lib_web.BaseLibWebFragment;
import com.transsion.lib_web.LoadUrlData;
import com.transsion.lib_web.domain.LoadStatus;
import com.transsion.lib_web.download_render.utils.a;
import com.transsion.lib_web.zip.loader.d;
import gm.h;
import gm.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class BaseLibWebFragment$g
extends WebViewClient {
    final /* synthetic */ BaseLibWebFragment a;
    final /* synthetic */ BridgeWebView b;

    BaseLibWebFragment$g(BaseLibWebFragment baseLibWebFragment, BridgeWebView bridgeWebView) {
        this.a = baseLibWebFragment;
        this.b = bridgeWebView;
    }

    public void onPageFinished(WebView webView, String string2) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(string2, "url");
        super.onPageFinished(webView, string2);
        a a9 = com.transsion.lib_web.download_render.utils.a.a;
        String string3 = this.a.k0().getOriginUrl();
        String string4 = webView.getOriginalUrl();
        if (string4 == null) {
            string4 = "";
        }
        int n8 = this.b.getProgress();
        a9.k(string3, string4, n8);
        this.a.K0(webView, string2);
    }

    public void onPageStarted(WebView webView, String string2, Bitmap bitmap2) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(string2, "url");
        super.onPageStarted(webView, string2, bitmap2);
        this.a.L0(webView, string2, bitmap2);
    }

    public void onReceivedError(WebView webView, int n8, String string2, String string3) {
        super.onReceivedError(webView, n8, string2, string3);
        this.a.M0(webView, n8, string2, string3);
    }

    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceError, "error");
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        this.a.N0(webView, webResourceRequest, webResourceError);
    }

    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceResponse, "errorResponse");
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        this.a.O0(webView, webResourceRequest, webResourceResponse);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Object object = this.a;
        boolean bl = true;
        BaseLibWebFragment.a0((BaseLibWebFragment)object, bl);
        object = this.a;
        Object object2 = LoadStatus.FAILED;
        ((BaseLibWebFragment)object).S0((LoadStatus)((Object)object2));
        object = this.a.l0();
        if (object == webView) {
            object = this.a;
            bl = false;
            object2 = null;
            ((BaseLibWebFragment)object).V0(null);
        }
        object = n.a;
        object2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append("_visible");
        object2 = stringBuilder.toString();
        boolean bl2 = ((n)object).c(webView, renderProcessGoneDetail, (String)object2);
        this.a.P0(renderProcessGoneDetail);
        return bl2;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(webResourceRequest, "request");
        Object object = this.a.m0();
        if (object == null || (object = ((d)object).a(webResourceRequest)) == null) {
            object = super.shouldInterceptRequest(webView, webResourceRequest);
        }
        return object;
    }

    public boolean shouldOverrideUrlLoading(WebView object, WebResourceRequest webResourceRequest) {
        Object object2;
        boolean bl;
        Object object3;
        if (webResourceRequest == null || (object3 = webResourceRequest.getUrl()) == null || (object3 = ((Uri)object3).toString()) == null) {
            object3 = "";
        }
        if (!(bl = Intrinsics.c(object3, object2 = "yy://__QUEUE_MESSAGE__"))) {
            object2 = this.a.k0();
            ((LoadUrlData)object2).setOriginUrl((String)object3);
        }
        object2 = h.a;
        Context context = this.a.getContext();
        bl = ((h)object2).a((String)object3, context);
        boolean bl2 = true;
        if (!bl) {
            String string2 = "http";
            bl = StringsKt.W((String)object3, string2, false, 2, null);
            if (bl && (object2 = BaseLibWebFragment.Z(this.a)) != null) {
                object = BaseLibWebFragment.Z(this.a);
                if (object != null) {
                    object.a((String)object3);
                }
            } else {
                bl2 = super.shouldOverrideUrlLoading((WebView)object, webResourceRequest);
            }
        }
        return bl2;
    }

    public boolean shouldOverrideUrlLoading(WebView object, String string2) {
        Intrinsics.h(object, "view");
        Intrinsics.h(string2, "url");
        Object object2 = "yy://__QUEUE_MESSAGE__";
        boolean bl = Intrinsics.c(string2, object2);
        if (!bl) {
            object2 = this.a.k0();
            ((LoadUrlData)object2).setOriginUrl(string2);
        }
        object2 = h.a;
        Context context = this.a.getContext();
        bl = ((h)object2).a(string2, context);
        boolean bl2 = true;
        if (!bl) {
            String string3 = "http";
            bl = StringsKt.W(string2, string3, false, 2, null);
            if (bl && (object2 = BaseLibWebFragment.Z(this.a)) != null) {
                object = BaseLibWebFragment.Z(this.a);
                if (object != null) {
                    object.a(string2);
                }
            } else {
                bl2 = super.shouldOverrideUrlLoading((WebView)object, string2);
            }
        }
        return bl2;
    }
}

