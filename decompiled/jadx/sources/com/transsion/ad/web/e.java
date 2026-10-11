package com.transsion.ad.web;

import android.webkit.JavascriptInterface;
import androidx.core.app.NotificationCompat;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: source */
public class e extends BridgeWebView.BaseJavascriptInterface {

    /* renamed from: c  reason: collision with root package name */
    public static final a f51819c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final BridgeWebView f51820a;

    /* renamed from: b  reason: collision with root package name */
    private d f51821b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ e f51822a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f51823b;

        b(e eVar, String str) {
            this.f51822a = eVar;
            this.f51823b = str;
        }

        public void onAdStateCallback(String str, String str2) {
            Intrinsics.h(str, "stateEnum");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("state", str);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str2);
            this.f51822a.f51820a.sendResponse(jSONObject.toString(), this.f51823b);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(BridgeWebView bridgeWebView) {
        super(bridgeWebView.getCallbacks());
        Intrinsics.h(bridgeWebView, "customWebView");
        this.f51820a = bridgeWebView;
    }

    public final void b(d dVar) {
        this.f51821b = dVar;
    }

    @JavascriptInterface
    public void onAdClick() {
        d dVar = this.f51821b;
        if (dVar != null) {
            dVar.h();
        }
    }

    @JavascriptInterface
    public void onAdError() {
        d dVar = this.f51821b;
        if (dVar != null) {
            dVar.n();
        }
    }

    @JavascriptInterface
    public void onAdShown(String str) {
        Intrinsics.h(str, "data");
        d dVar = this.f51821b;
        if (dVar != null) {
            dVar.f();
        }
    }

    @JavascriptInterface
    public void openMbAd(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        c.f51815a.a(str, new b(this, str2));
    }

    public String send(String str) {
        return "send";
    }
}
