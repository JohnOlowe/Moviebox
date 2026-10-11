/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.os.SystemClock;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.blankj.utilcode.util.o;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.hisavana.mediation.bridge.MediationJsBridge;
import com.transsion.ad.web.AdWebFragment$a;
import com.transsion.ad.web.AdWebFragment$b;
import com.transsion.ad.web.a;
import com.transsion.ad.web.d;
import com.transsion.ad.web.e;
import com.transsion.lib_web.BaseLibWebFragment;
import gm.f;
import hj.b;
import hj.i;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class AdWebFragment
extends BaseLibWebFragment {
    private d r;
    private boolean s;
    private MediationJsBridge t;
    private e u;
    private final Lazy v;

    public AdWebFragment() {
        Object object = new a();
        this.v = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ b a1() {
        return AdWebFragment.b1();
    }

    private static final b b1() {
        b b9 = new b("ad_web_page", false, 2, null);
        return b9;
    }

    private final void c1(String object) {
        object = this.getLogViewConfig();
        boolean bl = this.j0().isLoadSuccess();
        ((b)object).k(bl);
        object = this.getLogViewConfig().g();
        String string2 = String.valueOf(this.j0().getLoad_time());
        object.put("load_time", string2);
        object = this.getLogViewConfig().g();
        string2 = String.valueOf(this.j0().getError_code());
        object.put("error_code", string2);
        object = this.getLogViewConfig().g();
        string2 = this.j0().getError_msg();
        object.put("error_msg", string2);
    }

    public void K0(WebView webView, String string2) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(string2, "url");
        super.K0(webView, string2);
        this.c1(string2);
    }

    public void L0(WebView webView, String string2, Bitmap bitmap2) {
        Intrinsics.h(webView, "view");
        String string3 = "url";
        Intrinsics.h(string2, string3);
        super.L0(webView, string2, bitmap2);
        this.getLogViewConfig().g().put(string3, string2);
        this.s = false;
    }

    public void M0(WebView webView, int n8, String string2, String string3) {
        super.M0(webView, n8, string2, string3);
        this.s = true;
    }

    public void N0(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceError, "error");
        super.N0(webView, webResourceRequest, webResourceError);
        this.s = true;
    }

    public void d0(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "bridgeWebView");
        Object object = new MediationJsBridge(bridgeWebView);
        this.t = object;
        bridgeWebView.addJavascriptInterface(object, "HisavanaAdJsBridge");
        Object object2 = this.o0();
        this.u = object = new e((BridgeWebView)object2);
        object2 = this.r;
        ((e)object).b((d)object2);
        bridgeWebView.addJavascriptInterface(object, "MBAdJsBridge");
    }

    public final void d1() {
        e e9 = this.u;
        if (e9 != null) {
            e9.b(null);
        }
    }

    public final b getLogViewConfig() {
        return (b)this.v.getValue();
    }

    public List i0() {
        AdWebFragment$a adWebFragment$a;
        Object object = this.t;
        if (object == null || (object = CollectionsKt.e(adWebFragment$a = new AdWebFragment$a((MediationJsBridge)object))) == null) {
            object = CollectionsKt.l();
        }
        return object;
    }

    public void onAttach(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super.onAttach((Context)object);
        boolean bl = object instanceof d;
        object = bl ? (d)object : null;
        this.r = object;
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = this.getLogViewConfig();
        boolean bl = ((b)object).i();
        if (!bl && (bl = this.s)) {
            object = this.o0();
            ((WebView)object).reload();
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getLogViewConfig().g();
        String string2 = this.n0();
        object.put("original_url", string2);
        object = new AdWebFragment$b();
        this.W0((f)object);
    }

    public void onDestroy() {
        this.d1();
        super.onDestroy();
    }

    public void onDetach() {
        super.onDetach();
        this.r = null;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isHidden();
        if (!bl) {
            Object object = this.getLogViewConfig().g();
            Object object2 = this.m0();
            if (object2 != null) {
                boolean bl2 = ((com.transsion.lib_web.zip.loader.d)object2).b();
                object2 = bl2;
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            object2 = String.valueOf(object2);
            object.put("is_from_cache", object2);
            object = this.getLogViewConfig().g();
            object2 = o.j(this.j0().getDom_performance());
            String string2 = "dom";
            object.put(string2, object2);
            object = i.a;
            object2 = this.getLogViewConfig();
            ((i)object).B((b)object2);
        }
    }

    public void onResume() {
        super.onResume();
        b b9 = this.getLogViewConfig();
        long l8 = SystemClock.elapsedRealtime();
        b9.o(l8);
    }
}

