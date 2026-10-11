/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import android.content.Context;
import com.transsion.web.api.WebJavascriptInterface;
import org.json.JSONObject;

public final class h
implements Runnable {
    public final /* synthetic */ WebJavascriptInterface a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ JSONObject c;

    public /* synthetic */ h(WebJavascriptInterface webJavascriptInterface, Context context, JSONObject jSONObject) {
        this.a = webJavascriptInterface;
        this.b = context;
        this.c = jSONObject;
    }

    public final void run() {
        WebJavascriptInterface webJavascriptInterface = this.a;
        Context context = this.b;
        JSONObject jSONObject = this.c;
        WebJavascriptInterface.d(webJavascriptInterface, context, jSONObject);
    }
}

