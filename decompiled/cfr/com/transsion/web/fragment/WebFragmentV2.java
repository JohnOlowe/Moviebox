/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.o;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.hisavana.mediation.bridge.MediationJsBridge;
import com.therouter.TheRouter;
import com.tn.lib.view.NoNetworkBigView;
import com.transsion.baselib.report.g;
import com.transsion.baselib.report.g$a;
import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsion.lib_web.BaseLibWebFragment;
import com.transsion.web.api.WebJavascriptNavigator;
import com.transsion.web.fragment.WebFragmentV2$a;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;
import com.transsion.web.fragment.WebFragmentV2$b;
import com.transsion.web.fragment.WebFragmentV2$c;
import com.transsion.web.fragment.d;
import com.transsion.web.fragment.e;
import com.transsion.web.fragment.f;
import com.transsion.web.share.k;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import gm.j;
import hj.b;
import hj.i;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a$a;
import nh.m;
import wx.a;
import zg.c;

public final class WebFragmentV2
extends BaseLibWebFragment
implements dz.a,
g {
    public static final WebFragmentV2$a A;
    private static final String B;
    private k r;
    private final ILoginApi s;
    private boolean t;
    private boolean u;
    private final Lazy v;
    private final Lazy w;
    private MediationJsBridge x;
    private final b y;
    private final Lazy z;

    static {
        WebFragmentV2$a webFragmentV2$a;
        A = webFragmentV2$a = new WebFragmentV2$a(null);
        B = WebFragmentV2.class.getSimpleName();
    }

    public WebFragmentV2() {
        Object object = new Object[]{};
        this.s = object = (ILoginApi)TheRouter.d(ILoginApi.class, object);
        this.v = object = LazyKt.b((Function0)object);
        super();
        this.w = object = LazyKt.b((Function0)object);
        this.y = object = this.newLogViewConfig();
        super(this);
        this.z = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Unit a1(WebFragmentV2 webFragmentV2) {
        return WebFragmentV2.m1(webFragmentV2);
    }

    public static /* synthetic */ Unit b1(WebFragmentV2 webFragmentV2, String string2, String string3) {
        return WebFragmentV2.v1(webFragmentV2, string2, string3);
    }

    public static /* synthetic */ a c1() {
        return WebFragmentV2.r1();
    }

    public static /* synthetic */ View d1(WebFragmentV2 webFragmentV2) {
        return WebFragmentV2.t1(webFragmentV2);
    }

    public static /* synthetic */ IDownloadApiProvider e1() {
        return WebFragmentV2.q1();
    }

    public static /* synthetic */ Unit f1() {
        return WebFragmentV2.n1();
    }

    public static final /* synthetic */ a g1(WebFragmentV2 webFragmentV2) {
        return webFragmentV2.o1();
    }

    private final View getNoNetworkView() {
        return (View)this.z.getValue();
    }

    public static final /* synthetic */ k h1(WebFragmentV2 webFragmentV2) {
        return webFragmentV2.r;
    }

    public static final /* synthetic */ String i1() {
        return B;
    }

    private final void j1() {
        boolean bl = this.s1();
        if (!bl) {
            return;
        }
        this.h0().b().setFitsSystemWindows(false);
    }

    private final void k1(WebView object) {
        boolean bl = this.s1();
        if (!bl) {
            return;
        }
        if (object != null && (object = ((WebView)object).getSettings()) != null) {
            WebSettings.LayoutAlgorithm layoutAlgorithm = WebSettings.LayoutAlgorithm.NORMAL;
            ((WebSettings)object).setLayoutAlgorithm(layoutAlgorithm);
            ((WebSettings)object).setUseWideViewPort(true);
            bl = false;
            layoutAlgorithm = null;
            ((WebSettings)object).setLoadWithOverviewMode(false);
        }
    }

    private final View l1() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView((Context)object, false);
        object = new e(this);
        noNetworkBigView.retry((Function0)object);
        object = new f();
        noNetworkBigView.goToSetting((Function0)object);
        return noNetworkBigView;
    }

    private static final Unit m1(WebFragmentV2 webFragmentV2) {
        boolean bl = webFragmentV2.Q0();
        if (bl) {
            bl = false;
            webFragmentV2.u = false;
            webFragmentV2.p1();
        }
        return Unit.a;
    }

    private static final Unit n1() {
        return Unit.a;
    }

    private final a o1() {
        return (a)this.w.getValue();
    }

    private final void p1() {
        ViewParent viewParent = this.h0().i.getParent();
        Intrinsics.f(viewParent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        viewParent = (ConstraintLayout)viewParent;
        Object object = this.getNoNetworkView().getParent();
        if (object != null) {
            object = this.getNoNetworkView();
            ((ViewGroup)viewParent).removeView((View)object);
        }
    }

    private static final IDownloadApiProvider q1() {
        Object[] objectArray = new Object[]{};
        return (IDownloadApiProvider)TheRouter.d(IDownloadApiProvider.class, objectArray);
    }

    private static final a r1() {
        return (a)c.e.a().h(a.class);
    }

    private final boolean s1() {
        boolean bl;
        String string2;
        boolean bl2;
        Bundle bundle = this.getArguments();
        boolean bl3 = false;
        if (bundle != null && (bl2 = bundle.getBoolean(string2 = "embedded_full_width_web", false)) == (bl = true)) {
            bl3 = bl;
        }
        return bl3;
    }

    private static final View t1(WebFragmentV2 webFragmentV2) {
        return webFragmentV2.l1();
    }

    private static final Unit v1(WebFragmentV2 object, String string2, String string3) {
        String string4 = "resultCode";
        Intrinsics.h(string3, string4);
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && (object = ((BaseLibWebFragment)object).o0()) != null) {
            ((BridgeWebView)object).sendResponse(string3, string2);
        }
        return Unit.a;
    }

    private final void w1(String object) {
        boolean bl;
        Object object2 = lg.a.a;
        String string2 = B;
        Intrinsics.g(string2, "TAG");
        String string3 = this.n0();
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "mUrl:";
        stringBuilder.append(string4);
        stringBuilder.append((String)object);
        stringBuilder.append(" onPageFinished  target:");
        stringBuilder.append(string3);
        object = stringBuilder.toString();
        boolean bl2 = true;
        ((a$a)object2).c(string2, (String)object, bl2);
        object = this.getLogViewConfig().g();
        object2 = this.getArguments();
        string2 = "page_from";
        if (object2 != null) {
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        object.put(string2, object2);
        object = this.getLogViewConfig();
        bl = this.j0().isLoadSuccess();
        ((b)object).k(bl);
        object = this.getLogViewConfig().g();
        object2 = String.valueOf(this.j0().getLoad_time());
        object.put("load_time", object2);
        object = this.getLogViewConfig().g();
        object2 = String.valueOf(this.j0().getError_code());
        object.put("error_code", object2);
        object = this.getLogViewConfig().g();
        object2 = this.j0().getError_msg();
        object.put("error_msg", object2);
    }

    private final void x1() {
        ViewParent viewParent = this.getNoNetworkView().getParent();
        if (viewParent == null) {
            viewParent = this.h0().i.getParent();
            Intrinsics.f(viewParent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            viewParent = (ConstraintLayout)viewParent;
            ViewGroup.LayoutParams layoutParams = this.h0().i.getLayoutParams();
            View view = this.getNoNetworkView();
            ((ViewGroup)viewParent).addView(view, layoutParams);
        }
    }

    public void K0(WebView webView, String string2) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(string2, "url");
        super.K0(webView, string2);
        this.w1(string2);
    }

    public void L0(WebView webView, String string2, Bitmap bitmap2) {
        Intrinsics.h(webView, "view");
        String string3 = "url";
        Intrinsics.h(string2, string3);
        super.L0(webView, string2, bitmap2);
        this.getLogViewConfig().g().put(string3, string2);
        this.t = false;
        this.u = false;
    }

    public void M0(WebView webView, int n8, String string2, String string3) {
        super.M0(webView, n8, string2, string3);
        this.t = true;
    }

    public void N0(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceError, "error");
        super.N0(webView, webResourceRequest, webResourceError);
        this.t = true;
    }

    public void P0(RenderProcessGoneDetail object) {
        boolean bl;
        this.t = bl = true;
        this.u = bl;
        Object object2 = this.getLogViewConfig().g();
        Object object3 = "renderer_gone";
        Pair[] pairArray = "1";
        object2.put(object3, pairArray);
        if (object != null) {
            boolean bl2 = j.a((RenderProcessGoneDetail)object);
            object = Boolean.valueOf(bl2).toString();
        } else {
            boolean bl3 = false;
            object = null;
        }
        object2 = i.a;
        object3 = TuplesKt.a("type", "onWebViewRenderProcessGone");
        object = TuplesKt.a("didCrash", object);
        pairArray = new Pair[2];
        pairArray[0] = object3;
        pairArray[bl] = object;
        object = MapsKt.j(pairArray);
        ((i)object2).s("webFragment", "app_perf", (Map)object);
        object = lg.a.a;
        object2 = B;
        Intrinsics.g(object2, "TAG");
        ((a$a)object).i((String)object2, "onWebViewRenderProcessGone didCrash= didCrash", bl);
    }

    public void Y0(String object, int n8, String string2) {
        super.Y0((String)object, n8, string2);
        object = this.getLogViewConfig();
        boolean bl = ((b)object).i();
        if (!bl && !(bl = ((m)(object = m.a)).e())) {
            this.x1();
        }
    }

    public void c0(FragmentActivity fragmentActivity, String string2, String string3, String string4, long l8, String string5) {
        Intrinsics.h(fragmentActivity, "requireActivity");
        Intrinsics.h(string2, "tag");
        Intrinsics.h(string5, "originalUrl");
    }

    public void d0(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "bridgeWebView");
        Object object = this.getContext();
        Object object2 = new WebFragmentV2$b(this, (Context)object);
        bridgeWebView.addJavascriptInterface(object2, "AthenaNative");
        object = new WebJavascriptNavigator();
        object2 = "yy_navigator";
        bridgeWebView.addJavascriptInterface(object, (String)object2);
        object = this.o0();
        if (object != null) {
            object2 = new WebFragmentV2$addJsInterface$2$1((BridgeWebView)object, this);
            object = "WebViewJavascriptBridge";
            bridgeWebView.addJavascriptInterface(object2, (String)object);
        }
        this.x = object = new MediationJsBridge(bridgeWebView);
        bridgeWebView.addJavascriptInterface(object, "HisavanaAdJsBridge");
    }

    public b getLogViewConfig() {
        return this.y;
    }

    public List i0() {
        WebFragmentV2$c webFragmentV2$c;
        Object object = this.x;
        if (object == null || (object = CollectionsKt.e(webFragmentV2$c = new WebFragmentV2$c((MediationJsBridge)object))) == null) {
            object = CollectionsKt.l();
        }
        return object;
    }

    public b newLogViewConfig() {
        b b9 = new b("snifferh5page", false, 2, null);
        return b9;
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        object = "networkCapabilities";
        Intrinsics.h(networkCapabilities, (String)object);
        boolean bl = this.u;
        if (!bl && !(bl = ((b)(object = this.getLogViewConfig())).i()) && (bl = this.t) && (bl = this.Q0())) {
            this.p1();
        }
    }

    public void onCreate(Bundle object) {
        String string2;
        String string3;
        block5: {
            string3 = null;
            super.onCreate((Bundle)object);
            object = this.o0();
            try {
                this.k1((WebView)object);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                object = this.getActivity();
                if (object != null) {
                    boolean bl;
                    object = object.getClass().getSimpleName();
                    string2 = null;
                    String string4 = "MainActivity";
                    int n8 = 2;
                    boolean bl2 = StringsKt.c0((CharSequence)object, string4, false, n8, null);
                    if (bl2 == (bl = true)) break block5;
                }
                if ((object = this.getActivity()) == null) break block5;
                ((Activity)object).finish();
            }
        }
        object = this.getLogViewConfig().g();
        String string5 = this.n0();
        object.put("original_url", string5);
        object = this.getArguments();
        string2 = "tab_code";
        if (object != null) {
            string3 = ((BaseBundle)object).getString(string2);
        }
        this.getLogViewConfig().g().put(string2, string3);
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.s;
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onDestroyView() {
        Object object;
        Object object2 = Result.Companion;
        super.onDestroyView();
        object2 = Unit.a;
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = Result.exceptionOrNull-impl(object2);
        if (object2 != null) {
            object = lg.a.a;
            String string2 = B;
            Intrinsics.g(string2, "TAG");
            object2 = ((Throwable)object2).getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "onDestroyView cleanup failed: ";
            stringBuilder.append(string3);
            stringBuilder.append((String)object2);
            object2 = stringBuilder.toString();
            boolean bl = true;
            ((a$a)object).i(string2, (String)object2, bl);
        }
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                g$a.b(this);
            } else {
                g$a.c(this);
            }
        }
    }

    public void onLogin(UserInfo userInfo) {
        dz.a$a.a(this, userInfo);
    }

    public void onLogout() {
        dz.a$a.b(this);
    }

    public void onPause() {
        super.onPause();
        boolean bl = this.isHidden();
        if (!bl) {
            HashMap hashMap = this.getLogViewConfig().g();
            Object object = this.m0();
            if (object != null) {
                boolean bl2 = ((com.transsion.lib_web.zip.loader.d)object).b();
                object = bl2;
            } else {
                boolean bl3 = false;
                object = null;
            }
            object = String.valueOf(object);
            hashMap.put("is_from_cache", object);
            hashMap = this.getLogViewConfig().g();
            object = o.j(this.j0().getDom_performance());
            String string2 = "dom";
            hashMap.put(string2, object);
            g$a.b(this);
        }
    }

    public void onResume() {
        super.onResume();
        g$a.c(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        dz.a$a.c(this, userInfo);
    }

    public void onViewCreated(View object, Bundle object2) {
        block4: {
            String string2 = "view";
            Intrinsics.h(object, string2);
            try {
                super.onViewCreated((View)object, (Bundle)object2);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                object = this.getActivity();
                if (object != null) {
                    boolean bl;
                    object = object.getClass().getSimpleName();
                    string2 = null;
                    String string3 = "MainActivity";
                    boolean bl2 = StringsKt.c0((CharSequence)object, string3, false, 2, null);
                    if (bl2 == (bl = true)) break block4;
                }
                if ((object = this.getActivity()) == null) break block4;
                ((Activity)object).finish();
            }
        }
        this.j1();
        object = this.o0();
        this.k1((WebView)object);
        object2 = new d(this);
        this.r = object = new k(this, (Function2)object2);
        object = this.s;
        if (object != null) {
            object.g(this);
        }
    }

    public final boolean u1() {
        boolean bl;
        BridgeWebView bridgeWebView = this.o0();
        boolean bl2 = false;
        if (bridgeWebView != null && (bl = bridgeWebView.canGoBack())) {
            bridgeWebView.goBack();
            bl2 = true;
        }
        return bl2;
    }
}

