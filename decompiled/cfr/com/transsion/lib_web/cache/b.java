/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.content.Context;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.blankj.utilcode.util.o;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.google.gson.Gson;
import com.transsion.lib_web.cache.b$a;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import nh.m;

public final class b {
    public static final b a;

    static {
        b b9;
        a = b9 = new b();
    }

    private b() {
    }

    public static final /* synthetic */ void a(b b9, BridgeWebView bridgeWebView, String string2) {
        b9.f(bridgeWebView, string2);
    }

    /*
     * WARNING - void declaration
     */
    private final void c(BridgeWebView object) {
        void var6_9;
        WebSettings webSettings = ((WebView)object).getSettings();
        boolean bl = true;
        webSettings.setJavaScriptEnabled(bl);
        webSettings.setSupportZoom(bl);
        webSettings.setBuiltInZoomControls(false);
        m m8 = m.a;
        object = ((View)object).getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object, string2);
        boolean bl2 = m8.j((Context)object);
        if (bl2) {
            int n8 = -1;
        } else {
            boolean bl3 = bl;
        }
        webSettings.setCacheMode((int)var6_9);
        webSettings.setMixedContentMode(0);
        webSettings.setTextZoom(100);
        webSettings.setDatabaseEnabled(bl);
        webSettings.setLoadsImagesAutomatically(bl);
        webSettings.setSupportMultipleWindows(false);
        webSettings.setBlockNetworkImage(false);
        webSettings.setAllowFileAccess(bl);
        webSettings.setJavaScriptCanOpenWindowsAutomatically(bl);
        object = WebSettings.LayoutAlgorithm.SINGLE_COLUMN;
        webSettings.setLayoutAlgorithm((WebSettings.LayoutAlgorithm)((Object)object));
        webSettings.setLoadWithOverviewMode(false);
        webSettings.setUseWideViewPort(false);
        webSettings.setDomStorageEnabled(bl);
        webSettings.setNeedInitialFocus(bl);
        webSettings.setDefaultTextEncodingName("utf-8");
        webSettings.setDefaultFontSize(16);
        webSettings.setMinimumFontSize(12);
        webSettings.setGeolocationEnabled(bl);
    }

    private final void d(BridgeWebView bridgeWebView) {
        Object object = o.f();
        bridgeWebView.setGson((Gson)object);
        int n8 = 2;
        ((View)bridgeWebView).setLayerType(n8, null);
        ((View)bridgeWebView).setOverScrollMode(n8);
        object = new b$a(bridgeWebView);
        bridgeWebView.setWebViewClient((WebViewClient)object);
    }

    private final void f(BridgeWebView object, String string2) {
        boolean bl;
        int n8 = -1001;
        Object object2 = ((View)object).getTag(n8);
        boolean bl2 = object2 instanceof Boolean;
        if (bl2) {
            object2 = (Boolean)object2;
        } else {
            bl = false;
            object2 = null;
        }
        Boolean bl3 = Boolean.TRUE;
        bl = Intrinsics.c(bl3, object2);
        if (bl) {
            object2 = Boolean.FALSE;
            ((View)object).setTag(n8, object2);
            if (string2 == null) {
                string2 = "";
            }
            object = "finish";
            this.h(string2, (String)object);
        }
    }

    public final BridgeWebView b(Context context) {
        Intrinsics.h(context, "context");
        BridgeWebView bridgeWebView = new BridgeWebView(context);
        this.e(bridgeWebView);
        return bridgeWebView;
    }

    public final void e(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "webView");
        this.d(bridgeWebView);
        this.c(bridgeWebView);
    }

    public final void g(String string2) {
        Intrinsics.h(string2, "msg");
        gm.i i8 = gm.i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TWebViewProvider --> ");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        i8.c(string2);
    }

    public final void h(String string2, String string3) {
        CharSequence charSequence = "url";
        Intrinsics.h(string2, (String)charSequence);
        String string4 = "action";
        Intrinsics.h(string3, string4);
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put((String)charSequence, string2);
        linkedHashMap.put(string4, string3);
        i.a.z("preload", linkedHashMap, "web");
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("\u4e0a\u62a5 --> action = ");
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(" --> url = ");
        ((StringBuilder)charSequence).append(string2);
        string2 = ((StringBuilder)charSequence).toString();
        this.g(string2);
    }
}

