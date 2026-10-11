package com.transsion.web.api;

import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70136a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f70137b;

    public /* synthetic */ b(WebJavascriptInterface webJavascriptInterface, String str) {
        this.f70136a = webJavascriptInterface;
        this.f70137b = str;
    }

    public final Object invoke(Object obj) {
        return WebJavascriptInterface.calendarRemind$lambda$8(this.f70136a, this.f70137b, (String) obj);
    }
}
