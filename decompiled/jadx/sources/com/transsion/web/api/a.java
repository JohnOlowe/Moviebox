package com.transsion.web.api;

/* compiled from: source */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70133a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f70134b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f70135c;

    public /* synthetic */ a(WebJavascriptInterface webJavascriptInterface, float f11, String str) {
        this.f70133a = webJavascriptInterface;
        this.f70134b = f11;
        this.f70135c = str;
    }

    public final void run() {
        WebJavascriptInterface.getNativeStatusBarHeight$lambda$15$lambda$14(this.f70133a, this.f70134b, this.f70135c);
    }
}
