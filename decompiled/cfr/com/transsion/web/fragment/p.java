/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;

public final class p
implements Runnable {
    public final /* synthetic */ BridgeWebView a;
    public final /* synthetic */ String b;

    public /* synthetic */ p(BridgeWebView bridgeWebView, String string2) {
        this.a = bridgeWebView;
        this.b = string2;
    }

    public final void run() {
        BridgeWebView bridgeWebView = this.a;
        String string2 = this.b;
        WebFragmentV2$addJsInterface$2$1.v(bridgeWebView, string2);
    }
}

