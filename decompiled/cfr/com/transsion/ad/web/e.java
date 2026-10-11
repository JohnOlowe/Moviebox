/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.github.lzyzsd.jsbridge.BridgeWebView$BaseJavascriptInterface;
import com.transsion.ad.web.c;
import com.transsion.ad.web.d;
import com.transsion.ad.web.e$a;
import com.transsion.ad.web.e$b;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public class e
extends BridgeWebView$BaseJavascriptInterface {
    public static final e$a c;
    private final BridgeWebView a;
    private d b;

    static {
        e$a e$a;
        c = e$a = new e$a(null);
    }

    public e(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "customWebView");
        Map map2 = bridgeWebView.getCallbacks();
        super(map2);
        this.a = bridgeWebView;
    }

    public static final /* synthetic */ BridgeWebView a(e e9) {
        return e9.a;
    }

    public final void b(d d9) {
        this.b = d9;
    }

    public void onAdClick() {
        d d9 = this.b;
        if (d9 != null) {
            d9.h();
        }
    }

    public void onAdError() {
        d d9 = this.b;
        if (d9 != null) {
            d9.n();
        }
    }

    public void onAdShown(String object) {
        String string2 = "data";
        Intrinsics.h(object, string2);
        object = this.b;
        if (object != null) {
            object.f();
        }
    }

    public void openMbAd(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
        c c9 = com.transsion.ad.web.c.a;
        e$b e$b = new e$b(this, string3);
        c9.a(string2, e$b);
    }

    public String send(String string2) {
        return "send";
    }
}

