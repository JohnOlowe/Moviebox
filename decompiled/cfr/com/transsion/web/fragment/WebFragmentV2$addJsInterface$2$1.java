/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.lib_web.BaseLibWebFragment;
import com.transsion.web.api.WebJavascriptInterface;
import com.transsion.web.bean.ApiRequestData;
import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1$request$1;
import com.transsion.web.fragment.h;
import com.transsion.web.fragment.i;
import com.transsion.web.fragment.j;
import com.transsion.web.fragment.k;
import com.transsion.web.fragment.l;
import com.transsion.web.fragment.m;
import com.transsion.web.fragment.n;
import com.transsion.web.fragment.o;
import com.transsion.web.fragment.p;
import java.util.Map;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a$a;
import org.json.JSONObject;
import xx.a;

public final class WebFragmentV2$addJsInterface$2$1
extends WebJavascriptInterface {
    final /* synthetic */ WebFragmentV2 a;

    WebFragmentV2$addJsInterface$2$1(BridgeWebView bridgeWebView, WebFragmentV2 webFragmentV2) {
        this.a = webFragmentV2;
        super(bridgeWebView);
    }

    private static final void A(WebFragmentV2 object) {
        boolean bl;
        if ((object = ((BaseLibWebFragment)object).o0()) != null && (bl = ((WebView)object).canGoBack())) {
            ((WebView)object).goBack();
        }
    }

    private static final void B(WebFragmentV2 e9, String string2, String string3) {
        Object object = e9.getActivity();
        if (object != null && (object = WebFragmentV2.h1(e9)) != null) {
            e9 = e9.getActivity();
            Intrinsics.e(e9);
            ((com.transsion.web.share.k)object).h((Activity)((Object)e9), string2, string3);
        }
    }

    private static final void C(WebFragmentV2 object, String string2, String string3) {
        com.transsion.web.share.k k8 = WebFragmentV2.h1((WebFragmentV2)object);
        if (k8 != null) {
            object = ((Fragment)object).getChildFragmentManager();
            String string4 = "getChildFragmentManager(...)";
            Intrinsics.g(object, string4);
            k8.k(string2, string3, (FragmentManager)object);
        }
    }

    private static final void D(WebFragmentV2 object, String string2) {
        if ((object = ((BaseLibWebFragment)object).o0()) != null) {
            p p8 = new p((BridgeWebView)object, string2);
            ((View)object).post(p8);
        }
    }

    private static final void E(BridgeWebView object, String object2) {
        object = ((View)object).getContext();
        String string2 = "android.intent.action.VIEW";
        object2 = Uri.parse((String)object2);
        Intent intent = new Intent(string2, (Uri)object2);
        try {
            ((Context)object).startActivity(intent);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private static final void F(WebFragmentV2 webFragmentV2) {
        webFragmentV2.h0().f.setVisibility(0);
    }

    private static final void G(String string2) {
        com.tn.lib.widget.toast.core.h.a.l(string2);
    }

    public static /* synthetic */ void p(WebFragmentV2 webFragmentV2) {
        WebFragmentV2$addJsInterface$2$1.y(webFragmentV2);
    }

    public static /* synthetic */ void q(WebFragmentV2 webFragmentV2) {
        WebFragmentV2$addJsInterface$2$1.z(webFragmentV2);
    }

    public static /* synthetic */ void r(WebFragmentV2 webFragmentV2, String string2, String string3) {
        WebFragmentV2$addJsInterface$2$1.B(webFragmentV2, string2, string3);
    }

    public static /* synthetic */ void s(WebFragmentV2 webFragmentV2, String string2, String string3) {
        WebFragmentV2$addJsInterface$2$1.C(webFragmentV2, string2, string3);
    }

    public static /* synthetic */ void t(WebFragmentV2 webFragmentV2) {
        WebFragmentV2$addJsInterface$2$1.F(webFragmentV2);
    }

    public static /* synthetic */ void u(WebFragmentV2 webFragmentV2) {
        WebFragmentV2$addJsInterface$2$1.A(webFragmentV2);
    }

    public static /* synthetic */ void v(BridgeWebView bridgeWebView, String string2) {
        WebFragmentV2$addJsInterface$2$1.E(bridgeWebView, string2);
    }

    public static /* synthetic */ void w(WebFragmentV2 webFragmentV2, String string2) {
        WebFragmentV2$addJsInterface$2$1.D(webFragmentV2, string2);
    }

    public static /* synthetic */ void x(String string2) {
        WebFragmentV2$addJsInterface$2$1.G(string2);
    }

    private static final void y(WebFragmentV2 e9) {
        if ((e9 = ((Fragment)e9).getActivity()) != null) {
            ((Activity)((Object)e9)).finish();
        }
    }

    private static final void z(WebFragmentV2 webFragmentV2) {
        webFragmentV2.h0().f.setVisibility(8);
    }

    public void close(String object, String object2) {
        Object object3 = "callbackId";
        Intrinsics.h(object2, (String)object3);
        super.close((String)object, (String)object2);
        object = this.a.getActivity();
        if (object != null) {
            object2 = this.a;
            object3 = new o((WebFragmentV2)object2);
            ((Activity)object).runOnUiThread((Runnable)object3);
        }
    }

    public void closeLoading(String object, String object2) {
        Object object3 = "callbackId";
        Intrinsics.h(object2, (String)object3);
        super.closeLoading((String)object, (String)object2);
        object = this.a.getActivity();
        if (object != null) {
            object2 = this.a;
            object3 = new j((WebFragmentV2)object2);
            ((Activity)object).runOnUiThread((Runnable)object3);
        }
    }

    public void goBack(String object, String object2) {
        Object object3 = "callbackId";
        Intrinsics.h(object2, (String)object3);
        super.goBack((String)object, (String)object2);
        object = this.a.getActivity();
        if (object != null) {
            object2 = this.a;
            object3 = new n((WebFragmentV2)object2);
            ((Activity)object).runOnUiThread((Runnable)object3);
        }
    }

    public void h5ShareNative(String string2, String string3) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "callbackId");
        super.h5ShareNative(string2, string3);
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null) {
            WebFragmentV2 webFragmentV2 = this.a;
            k k8 = new k(webFragmentV2, string2, string3);
            fragmentActivity.runOnUiThread(k8);
        }
    }

    public void nativeShare(String string2, String string3) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "callbackId");
        super.nativeShare(string2, string3);
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null) {
            WebFragmentV2 webFragmentV2 = this.a;
            l l8 = new l(webFragmentV2, string2, string3);
            fragmentActivity.runOnUiThread(l8);
        }
    }

    public void openApp(String string2, String object) {
        Intrinsics.h(string2, "data");
        Object object2 = "callbackId";
        Intrinsics.h(object, (String)object2);
        super.openApp(string2, (String)object);
        object = this.a.getActivity();
        if (object != null) {
            object2 = this.a;
            i i8 = new i((WebFragmentV2)object2, string2);
            ((Activity)object).runOnUiThread(i8);
        }
    }

    public void openLoading(String object, String object2) {
        Object object3 = "callbackId";
        Intrinsics.h(object2, (String)object3);
        super.openLoading((String)object, (String)object2);
        object = this.a.getActivity();
        if (object != null) {
            object2 = this.a;
            object3 = new h((WebFragmentV2)object2);
            ((Activity)object).runOnUiThread((Runnable)object3);
        }
    }

    public void openToast(String string2, String object) {
        Object object2 = "callbackId";
        Intrinsics.h(object, (String)object2);
        super.openToast(string2, (String)object);
        if (string2 != null && (object = this.a.getActivity()) != null) {
            object2 = new m(string2);
            ((Activity)object).runOnUiThread((Runnable)object2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void request(String object, String string2) {
        Throwable throwable2;
        boolean bl;
        String string3;
        block4: {
            block2: {
                WebFragmentV2$addJsInterface$2$1$request$1 webFragmentV2$addJsInterface$2$1$request$1;
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                block3: {
                    string3 = "";
                    String string4 = "callbackId";
                    Intrinsics.h(string2, string4);
                    super.request((String)object, string2);
                    bl = true;
                    try {
                        int n8;
                        object5 = lg.a.a;
                        object4 = this.getTAG();
                        object3 = new StringBuilder();
                        object2 = "request :";
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append((String)object);
                        object2 = ", callbackId:";
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append(string2);
                        object3 = ((StringBuilder)object3).toString();
                        ((a$a)object5).c((String)object4, (String)object3, bl);
                        object5 = xx.a.a;
                        object3 = ((a)object5).c((String)object);
                        if (object3 == null || (object = ((ApiRequestData)object3).getApi()) == null || (n8 = object.length()) == 0 || (object = ((ApiRequestData)object3).getMethods()) == null || (n8 = object.length()) == 0) break block2;
                        object = ((ApiRequestData)object3).getHost();
                        if (object != null) break block3;
                        object = vg.a.a;
                        object = ((vg.a$a)object).a();
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object5 = ((ApiRequestData)object3).getApi();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append((String)object);
                ((StringBuilder)object4).append((String)object5);
                String string5 = ((StringBuilder)object4).toString();
                object = this.a;
                object = v.a((u)object);
                object5 = y0.b();
                object2 = this.a;
                object4 = webFragmentV2$addJsInterface$2$1$request$1;
                webFragmentV2$addJsInterface$2$1$request$1 = new WebFragmentV2$addJsInterface$2$1$request$1((ApiRequestData)object3, (WebFragmentV2)object2, string5, this, string2, null);
                int n9 = 2;
                kotlinx.coroutines.i.d((n0)object, (CoroutineContext)object5, null, webFragmentV2$addJsInterface$2$1$request$1, n9, null);
                return;
            }
            object = this.a;
            if ((object = ((BaseLibWebFragment)object).o0()) == null) return;
            ((BridgeWebView)object).sendResponse(string3, string2);
            return;
        }
        a$a a$a = lg.a.a;
        String string6 = this.getTAG();
        StringBuilder stringBuilder = new StringBuilder();
        String string7 = "requestm error :";
        stringBuilder.append(string7);
        stringBuilder.append(throwable2);
        Object object6 = stringBuilder.toString();
        a$a.c(string6, (String)object6, bl);
        object6 = this.a.o0();
        if (object6 == null) return;
        ((BridgeWebView)object6).sendResponse(string3, string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void startPage(String object, String object2) {
        Object object3;
        block16: {
            object3 = "callbackId";
            Intrinsics.h(object2, (String)object3);
            super.startPage((String)object, (String)object2);
            try {
                object2 = lg.a.a;
            }
            catch (Exception exception) {
                return;
            }
            object3 = this.getTAG();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "startPage :";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            String string3 = stringBuilder.toString();
            boolean bl = true;
            ((a$a)object2).c((String)object3, string3, bl);
            if (object != null) break block16;
            object = "{}";
        }
        object2 = new JSONObject((String)object);
        object = "pageName";
        object = ((JSONObject)object2).optString((String)object);
        object3 = "extra";
        object2 = ((JSONObject)object2).optJSONObject((String)object3);
        object = TheRouter.c((String)object);
        object3 = xx.a.a;
        object2 = ((a)object3).a((JSONObject)object2);
        ((a)object3).b((Navigator)object, (Map)object2);
        ak.k.p((Navigator)object);
    }
}

