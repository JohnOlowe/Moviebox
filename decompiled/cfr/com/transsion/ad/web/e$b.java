/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.ad.web.b;
import com.transsion.ad.web.e;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class e$b
implements b {
    final /* synthetic */ e a;
    final /* synthetic */ String b;

    e$b(e e9, String string2) {
        this.a = e9;
        this.b = string2;
    }

    public void onAdStateCallback(String object, String string2) {
        Intrinsics.h(object, "stateEnum");
        Object object2 = new JSONObject();
        ((JSONObject)object2).put("state", object);
        ((JSONObject)object2).put("msg", string2);
        object = e.a(this.a);
        string2 = ((JSONObject)object2).toString();
        object2 = this.b;
        ((BridgeWebView)object).sendResponse(string2, (String)object2);
    }
}

