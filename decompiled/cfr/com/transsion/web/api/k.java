/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.transsion.web.api.WebJavascriptInterface;

public final class k
implements Runnable {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ k(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        this.a = webJavascriptInterface;
        this.b = string2;
        this.c = string3;
    }

    public final void run() {
        WebJavascriptInterface webJavascriptInterface = this.a;
        String string2 = this.b;
        String string3 = this.c;
        WebJavascriptInterface.h(webJavascriptInterface, string2, string3);
    }
}

