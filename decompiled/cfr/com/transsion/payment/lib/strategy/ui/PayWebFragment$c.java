/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.ui.PayWebFragment;
import gm.j;
import gm.n;
import hj.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class PayWebFragment$c
extends WebViewClient {
    final /* synthetic */ PayWebFragment a;

    PayWebFragment$c(PayWebFragment payWebFragment) {
        this.a = payWebFragment;
    }

    public void onPageFinished(WebView object, String string2) {
        Intrinsics.h(object, "view");
        String string3 = "url";
        Intrinsics.h(string2, string3);
        super.onPageFinished((WebView)object, string2);
        object = this.a;
        boolean bl = PayWebFragment.j0((PayWebFragment)object);
        if (!bl) {
            object = this.a;
            PayWebFragment.k0((PayWebFragment)object, string2);
        }
    }

    public void onPageStarted(WebView object, String string2, Bitmap object2) {
        Intrinsics.h(object, "view");
        String string3 = "url";
        Intrinsics.h(string2, string3);
        super.onPageStarted((WebView)object, string2, (Bitmap)object2);
        object = this.a;
        object2 = "onPageStarted()";
        boolean bl = PayWebFragment.d0((PayWebFragment)object, string2, (String)object2);
        if (bl) {
            return;
        }
        object = PayWebFragment.i0(this.a);
        int n8 = 8;
        if (object != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (rn.b)this.a.getMViewBinding()) != null && (object = ((rn.b)object).f) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = PayWebFragment.h0(this.a).get(string2)) == null) {
            object = PayWebFragment.h0(this.a);
            long l8 = System.currentTimeMillis();
            object2 = l8;
            object.put(string2, object2);
        }
        if ((object = this.a.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            object.put(string3, string2);
        }
        PayWebFragment.l0(this.a, false);
    }

    public void onReceivedError(WebView object, WebResourceRequest object2, WebResourceError webResourceError) {
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "request");
        Intrinsics.h(webResourceError, "error");
        super.onReceivedError((WebView)object, (WebResourceRequest)object2, webResourceError);
        object = d.a;
        String string2 = PayWebFragment.e0(this.a);
        object2 = object2.getUrl();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mWebViewClient --> onReceivedError() --> url = ");
        stringBuilder.append(object2);
        stringBuilder.append(" --> error = ");
        stringBuilder.append(webResourceError);
        object2 = stringBuilder.toString();
        ((d)object).b((String)object2);
        PayWebFragment.l0(this.a, true);
    }

    public void onReceivedHttpError(WebView object, WebResourceRequest object2, WebResourceResponse webResourceResponse) {
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "request");
        Intrinsics.h(webResourceResponse, "errorResponse");
        super.onReceivedHttpError((WebView)object, (WebResourceRequest)object2, webResourceResponse);
        object = d.a;
        String string2 = PayWebFragment.e0(this.a);
        object2 = object2.getUrl();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> mWebViewClient --> onReceivedHttpError() --> url = ");
        stringBuilder.append(object2);
        stringBuilder.append(" --> errorResponse = ");
        stringBuilder.append(webResourceResponse);
        object2 = stringBuilder.toString();
        ((d)object).b((String)object2);
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail object) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(object, "detail");
        PayWebFragment.n0(this.a, true);
        Object object2 = PayWebFragment.f0(this.a);
        Object object3 = null;
        if (object2 == webView) {
            object2 = this.a;
            PayWebFragment.m0((PayWebFragment)object2, null);
        }
        object2 = d.a;
        String string2 = PayWebFragment.e0(this.a);
        boolean bl = j.a((RenderProcessGoneDetail)object);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> renderer gone, didCrash = ");
        stringBuilder.append(bl);
        stringBuilder.append(", close cashier");
        string2 = stringBuilder.toString();
        ((d)object2).b(string2);
        object2 = n.a;
        string2 = "payment";
        boolean bl2 = ((n)object2).c(webView, (RenderProcessGoneDetail)object, string2);
        object = this.a.getActivity();
        if (object != null) {
            boolean bl3 = ((Activity)object).isDestroyed();
            if (!bl3 && !(bl3 = ((Activity)object).isFinishing())) {
                object3 = object;
            }
            if (object3 != null) {
                ((Activity)object3).finish();
            }
        }
        return bl2;
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(webResourceRequest, "request");
        PayWebFragment payWebFragment = this.a;
        String string2 = webResourceRequest.getUrl().toString();
        Intrinsics.g(string2, "toString(...)");
        PayWebFragment.d0(payWebFragment, string2, "shouldInterceptRequest()");
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    public boolean shouldOverrideUrlLoading(WebView object, WebResourceRequest object2) {
        Object object3;
        if (object2 != null && (object3 = object2.getUrl()) != null && (object3 = ((Uri)object3).toString()) != null) {
            Object object4 = this.a;
            String string2 = "tel:";
            boolean bl = StringsKt.W((String)object3, string2, false, 2, null);
            boolean bl2 = true;
            if (bl) {
                object2 = d.a;
                object4 = PayWebFragment.e0((PayWebFragment)object4);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object4);
                stringBuilder.append(" --> mWebViewClient --> shouldOverrideUrlLoading() --> \u4f7f\u7528Intent\u6765\u5904\u7406\u62e8\u53f7\u8bf7\u6c42 --> url = ");
                stringBuilder.append((String)object3);
                object4 = stringBuilder.toString();
                ((d)object2).b((String)object4);
                object4 = "android.intent.action.DIAL";
                object2 = new Intent((String)object4);
                object3 = Uri.parse((String)object3);
                ((Intent)object2).setData((Uri)object3);
                if (object != null && (object = ((View)object).getContext()) != null) {
                    ((Context)object).startActivity((Intent)object2);
                }
                return bl2;
            }
            String string3 = "shouldOverrideUrlLoading()";
            boolean bl3 = PayWebFragment.d0((PayWebFragment)object4, (String)object3, string3);
            if (bl3) {
                return bl2;
            }
        }
        return super.shouldOverrideUrlLoading((WebView)object, (WebResourceRequest)object2);
    }
}

