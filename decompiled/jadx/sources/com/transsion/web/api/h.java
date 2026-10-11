package com.transsion.web.api;

import android.content.Context;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WebJavascriptInterface f70149a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f70150b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ JSONObject f70151c;

    public /* synthetic */ h(WebJavascriptInterface webJavascriptInterface, Context context, JSONObject jSONObject) {
        this.f70149a = webJavascriptInterface;
        this.f70150b = context;
        this.f70151c = jSONObject;
    }

    public final void run() {
        WebJavascriptInterface.nativeLogin$lambda$6(this.f70149a, this.f70150b, this.f70151c);
    }
}
