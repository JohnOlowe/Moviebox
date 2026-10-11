/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.transsion.web.api.WebJavascriptInterface;

public final class n
implements Runnable {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ String b;

    public /* synthetic */ n(WebJavascriptInterface webJavascriptInterface, String string2) {
        this.a = webJavascriptInterface;
        this.b = string2;
    }

    public final void run() {
        WebJavascriptInterface webJavascriptInterface = this.a;
        String string2 = this.b;
        WebJavascriptInterface.j(webJavascriptInterface, string2);
    }
}

