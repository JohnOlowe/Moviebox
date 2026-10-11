package com.transsion.web.api;

/* compiled from: source */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70163a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70164b;

    public /* synthetic */ n(WebJavascriptInterface webJavascriptInterface, String str) {
        this.f70163a = webJavascriptInterface;
        this.f70164b = str;
    }

    public final void run() {
        WebJavascriptInterface.submitFromWeb$lambda$0(this.f70163a, this.f70164b);
    }
}
