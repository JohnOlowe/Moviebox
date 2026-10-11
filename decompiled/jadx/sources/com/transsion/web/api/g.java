package com.transsion.web.api;

import com.transsion.web.bean.JsCallbackData;

/* compiled from: source */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70146a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JsCallbackData f70147b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f70148c;

    public /* synthetic */ g(WebJavascriptInterface webJavascriptInterface, JsCallbackData jsCallbackData, String str) {
        this.f70146a = webJavascriptInterface;
        this.f70147b = jsCallbackData;
        this.f70148c = str;
    }

    public final void run() {
        WebJavascriptInterface.postCallback$lambda$13(this.f70146a, this.f70147b, this.f70148c);
    }
}
