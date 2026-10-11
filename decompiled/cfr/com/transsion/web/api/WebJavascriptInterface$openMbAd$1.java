/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.web.api.WebJavascriptInterface;
import jy.a;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class WebJavascriptInterface$openMbAd$1
implements a {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ WebJavascriptInterface this$0;

    WebJavascriptInterface$openMbAd$1(WebJavascriptInterface webJavascriptInterface, String string2) {
        this.this$0 = webJavascriptInterface;
        this.$callbackId = string2;
    }

    public void onAdStateCallback(String object, String string2) {
        Intrinsics.h(object, "stateEnum");
        Object object2 = new JSONObject();
        ((JSONObject)object2).put("state", object);
        ((JSONObject)object2).put("msg", string2);
        object = WebJavascriptInterface.access$getCustomWebView$p(this.this$0);
        string2 = ((JSONObject)object2).toString();
        object2 = this.$callbackId;
        ((BridgeWebView)object).sendResponse(string2, (String)object2);
    }
}

