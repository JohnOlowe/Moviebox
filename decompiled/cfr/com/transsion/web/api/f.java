/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.transsion.web.api.WebJavascriptInterface;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ String b;

    public /* synthetic */ f(WebJavascriptInterface webJavascriptInterface, String string2) {
        this.a = webJavascriptInterface;
        this.b = string2;
    }

    public final Object invoke(Object object) {
        WebJavascriptInterface webJavascriptInterface = this.a;
        String string2 = this.b;
        object = (String)object;
        return WebJavascriptInterface.f(webJavascriptInterface, string2, (String)object);
    }
}

