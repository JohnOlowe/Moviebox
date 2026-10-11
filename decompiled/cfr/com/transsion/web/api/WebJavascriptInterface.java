/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.api;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import com.blankj.utilcode.util.Utils;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.github.lzyzsd.jsbridge.BridgeWebView$BaseJavascriptInterface;
import com.google.gson.Gson;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.mbtools.CalendarBean;
import com.transsion.mbtools.CalendarRemindUtils;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.push.bean.CalendarData;
import com.transsion.push.helper.CalendarRemindHelper;
import com.transsion.web.api.WebJavascriptInterface$openMbAd$1;
import com.transsion.web.api.a;
import com.transsion.web.api.b;
import com.transsion.web.api.c;
import com.transsion.web.api.d;
import com.transsion.web.api.e;
import com.transsion.web.api.f;
import com.transsion.web.api.g;
import com.transsion.web.api.h;
import com.transsion.web.api.i;
import com.transsion.web.api.j;
import com.transsion.web.api.k;
import com.transsion.web.api.l;
import com.transsion.web.api.m;
import com.transsion.web.api.n;
import com.transsion.web.api.o;
import com.transsion.web.bean.JsCallbackData;
import com.transsion.wrapperadapi.IWrapperAdApi;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public class WebJavascriptInterface
extends BridgeWebView$BaseJavascriptInterface {
    private final String TAG;
    private final BridgeWebView customWebView;
    private final ILoginApi mLoginApi;

    public WebJavascriptInterface(BridgeWebView object) {
        Intrinsics.h(object, "customWebView");
        Map map2 = object.getCallbacks();
        super(map2);
        this.customWebView = object;
        this.TAG = "WebJavascriptInterface";
        object = new Object[]{};
        this.mLoginApi = object = (ILoginApi)TheRouter.d(ILoginApi.class, object);
    }

    public static /* synthetic */ Unit a(WebJavascriptInterface webJavascriptInterface, String string2) {
        return WebJavascriptInterface.enableCalendarRemind$lambda$9(webJavascriptInterface, string2);
    }

    public static final /* synthetic */ BridgeWebView access$getCustomWebView$p(WebJavascriptInterface webJavascriptInterface) {
        return webJavascriptInterface.customWebView;
    }

    public static /* synthetic */ void b(WebJavascriptInterface webJavascriptInterface, float f9, String string2) {
        WebJavascriptInterface.getNativeStatusBarHeight$lambda$15$lambda$14(webJavascriptInterface, f9, string2);
    }

    public static /* synthetic */ Unit c(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        return WebJavascriptInterface.calendarRemind$lambda$8(webJavascriptInterface, string2, string3);
    }

    private static final Unit calendarRemind$lambda$7(WebJavascriptInterface webJavascriptInterface, String string2) {
        JsCallbackData jsCallbackData = new JsCallbackData(null, "0", 1, null);
        webJavascriptInterface.postCallback(jsCallbackData, string2);
        return Unit.a;
    }

    private static final Unit calendarRemind$lambda$8(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        Intrinsics.h(string3, "it");
        JsCallbackData jsCallbackData = new JsCallbackData(string3, "-1");
        webJavascriptInterface.postCallback(jsCallbackData, string2);
        return Unit.a;
    }

    private static final Unit cancelCalendarRemind$lambda$11(WebJavascriptInterface webJavascriptInterface, String string2) {
        JsCallbackData jsCallbackData = new JsCallbackData(null, "0", 1, null);
        webJavascriptInterface.postCallback(jsCallbackData, string2);
        return Unit.a;
    }

    private static final Unit cancelCalendarRemind$lambda$12(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        Intrinsics.h(string3, "it");
        JsCallbackData jsCallbackData = new JsCallbackData(string3, "-1");
        webJavascriptInterface.postCallback(jsCallbackData, string2);
        return Unit.a;
    }

    public static /* synthetic */ void d(WebJavascriptInterface webJavascriptInterface, Context context, JSONObject jSONObject) {
        WebJavascriptInterface.nativeLogin$lambda$6(webJavascriptInterface, context, jSONObject);
    }

    public static /* synthetic */ void e(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        WebJavascriptInterface.getToken$lambda$4(webJavascriptInterface, string2, string3);
    }

    private static final Unit enableCalendarRemind$lambda$10(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        Intrinsics.h(string3, "it");
        JsCallbackData jsCallbackData = new JsCallbackData(string3, "-1");
        webJavascriptInterface.postCallback(jsCallbackData, string2);
        return Unit.a;
    }

    private static final Unit enableCalendarRemind$lambda$9(WebJavascriptInterface webJavascriptInterface, String string2) {
        JsCallbackData jsCallbackData = new JsCallbackData("Calendar save successfully", "0");
        webJavascriptInterface.postCallback(jsCallbackData, string2);
        return Unit.a;
    }

    public static /* synthetic */ Unit f(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        return WebJavascriptInterface.enableCalendarRemind$lambda$10(webJavascriptInterface, string2, string3);
    }

    public static /* synthetic */ void g(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        WebJavascriptInterface.getClientInfo$lambda$3(webJavascriptInterface, string2, string3);
    }

    private static final void getClientInfo$lambda$3(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        webJavascriptInterface.customWebView.sendResponse(string2, string3);
    }

    private static final void getNativeStatusBarHeight$lambda$15$lambda$14(WebJavascriptInterface object, float f9, String string2) {
        object = ((WebJavascriptInterface)object).customWebView;
        Float f10 = Float.valueOf(f9);
        ((BridgeWebView)object).sendResponse(f10, string2);
    }

    private static final void getToken$lambda$4(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        webJavascriptInterface.customWebView.sendResponse(string2, string3);
    }

    private static final void getUserInfo$lambda$2(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        webJavascriptInterface.customWebView.sendResponse(string2, string3);
    }

    public static /* synthetic */ void h(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        WebJavascriptInterface.getUserInfo$lambda$2(webJavascriptInterface, string2, string3);
    }

    public static /* synthetic */ void i(WebJavascriptInterface webJavascriptInterface, JsCallbackData jsCallbackData, String string2) {
        WebJavascriptInterface.postCallback$lambda$13(webJavascriptInterface, jsCallbackData, string2);
    }

    public static /* synthetic */ void j(WebJavascriptInterface webJavascriptInterface, String string2) {
        WebJavascriptInterface.submitFromWeb$lambda$0(webJavascriptInterface, string2);
    }

    public static /* synthetic */ Unit k(WebJavascriptInterface webJavascriptInterface, String string2, String string3) {
        return WebJavascriptInterface.cancelCalendarRemind$lambda$12(webJavascriptInterface, string2, string3);
    }

    public static /* synthetic */ void l(WebJavascriptInterface webJavascriptInterface, String string2) {
        WebJavascriptInterface.showDetectList$lambda$1(webJavascriptInterface, string2);
    }

    public static /* synthetic */ Unit m(WebJavascriptInterface webJavascriptInterface, String string2) {
        return WebJavascriptInterface.cancelCalendarRemind$lambda$11(webJavascriptInterface, string2);
    }

    public static /* synthetic */ Unit n(WebJavascriptInterface webJavascriptInterface, String string2) {
        return WebJavascriptInterface.calendarRemind$lambda$7(webJavascriptInterface, string2);
    }

    private static final void nativeLogin$lambda$6(WebJavascriptInterface object, Context context, JSONObject object2) {
        object = ((WebJavascriptInterface)object).mLoginApi;
        if (object != null) {
            Intrinsics.e(context);
            object = object.o(context);
            if (object != null) {
                String string2;
                if (object2 != null) {
                    string2 = "H5Source";
                    object2 = ((JSONObject)object2).optString(string2);
                } else {
                    object2 = null;
                }
                string2 = "source";
                object = ((Intent)object).putExtra(string2, (String)object2);
                if (object != null) {
                    context.startActivity((Intent)object);
                }
            }
        }
    }

    public static /* synthetic */ void o() {
        WebJavascriptInterface.onMember$lambda$16();
    }

    private static final void onMember$lambda$16() {
        Object object = null;
        Object object2 = new Object[]{};
        if ((object2 = (IMemberApi)TheRouter.d(IMemberApi.class, object2)) != null) {
            int n8 = 1;
            IMemberApi$a.a((IMemberApi)object2, null, n8, null);
        }
        object2 = IPremiumApi.class;
        object = new Object[]{};
        if ((object = (IPremiumApi)TheRouter.d((Class)object2, (Object[])object)) != null) {
            object.g(null);
        }
    }

    private final void postCallback(JsCallbackData jsCallbackData, String string2) {
        BridgeWebView bridgeWebView = this.customWebView;
        g g9 = new g(this, jsCallbackData, string2);
        bridgeWebView.post(g9);
    }

    private static final void postCallback$lambda$13(WebJavascriptInterface webJavascriptInterface, JsCallbackData jsCallbackData, String string2) {
        webJavascriptInterface.customWebView.sendResponse(jsCallbackData, string2);
    }

    private static final void showDetectList$lambda$1(WebJavascriptInterface webJavascriptInterface, String string2) {
        webJavascriptInterface.customWebView.sendResponse("submitFromWeb response from native", string2);
    }

    private static final void submitFromWeb$lambda$0(WebJavascriptInterface webJavascriptInterface, String string2) {
        webJavascriptInterface.customWebView.sendResponse("submitFromWeb response from native", string2);
    }

    public final void calendarRemind(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        Object object2 = new StringBuilder();
        Object object3 = "calendarRemind:";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object);
        object2 = new Gson();
        object3 = CalendarBean.class;
        object2 = ((Gson)object2).fromJson((String)object, (Class)object3);
        try {
            object2 = (CalendarBean)object2;
        }
        catch (Exception exception) {
            object2 = null;
        }
        if (object2 == null) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("data error:");
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            object2 = new JsCallbackData((String)object, "-1");
            this.postCallback((JsCallbackData)object2, string2);
            return;
        }
        object = CalendarRemindUtils.a;
        object3 = new o(this, string2);
        b b9 = new b(this, string2);
        ((CalendarRemindUtils)object).d((CalendarBean)object2, (Function0)object3, b9);
    }

    public final void cancelCalendarRemind(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("cancelCalendarRemind:");
        ((StringBuilder)object2).append((String)object);
        Object object3 = " ";
        ((StringBuilder)object2).append((String)object3);
        object2 = new Gson();
        object3 = CalendarData.class;
        object2 = ((Gson)object2).fromJson((String)object, (Class)object3);
        try {
            object2 = (CalendarData)object2;
        }
        catch (Exception exception) {
            object2 = null;
        }
        if (object2 == null) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("data error:");
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            object2 = new JsCallbackData((String)object, "-1");
            this.postCallback((JsCallbackData)object2, string2);
            return;
        }
        object = CalendarRemindHelper.a;
        object3 = new c(this, string2);
        d d9 = new d(this, string2);
        ((CalendarRemindHelper)object).k((CalendarData)object2, (Function0)object3, d9);
    }

    public void close(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public void closeLoading(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public void closeToast(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public void deeplink(String string2, String string3) {
        Intrinsics.h(string2, "deeplink");
        Intrinsics.h(string3, "callbackId");
        zj.b b9 = zj.b.a;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        zj.b.d(b9, application, string2, null, 4, null);
    }

    public final void enableCalendarRemind(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        Object object2 = new StringBuilder();
        Object object3 = "enableCalendarRemind data:";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object);
        object2 = new Gson();
        object3 = CalendarData.class;
        object2 = ((Gson)object2).fromJson((String)object, (Class)object3);
        try {
            object2 = (CalendarData)object2;
        }
        catch (Exception exception) {
            object2 = null;
        }
        object3 = new StringBuilder();
        Object object4 = "enableCalendarRemind calendarBean:";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(object2);
        if (object2 == null) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("data error:");
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            object2 = new JsCallbackData((String)object, "-1");
            this.postCallback((JsCallbackData)object2, string2);
            return;
        }
        object = CalendarRemindHelper.a;
        object3 = new e(this, string2);
        object4 = new f(this, string2);
        ((CalendarRemindHelper)object).h((CalendarData)object2, (Function0)object3, (Function1)object4);
    }

    public final void getClientInfo(String string2, String string3) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "callbackId");
        Object object = Thread.currentThread().getName();
        Object object2 = new StringBuilder();
        String string4 = "getClientInfo:";
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(", callbackId: ");
        ((StringBuilder)object2).append(string3);
        string2 = " ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object);
        boolean bl = TextUtils.isEmpty(string3);
        if (!bl) {
            string2 = yg.b.a.c();
            object = this.customWebView;
            object2 = new m(this, string2, string3);
            ((View)object).post((Runnable)object2);
        }
    }

    public final ILoginApi getMLoginApi() {
        return this.mLoginApi;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void getNativeStatusBarHeight(String object, String object2) {
        Throwable throwable2;
        block4: {
            block3: {
                float f9;
                int n8;
                Object object3;
                Intrinsics.h(object, "data");
                Object object4 = "callbackId";
                Intrinsics.h(object2, (String)object4);
                try {
                    object4 = Result.Companion;
                    object4 = Thread.currentThread();
                    object4 = ((Thread)object4).getName();
                    object3 = new StringBuilder();
                    String string2 = "getNativeStatBarHeight() --> data = ";
                    ((StringBuilder)object3).append(string2);
                    ((StringBuilder)object3).append((String)object);
                    object = " --> callbackId = ";
                    ((StringBuilder)object3).append((String)object);
                    ((StringBuilder)object3).append((String)object2);
                    object = " --> thread.name = ";
                    ((StringBuilder)object3).append((String)object);
                    ((StringBuilder)object3).append((String)object4);
                    n8 = TextUtils.isEmpty((CharSequence)object2);
                    if (n8 != 0) break block3;
                    object = Utils.a();
                    n8 = ImmersionBar.getStatusBarHeight((Context)object);
                    object4 = Utils.a();
                    object4 = ((Context)object4).getResources();
                    object4 = ((Resources)object4).getDisplayMetrics();
                    f9 = ((DisplayMetrics)object4).density;
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                float f10 = (float)n8 / f9;
                object4 = this.customWebView;
                object3 = new a(this, f10, (String)object2);
                ((View)object4).post((Runnable)object3);
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final void getToken(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        Object object2 = Thread.currentThread().getName();
        Object object3 = new StringBuilder();
        String string3 = "getToken:";
        ((StringBuilder)object3).append(string3);
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(", callbackId: ");
        ((StringBuilder)object3).append(string2);
        object = " ";
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append((String)object2);
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            object = this.mLoginApi;
            if (object != null && (object = object.i()) != null) {
                object = ((UserInfo)object).getToken();
            } else {
                bl = false;
                object = null;
            }
            object2 = this.customWebView;
            object3 = new l(this, (String)object, string2);
            ((View)object2).post((Runnable)object3);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void getUserInfo(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        String string3 = Thread.currentThread().getName();
        Object object2 = new StringBuilder();
        String string4 = "getUserInfo:";
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(", callbackId: ");
        ((StringBuilder)object2).append(string2);
        object = " ";
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(string3);
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            object = this.mLoginApi;
            string3 = null;
            if (object != null) {
                object = object.i();
            } else {
                bl = false;
                object = null;
            }
            try {
                string3 = com.blankj.utilcode.util.o.j(object);
            }
            catch (Exception exception) {}
            object = this.customWebView;
            object2 = new k(this, string3, string2);
            ((View)object).post((Runnable)object2);
        }
    }

    public void goBack(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public void h5ShareNative(String string2, String string3) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "callbackId");
    }

    public final void nativeLogin(String object, String object2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(object2, "callbackId");
        object2 = new StringBuilder();
        Object object3 = "nativeLogin:";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object);
        object2 = this.customWebView.getContext();
        try {
            object3 = new JSONObject((String)object);
        }
        catch (Exception exception) {
            object3 = null;
        }
        object = this.customWebView;
        h h9 = new h(this, (Context)object2, (JSONObject)object3);
        ((View)object).post(h9);
    }

    public void nativeShare(String string2, String string3) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "callbackId");
    }

    public void onMember(String object, String object2) {
        Intrinsics.h(object2, "callbackId");
        object = this.customWebView;
        object2 = new j();
        ((View)object).post((Runnable)object2);
    }

    public void openApp(String string2, String string3) {
        Intrinsics.h(string2, "data");
        Intrinsics.h(string3, "callbackId");
    }

    public void openLoading(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public void openMbAd(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
        Object object = new Object[]{};
        Object object2 = IWrapperAdApi.class;
        object = (IWrapperAdApi)TheRouter.d(object2, (Object[])object);
        if (object != null) {
            object2 = new WebJavascriptInterface$openMbAd$1(this, string3);
            object.b(string2, (jy.a)object2);
        }
    }

    public void openToast(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public void request(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public String send(String string2) {
        Intrinsics.h(string2, "s");
        return "send";
    }

    public final void showDetectList(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        Object object2 = Thread.currentThread().getName();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "showDetectList:";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        stringBuilder.append(", callbackId: ");
        stringBuilder.append(string2);
        object = " ";
        stringBuilder.append((String)object);
        stringBuilder.append((String)object2);
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            object = this.customWebView;
            object2 = new i(this, string2);
            ((View)object).post((Runnable)object2);
        }
    }

    public void startPage(String string2, String string3) {
        Intrinsics.h(string3, "callbackId");
    }

    public final void submitFromWeb(String object, String string2) {
        Intrinsics.h(object, "data");
        Intrinsics.h(string2, "callbackId");
        Object object2 = Thread.currentThread().getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(", callbackId: ");
        stringBuilder.append(string2);
        object = " ";
        stringBuilder.append((String)object);
        stringBuilder.append((String)object2);
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl) {
            object = this.customWebView;
            object2 = new n(this, string2);
            ((View)object).post((Runnable)object2);
        }
    }
}

