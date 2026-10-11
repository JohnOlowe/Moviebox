/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.transsion.web.api.WebJavascriptInterface;
import com.transsion.web.bean.JsCallbackData;

public final class g
implements Runnable {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ JsCallbackData b;
    public final /* synthetic */ String c;

    public /* synthetic */ g(WebJavascriptInterface webJavascriptInterface, JsCallbackData jsCallbackData, String string2) {
        this.a = webJavascriptInterface;
        this.b = jsCallbackData;
        this.c = string2;
    }

    public final void run() {
        WebJavascriptInterface webJavascriptInterface = this.a;
        JsCallbackData jsCallbackData = this.b;
        String string2 = this.c;
        WebJavascriptInterface.i(webJavascriptInterface, jsCallbackData, string2);
    }
}

