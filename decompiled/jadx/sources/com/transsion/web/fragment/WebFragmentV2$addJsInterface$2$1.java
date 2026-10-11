package com.transsion.web.fragment;

import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.v;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.web.api.WebJavascriptInterface;
import com.transsion.web.bean.ApiRequestData;
import com.transsion.web.share.k;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import org.json.JSONObject;

/* compiled from: source */
public final class WebFragmentV2$addJsInterface$2$1 extends WebJavascriptInterface {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ WebFragmentV2 f70176a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WebFragmentV2$addJsInterface$2$1(BridgeWebView bridgeWebView, WebFragmentV2 webFragmentV2) {
        super(bridgeWebView);
        this.f70176a = webFragmentV2;
    }

    /* access modifiers changed from: private */
    public static final void A(WebFragmentV2 webFragmentV2) {
        BridgeWebView o02 = webFragmentV2.o0();
        if (o02 != null && o02.canGoBack()) {
            o02.goBack();
        }
    }

    /* access modifiers changed from: private */
    public static final void B(WebFragmentV2 webFragmentV2, String str, String str2) {
        k h12;
        if (webFragmentV2.getActivity() != null && (h12 = webFragmentV2.f70167r) != null) {
            FragmentActivity activity = webFragmentV2.getActivity();
            Intrinsics.e(activity);
            h12.h(activity, str, str2);
        }
    }

    /* access modifiers changed from: private */
    public static final void C(WebFragmentV2 webFragmentV2, String str, String str2) {
        k h12 = webFragmentV2.f70167r;
        if (h12 != null) {
            FragmentManager childFragmentManager = webFragmentV2.getChildFragmentManager();
            Intrinsics.g(childFragmentManager, "getChildFragmentManager(...)");
            h12.k(str, str2, childFragmentManager);
        }
    }

    /* access modifiers changed from: private */
    public static final void D(WebFragmentV2 webFragmentV2, String str) {
        BridgeWebView o02 = webFragmentV2.o0();
        if (o02 != null) {
            o02.post(new p(o02, str));
        }
    }

    /* access modifiers changed from: private */
    public static final void E(BridgeWebView bridgeWebView, String str) {
        try {
            bridgeWebView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public static final void F(WebFragmentV2 webFragmentV2) {
        webFragmentV2.h0().f61701f.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public static final void G(String str) {
        h.f33286a.l(str);
    }

    /* access modifiers changed from: private */
    public static final void y(WebFragmentV2 webFragmentV2) {
        FragmentActivity activity = webFragmentV2.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void z(WebFragmentV2 webFragmentV2) {
        webFragmentV2.h0().f61701f.setVisibility(8);
    }

    @JavascriptInterface
    public void close(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        super.close(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new o(this.f70176a));
        }
    }

    @JavascriptInterface
    public void closeLoading(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        super.closeLoading(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new j(this.f70176a));
        }
    }

    @JavascriptInterface
    public void goBack(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        super.goBack(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new n(this.f70176a));
        }
    }

    @JavascriptInterface
    public void h5ShareNative(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        super.h5ShareNative(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new k(this.f70176a, str, str2));
        }
    }

    @JavascriptInterface
    public void nativeShare(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        super.nativeShare(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new l(this.f70176a, str, str2));
        }
    }

    @JavascriptInterface
    public void openApp(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        super.openApp(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new i(this.f70176a, str));
        }
    }

    @JavascriptInterface
    public void openLoading(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        super.openLoading(str, str2);
        FragmentActivity activity = this.f70176a.getActivity();
        if (activity != null) {
            activity.runOnUiThread(new h(this.f70176a));
        }
    }

    @JavascriptInterface
    public void openToast(String str, String str2) {
        FragmentActivity activity;
        Intrinsics.h(str2, "callbackId");
        super.openToast(str, str2);
        if (str != null && (activity = this.f70176a.getActivity()) != null) {
            activity.runOnUiThread(new m(str));
        }
    }

    @JavascriptInterface
    public void request(String str, String str2) {
        String api;
        Intrinsics.h(str2, "callbackId");
        super.request(str, str2);
        try {
            a.f27369a.c(getTAG(), "request :" + str + ", callbackId:" + str2, true);
            ApiRequestData c11 = xx.a.f77530a.c(str);
            if (!(c11 == null || (api = c11.getApi()) == null)) {
                if (api.length() != 0) {
                    String methods = c11.getMethods();
                    if (methods != null) {
                        if (methods.length() != 0) {
                            String host = c11.getHost();
                            if (host == null) {
                                host = vg.a.f27554a.a();
                            }
                            t1 unused = k.d(v.a(this.f70176a), y0.b(), (CoroutineStart) null, new WebFragmentV2$addJsInterface$2$1$request$1(c11, this.f70176a, host + c11.getApi(), this, str2, (Continuation<? super WebFragmentV2$addJsInterface$2$1$request$1>) null), 2, (Object) null);
                            return;
                        }
                    }
                }
            }
            BridgeWebView o02 = this.f70176a.o0();
            if (o02 != null) {
                o02.sendResponse("", str2);
            }
        } catch (Throwable th2) {
            a.f27369a.c(getTAG(), "requestm error :" + th2, true);
            BridgeWebView o03 = this.f70176a.o0();
            if (o03 != null) {
                o03.sendResponse("", str2);
            }
        }
    }

    @JavascriptInterface
    public void startPage(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        super.startPage(str, str2);
        try {
            a.C0299a aVar = a.f27369a;
            String tag = getTAG();
            aVar.c(tag, "startPage :" + str, true);
            if (str == null) {
                str = "{}";
            }
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("pageName");
            JSONObject optJSONObject = jSONObject.optJSONObject("extra");
            Navigator c11 = TheRouter.c(optString);
            xx.a aVar2 = xx.a.f77530a;
            aVar2.b(c11, aVar2.a(optJSONObject));
            ak.k.p(c11);
        } catch (Exception unused) {
        }
    }
}
