package com.transsion.web.api;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import androidx.annotation.Keep;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.google.gson.Gson;
import com.gyf.immersionbar.ImmersionBar;
import com.therouter.TheRouter;
import com.transsion.mbtools.CalendarBean;
import com.transsion.mbtools.CalendarRemindUtils;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.push.bean.CalendarData;
import com.transsion.push.helper.CalendarRemindHelper;
import com.transsion.web.bean.JsCallbackData;
import com.transsion.wrapperadapi.IWrapperAdApi;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import zj.b;
import zj.c;
import zm.j;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0016J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u001a\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010\u001b\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010\u001c\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010\u001d\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010\u001e\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010\u001f\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u0018\u0010 \u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010!\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010#\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u0018\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J\u0018\u0010(\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u0018\u0010)\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010+\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u0018\u0010,\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0007J\u001a\u0010-\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017J\u001a\u0010.\u001a\u00020\u00112\b\u0010/\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007XD¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u00060"}, d2 = {"Lcom/transsion/web/api/WebJavascriptInterface;", "Lcom/github/lzyzsd/jsbridge/BridgeWebView$BaseJavascriptInterface;", "customWebView", "Lcom/github/lzyzsd/jsbridge/BridgeWebView;", "<init>", "(Lcom/github/lzyzsd/jsbridge/BridgeWebView;)V", "TAG", "", "getTAG", "()Ljava/lang/String;", "mLoginApi", "Lcom/transsnet/loginapi/ILoginApi;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "send", "s", "startPage", "", "pageName", "callbackId", "deeplink", "submitFromWeb", "data", "showDetectList", "getUserInfo", "getClientInfo", "openLoading", "closeLoading", "openToast", "closeToast", "goBack", "close", "getToken", "nativeLogin", "calendarRemind", "enableCalendarRemind", "cancelCalendarRemind", "postCallback", "callback", "Lcom/transsion/web/bean/JsCallbackData;", "nativeShare", "h5ShareNative", "openApp", "request", "getNativeStatusBarHeight", "onMember", "openMbAd", "adConfig", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public class WebJavascriptInterface extends BridgeWebView.BaseJavascriptInterface {
    private final String TAG = "WebJavascriptInterface";
    /* access modifiers changed from: private */
    public final BridgeWebView customWebView;
    private final ILoginApi mLoginApi = ((ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]));

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebJavascriptInterface(BridgeWebView bridgeWebView) {
        super(bridgeWebView.getCallbacks());
        Intrinsics.h(bridgeWebView, "customWebView");
        this.customWebView = bridgeWebView;
    }

    /* access modifiers changed from: private */
    public static final Unit calendarRemind$lambda$7(WebJavascriptInterface webJavascriptInterface, String str) {
        webJavascriptInterface.postCallback(new JsCallbackData((String) null, "0", 1, (DefaultConstructorMarker) null), str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit calendarRemind$lambda$8(WebJavascriptInterface webJavascriptInterface, String str, String str2) {
        Intrinsics.h(str2, "it");
        webJavascriptInterface.postCallback(new JsCallbackData(str2, TmcConstants.COLD_OPEN_TYPE), str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit cancelCalendarRemind$lambda$11(WebJavascriptInterface webJavascriptInterface, String str) {
        webJavascriptInterface.postCallback(new JsCallbackData((String) null, "0", 1, (DefaultConstructorMarker) null), str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit cancelCalendarRemind$lambda$12(WebJavascriptInterface webJavascriptInterface, String str, String str2) {
        Intrinsics.h(str2, "it");
        webJavascriptInterface.postCallback(new JsCallbackData(str2, TmcConstants.COLD_OPEN_TYPE), str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit enableCalendarRemind$lambda$10(WebJavascriptInterface webJavascriptInterface, String str, String str2) {
        Intrinsics.h(str2, "it");
        webJavascriptInterface.postCallback(new JsCallbackData(str2, TmcConstants.COLD_OPEN_TYPE), str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit enableCalendarRemind$lambda$9(WebJavascriptInterface webJavascriptInterface, String str) {
        webJavascriptInterface.postCallback(new JsCallbackData("Calendar save successfully", "0"), str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void getClientInfo$lambda$3(WebJavascriptInterface webJavascriptInterface, String str, String str2) {
        webJavascriptInterface.customWebView.sendResponse(str, str2);
    }

    /* access modifiers changed from: private */
    public static final void getNativeStatusBarHeight$lambda$15$lambda$14(WebJavascriptInterface webJavascriptInterface, float f11, String str) {
        webJavascriptInterface.customWebView.sendResponse(Float.valueOf(f11), str);
    }

    /* access modifiers changed from: private */
    public static final void getToken$lambda$4(WebJavascriptInterface webJavascriptInterface, String str, String str2) {
        webJavascriptInterface.customWebView.sendResponse(str, str2);
    }

    /* access modifiers changed from: private */
    public static final void getUserInfo$lambda$2(WebJavascriptInterface webJavascriptInterface, String str, String str2) {
        webJavascriptInterface.customWebView.sendResponse(str, str2);
    }

    /* access modifiers changed from: private */
    public static final void nativeLogin$lambda$6(WebJavascriptInterface webJavascriptInterface, Context context, JSONObject jSONObject) {
        String str;
        ILoginApi iLoginApi = webJavascriptInterface.mLoginApi;
        if (iLoginApi != null) {
            Intrinsics.e(context);
            Intent o11 = iLoginApi.o(context);
            if (o11 != null) {
                if (jSONObject != null) {
                    str = jSONObject.optString("H5Source");
                } else {
                    str = null;
                }
                Intent putExtra = o11.putExtra(EventConstants.KEY_SOURCE, str);
                if (putExtra != null) {
                    context.startActivity(putExtra);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void onMember$lambda$16() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.a(iMemberApi, (Function0) null, 1, (Object) null);
        }
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            iPremiumApi.g((j) null);
        }
    }

    private final void postCallback(JsCallbackData jsCallbackData, String str) {
        this.customWebView.post(new g(this, jsCallbackData, str));
    }

    /* access modifiers changed from: private */
    public static final void postCallback$lambda$13(WebJavascriptInterface webJavascriptInterface, JsCallbackData jsCallbackData, String str) {
        webJavascriptInterface.customWebView.sendResponse(jsCallbackData, str);
    }

    /* access modifiers changed from: private */
    public static final void showDetectList$lambda$1(WebJavascriptInterface webJavascriptInterface, String str) {
        webJavascriptInterface.customWebView.sendResponse("submitFromWeb response from native", str);
    }

    /* access modifiers changed from: private */
    public static final void submitFromWeb$lambda$0(WebJavascriptInterface webJavascriptInterface, String str) {
        webJavascriptInterface.customWebView.sendResponse("submitFromWeb response from native", str);
    }

    @JavascriptInterface
    public final void calendarRemind(String str, String str2) {
        CalendarBean calendarBean;
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("calendarRemind:");
        sb2.append(str);
        try {
            calendarBean = (CalendarBean) new Gson().fromJson(str, CalendarBean.class);
        } catch (Exception unused) {
            calendarBean = null;
        }
        if (calendarBean == null) {
            postCallback(new JsCallbackData("data error:" + str, TmcConstants.COLD_OPEN_TYPE), str2);
            return;
        }
        CalendarRemindUtils.f55173a.d(calendarBean, new o(this, str2), new b(this, str2));
    }

    @JavascriptInterface
    public final void cancelCalendarRemind(String str, String str2) {
        CalendarData calendarData;
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("cancelCalendarRemind:");
        sb2.append(str);
        sb2.append(" ");
        try {
            calendarData = (CalendarData) new Gson().fromJson(str, CalendarData.class);
        } catch (Exception unused) {
            calendarData = null;
        }
        if (calendarData == null) {
            postCallback(new JsCallbackData("data error:" + str, TmcConstants.COLD_OPEN_TYPE), str2);
            return;
        }
        CalendarRemindHelper.f59724a.k(calendarData, new c(this, str2), new d(this, str2));
    }

    @JavascriptInterface
    public void close(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void closeLoading(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void closeToast(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void deeplink(String str, String str2) {
        Intrinsics.h(str, "deeplink");
        Intrinsics.h(str2, "callbackId");
        b bVar = b.f64392a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        b.d(bVar, a11, str, (c) null, 4, (Object) null);
    }

    @JavascriptInterface
    public final void enableCalendarRemind(String str, String str2) {
        CalendarData calendarData;
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("enableCalendarRemind data:");
        sb2.append(str);
        try {
            calendarData = (CalendarData) new Gson().fromJson(str, CalendarData.class);
        } catch (Exception unused) {
            calendarData = null;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("enableCalendarRemind calendarBean:");
        sb3.append(calendarData);
        if (calendarData == null) {
            postCallback(new JsCallbackData("data error:" + str, TmcConstants.COLD_OPEN_TYPE), str2);
            return;
        }
        CalendarRemindHelper.f59724a.h(calendarData, new e(this, str2), new f(this, str2));
    }

    @JavascriptInterface
    public final void getClientInfo(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        String name = Thread.currentThread().getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getClientInfo:");
        sb2.append(str);
        sb2.append(", callbackId: ");
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(name);
        if (!TextUtils.isEmpty(str2)) {
            this.customWebView.post(new m(this, yg.b.f27678a.c(), str2));
        }
    }

    public final ILoginApi getMLoginApi() {
        return this.mLoginApi;
    }

    @JavascriptInterface
    public final void getNativeStatusBarHeight(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        try {
            Result.Companion companion = Result.Companion;
            String name = Thread.currentThread().getName();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getNativeStatBarHeight() --> data = ");
            sb2.append(str);
            sb2.append(" --> callbackId = ");
            sb2.append(str2);
            sb2.append(" --> thread.name = ");
            sb2.append(name);
            if (!TextUtils.isEmpty(str2)) {
                this.customWebView.post(new a(this, ((float) ImmersionBar.getStatusBarHeight((Context) Utils.a())) / Utils.a().getResources().getDisplayMetrics().density, str2));
            }
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    public final String getTAG() {
        return this.TAG;
    }

    @JavascriptInterface
    public final void getToken(String str, String str2) {
        String str3;
        UserInfo i11;
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        String name = Thread.currentThread().getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getToken:");
        sb2.append(str);
        sb2.append(", callbackId: ");
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(name);
        if (!TextUtils.isEmpty(str2)) {
            ILoginApi iLoginApi = this.mLoginApi;
            if (iLoginApi == null || (i11 = iLoginApi.i()) == null) {
                str3 = null;
            } else {
                str3 = i11.getToken();
            }
            this.customWebView.post(new l(this, str3, str2));
        }
    }

    @JavascriptInterface
    public final void getUserInfo(String str, String str2) {
        UserInfo userInfo;
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        String name = Thread.currentThread().getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getUserInfo:");
        sb2.append(str);
        sb2.append(", callbackId: ");
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(name);
        if (!TextUtils.isEmpty(str2)) {
            ILoginApi iLoginApi = this.mLoginApi;
            String str3 = null;
            if (iLoginApi != null) {
                userInfo = iLoginApi.i();
            } else {
                userInfo = null;
            }
            try {
                str3 = o.j(userInfo);
            } catch (Exception unused) {
            }
            this.customWebView.post(new k(this, str3, str2));
        }
    }

    @JavascriptInterface
    public void goBack(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void h5ShareNative(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public final void nativeLogin(String str, String str2) {
        JSONObject jSONObject;
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("nativeLogin:");
        sb2.append(str);
        Context context = this.customWebView.getContext();
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = null;
        }
        this.customWebView.post(new h(this, context, jSONObject));
    }

    @JavascriptInterface
    public void nativeShare(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void onMember(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        this.customWebView.post(new j());
    }

    @JavascriptInterface
    public void openApp(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void openLoading(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void openMbAd(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
        IWrapperAdApi iWrapperAdApi = (IWrapperAdApi) TheRouter.d(IWrapperAdApi.class, new Object[0]);
        if (iWrapperAdApi != null) {
            iWrapperAdApi.b(str, new WebJavascriptInterface$openMbAd$1(this, str2));
        }
    }

    @JavascriptInterface
    public void openToast(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public void request(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    public String send(String str) {
        Intrinsics.h(str, "s");
        return "send";
    }

    @JavascriptInterface
    public final void showDetectList(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        String name = Thread.currentThread().getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("showDetectList:");
        sb2.append(str);
        sb2.append(", callbackId: ");
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(name);
        if (!TextUtils.isEmpty(str2)) {
            this.customWebView.post(new i(this, str2));
        }
    }

    @JavascriptInterface
    public void startPage(String str, String str2) {
        Intrinsics.h(str2, "callbackId");
    }

    @JavascriptInterface
    public final void submitFromWeb(String str, String str2) {
        Intrinsics.h(str, "data");
        Intrinsics.h(str2, "callbackId");
        String name = Thread.currentThread().getName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(", callbackId: ");
        sb2.append(str2);
        sb2.append(" ");
        sb2.append(name);
        if (!TextUtils.isEmpty(str2)) {
            this.customWebView.post(new n(this, str2));
        }
    }
}
