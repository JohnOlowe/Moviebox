/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.transsion.web.api.WebJavascriptInterface;

public final class a
implements Runnable {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ float b;
    public final /* synthetic */ String c;

    public /* synthetic */ a(WebJavascriptInterface webJavascriptInterface, float f9, String string2) {
        this.a = webJavascriptInterface;
        this.b = f9;
        this.c = string2;
    }

    public final void run() {
        WebJavascriptInterface webJavascriptInterface = this.a;
        float f9 = this.b;
        String string2 = this.c;
        WebJavascriptInterface.b(webJavascriptInterface, f9, string2);
    }
}

