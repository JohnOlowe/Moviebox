package com.transsion.web.fragment;

import com.github.lzyzsd.jsbridge.BridgeWebView;

/* compiled from: source */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BridgeWebView f70198a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70199b;

    public /* synthetic */ p(BridgeWebView bridgeWebView, String str) {
        this.f70198a = bridgeWebView;
        this.f70199b = str;
    }

    public final void run() {
        WebFragmentV2$addJsInterface$2$1.E(this.f70198a, this.f70199b);
    }
}
