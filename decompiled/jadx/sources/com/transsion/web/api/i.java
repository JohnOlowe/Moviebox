package com.transsion.web.api;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70152a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70153b;

    public /* synthetic */ i(WebJavascriptInterface webJavascriptInterface, String str) {
        this.f70152a = webJavascriptInterface;
        this.f70153b = str;
    }

    public final void run() {
        WebJavascriptInterface.showDetectList$lambda$1(this.f70152a, this.f70153b);
    }
}
