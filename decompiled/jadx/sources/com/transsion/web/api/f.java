package com.transsion.web.api;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class f implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70144a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70145b;

    public /* synthetic */ f(WebJavascriptInterface webJavascriptInterface, String str) {
        this.f70144a = webJavascriptInterface;
        this.f70145b = str;
    }

    public final Object invoke(Object obj) {
        return WebJavascriptInterface.enableCalendarRemind$lambda$10(this.f70144a, this.f70145b, (String) obj);
    }
}
