package com.transsion.web.api;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70140a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70141b;

    public /* synthetic */ d(WebJavascriptInterface webJavascriptInterface, String str) {
        this.f70140a = webJavascriptInterface;
        this.f70141b = str;
    }

    public final Object invoke(Object obj) {
        return WebJavascriptInterface.cancelCalendarRemind$lambda$12(this.f70140a, this.f70141b, (String) obj);
    }
}
