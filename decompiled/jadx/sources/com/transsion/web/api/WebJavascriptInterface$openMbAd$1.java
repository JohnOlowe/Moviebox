package com.transsion.web.api;

import androidx.core.app.NotificationCompat;
import jy.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/transsion/web/api/WebJavascriptInterface$openMbAd$1", "Ljy/a;", "", "stateEnum", "message", "", "onAdStateCallback", "(Ljava/lang/String;Ljava/lang/String;)V", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WebJavascriptInterface$openMbAd$1 implements a {
    final /* synthetic */ String $callbackId;
    final /* synthetic */ WebJavascriptInterface this$0;

    WebJavascriptInterface$openMbAd$1(WebJavascriptInterface webJavascriptInterface, String str) {
        this.this$0 = webJavascriptInterface;
        this.$callbackId = str;
    }

    public void onAdStateCallback(String str, String str2) {
        Intrinsics.h(str, "stateEnum");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state", str);
        jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
        this.this$0.customWebView.sendResponse(jSONObject.toString(), this.$callbackId);
    }
}
