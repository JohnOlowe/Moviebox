/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.transsion.web.api.WebJavascriptInterface;
import kotlin.jvm.functions.Function0;

public final class c
implements Function0 {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(WebJavascriptInterface webJavascriptInterface, String string2) {
        this.a = webJavascriptInterface;
        this.b = string2;
    }

    public final Object invoke() {
        WebJavascriptInterface webJavascriptInterface = this.a;
        String string2 = this.b;
        return WebJavascriptInterface.m(webJavascriptInterface, string2);
    }
}

