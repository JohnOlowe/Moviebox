package com.transsion.web.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.o;
import com.cloud.hisavana.sdk.bridge.HisavanaAdJsBridge;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.hisavana.mediation.bridge.MediationJsBridge;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.tn.lib.view.NoNetworkBigView;
import com.transsion.athena.jsbridge.AthenaJsInterface;
import com.transsion.baselib.report.g;
import com.transsion.downloadapi.IDownloadApiProvider;
import com.transsion.lib_web.BaseLibWebFragment;
import com.transsion.lib_web.zip.loader.d;
import com.transsion.web.api.WebConstants;
import com.transsion.web.api.WebJavascriptNavigator;
import com.transsion.web.share.k;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import nh.m;

@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ~2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,JC\u00104\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u00100\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0014H\u0016¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020\u000b2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ)\u0010D\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ)\u0010J\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010G\u001a\u00020F2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ5\u0010N\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010G\u001a\u00020L2\b\u0010I\u001a\u0004\u0018\u00010\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\b\u0012\u0004\u0012\u00020Q0PH\u0016¢\u0006\u0004\bR\u0010SJ+\u0010V\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010T\u001a\u00020L2\b\u0010U\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u0006¢\u0006\u0004\bX\u0010\bR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0019\u0010b\u001a\u0004\u0018\u00010]8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u0016\u0010e\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010g\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u001d\u0010m\u001a\u0004\u0018\u00010h8BX\u0002¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u001b\u0010r\u001a\u00020n8BX\u0002¢\u0006\f\n\u0004\bo\u0010j\u001a\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010z\u001a\u00020\"8\u0016X\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010$R\u001b\u0010}\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b{\u0010j\u001a\u0004\b|\u0010\u0013¨\u0006\u0001"}, d2 = {"Lcom/transsion/web/fragment/WebFragmentV2;", "Lcom/transsion/lib_web/BaseLibWebFragment;", "Ldz/a;", "Lcom/transsion/baselib/report/g;", "<init>", "()V", "", "s1", "()Z", "Landroid/webkit/WebView;", "webView", "", "k1", "(Landroid/webkit/WebView;)V", "j1", "x1", "p1", "Landroid/view/View;", "l1", "()Landroid/view/View;", "", "url", "w1", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "hidden", "onHiddenChanged", "(Z)V", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onResume", "onPause", "onDestroyView", "onDestroy", "Lcom/github/lzyzsd/jsbridge/BridgeWebView;", "bridgeWebView", "d0", "(Lcom/github/lzyzsd/jsbridge/BridgeWebView;)V", "Landroidx/fragment/app/FragmentActivity;", "requireActivity", "tag", "title", "", "contentLength", "originalUrl", "c0", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "K0", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "Landroid/webkit/RenderProcessGoneDetail;", "detail", "P0", "(Landroid/webkit/RenderProcessGoneDetail;)V", "Landroid/graphics/Bitmap;", "favicon", "L0", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceError;", "error", "N0", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "", "failingUrl", "M0", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "", "Lcom/transsion/lib_web/zip/loader/c;", "i0", "()Ljava/util/List;", "errorCode", "errorMsg", "Y0", "(Ljava/lang/String;ILjava/lang/String;)V", "u1", "Lcom/transsion/web/share/k;", "r", "Lcom/transsion/web/share/k;", "mWebShareUtil", "Lcom/transsnet/loginapi/ILoginApi;", "s", "Lcom/transsnet/loginapi/ILoginApi;", "getMLoginApi", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "t", "Z", "isError", "u", "isRenderProcessGone", "Lcom/transsion/downloadapi/IDownloadApiProvider;", "v", "Lkotlin/Lazy;", "getIDownloadApiProvider", "()Lcom/transsion/downloadapi/IDownloadApiProvider;", "iDownloadApiProvider", "Lwx/a;", "w", "o1", "()Lwx/a;", "iWebApi", "Lcom/hisavana/mediation/bridge/MediationJsBridge;", "x", "Lcom/hisavana/mediation/bridge/MediationJsBridge;", "mediationJsBridge", "y", "Lhj/b;", "getLogViewConfig", "logViewConfig", "z", "getNoNetworkView", "noNetworkView", "A", "a", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WebFragmentV2 extends BaseLibWebFragment implements dz.a, g {
    public static final a A = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public static final String B = WebFragmentV2.class.getSimpleName();
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public k f70167r;

    /* renamed from: s  reason: collision with root package name */
    private final ILoginApi f70168s = ((ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]));

    /* renamed from: t  reason: collision with root package name */
    private boolean f70169t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f70170u;

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f70171v = LazyKt.b(new a());

    /* renamed from: w  reason: collision with root package name */
    private final Lazy f70172w = LazyKt.b(new b());

    /* renamed from: x  reason: collision with root package name */
    private MediationJsBridge f70173x;

    /* renamed from: y  reason: collision with root package name */
    private final hj.b f70174y = newLogViewConfig();

    /* renamed from: z  reason: collision with root package name */
    private final Lazy f70175z = LazyKt.b(new c(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return WebFragmentV2.B;
        }

        public final WebFragmentV2 b() {
            return new WebFragmentV2();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c implements com.transsion.lib_web.zip.loader.c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MediationJsBridge f70181b;

        c(MediationJsBridge mediationJsBridge) {
            this.f70181b = mediationJsBridge;
        }

        public WebResourceResponse a(WebResourceRequest webResourceRequest) {
            Uri url;
            String uri;
            WebResourceResponse shouldInterceptRequest;
            if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (uri = url.toString()) == null || (shouldInterceptRequest = this.f70181b.shouldInterceptRequest(uri)) == null) {
                return null;
            }
            return shouldInterceptRequest;
        }
    }

    private final View getNoNetworkView() {
        return (View) this.f70175z.getValue();
    }

    private final void j1() {
        if (s1()) {
            h0().getRoot().setFitsSystemWindows(false);
        }
    }

    private final void k1(WebView webView) {
        WebSettings settings;
        if (s1() && webView != null && (settings = webView.getSettings()) != null) {
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(false);
        }
    }

    private final View l1() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        NoNetworkBigView noNetworkBigView = new NoNetworkBigView(requireContext, false);
        noNetworkBigView.retry(new e(this));
        noNetworkBigView.goToSetting(new f());
        return noNetworkBigView;
    }

    /* access modifiers changed from: private */
    public static final Unit m1(WebFragmentV2 webFragmentV2) {
        if (webFragmentV2.Q0()) {
            webFragmentV2.f70170u = false;
            webFragmentV2.p1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit n1() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final wx.a o1() {
        return (wx.a) this.f70172w.getValue();
    }

    private final void p1() {
        ViewParent parent = h0().f61704i.getParent();
        Intrinsics.f(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        ConstraintLayout constraintLayout = (ConstraintLayout) parent;
        if (getNoNetworkView().getParent() != null) {
            constraintLayout.removeView(getNoNetworkView());
        }
    }

    /* access modifiers changed from: private */
    public static final IDownloadApiProvider q1() {
        return (IDownloadApiProvider) TheRouter.d(IDownloadApiProvider.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final wx.a r1() {
        return (wx.a) zg.c.f2522e.a().h(wx.a.class);
    }

    private final boolean s1() {
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean(WebConstants.FIELD_EMBEDDED_FULL_WIDTH_WEB, false)) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final View t1(WebFragmentV2 webFragmentV2) {
        return webFragmentV2.l1();
    }

    /* access modifiers changed from: private */
    public static final Unit v1(WebFragmentV2 webFragmentV2, String str, String str2) {
        BridgeWebView o02;
        Intrinsics.h(str2, "resultCode");
        if (!TextUtils.isEmpty(str) && (o02 = webFragmentV2.o0()) != null) {
            o02.sendResponse(str2, str);
        }
        return Unit.f74408a;
    }

    private final void w1(String str) {
        String str2;
        a.C0299a aVar = lg.a.f27369a;
        String str3 = B;
        Intrinsics.g(str3, "TAG");
        String n02 = n0();
        aVar.c(str3, "mUrl:" + str + " onPageFinished  target:" + n02, true);
        HashMap g11 = getLogViewConfig().g();
        Bundle arguments = getArguments();
        if (arguments != null) {
            str2 = arguments.getString(WebConstants.PAGE_FROM);
        } else {
            str2 = null;
        }
        g11.put(WebConstants.PAGE_FROM, str2);
        getLogViewConfig().k(j0().isLoadSuccess());
        getLogViewConfig().g().put("load_time", String.valueOf(j0().getLoad_time()));
        getLogViewConfig().g().put("error_code", String.valueOf(j0().getError_code()));
        getLogViewConfig().g().put(OfflineConstantsKt.TRACK_KEY_PRE_ERROR_MSG, j0().getError_msg());
    }

    private final void x1() {
        if (getNoNetworkView().getParent() == null) {
            ViewParent parent = h0().f61704i.getParent();
            Intrinsics.f(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            ((ConstraintLayout) parent).addView(getNoNetworkView(), h0().f61704i.getLayoutParams());
        }
    }

    public void K0(WebView webView, String str) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "url");
        super.K0(webView, str);
        w1(str);
    }

    public void L0(WebView webView, String str, Bitmap bitmap) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "url");
        super.L0(webView, str, bitmap);
        getLogViewConfig().g().put("url", str);
        this.f70169t = false;
        this.f70170u = false;
    }

    public void M0(WebView webView, int i11, String str, String str2) {
        super.M0(webView, i11, str, str2);
        this.f70169t = true;
    }

    public void N0(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceError, "error");
        super.N0(webView, webResourceRequest, webResourceError);
        this.f70169t = true;
    }

    public void P0(RenderProcessGoneDetail renderProcessGoneDetail) {
        String str;
        this.f70169t = true;
        this.f70170u = true;
        getLogViewConfig().g().put("renderer_gone", "1");
        if (renderProcessGoneDetail != null) {
            str = Boolean.valueOf(renderProcessGoneDetail.didCrash()).toString();
        } else {
            str = null;
        }
        i.f61672a.s("webFragment", "app_perf", MapsKt.j(TuplesKt.a(NativeComponentConstants.KEY_COMPONENT_TYPE, "onWebViewRenderProcessGone"), TuplesKt.a("didCrash", str)));
        a.C0299a aVar = lg.a.f27369a;
        String str2 = B;
        Intrinsics.g(str2, "TAG");
        aVar.i(str2, "onWebViewRenderProcessGone didCrash= didCrash", true);
    }

    public void Y0(String str, int i11, String str2) {
        super.Y0(str, i11, str2);
        if (!getLogViewConfig().i() && !m.f34545a.e()) {
            x1();
        }
    }

    public void c0(FragmentActivity fragmentActivity, String str, String str2, String str3, long j11, String str4) {
        Intrinsics.h(fragmentActivity, "requireActivity");
        Intrinsics.h(str, "tag");
        Intrinsics.h(str4, "originalUrl");
    }

    public void d0(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "bridgeWebView");
        bridgeWebView.addJavascriptInterface(new b(this, getContext()), "AthenaNative");
        bridgeWebView.addJavascriptInterface(new WebJavascriptNavigator(), "yy_navigator");
        BridgeWebView o02 = o0();
        if (o02 != null) {
            bridgeWebView.addJavascriptInterface(new WebFragmentV2$addJsInterface$2$1(o02, this), "WebViewJavascriptBridge");
        }
        MediationJsBridge mediationJsBridge = new MediationJsBridge(bridgeWebView);
        this.f70173x = mediationJsBridge;
        bridgeWebView.addJavascriptInterface(mediationJsBridge, HisavanaAdJsBridge.INTERFACE_NAME);
    }

    public hj.b getLogViewConfig() {
        return this.f70174y;
    }

    public List i0() {
        List e11;
        MediationJsBridge mediationJsBridge = this.f70173x;
        if (mediationJsBridge == null || (e11 = CollectionsKt.e(new c(mediationJsBridge))) == null) {
            return CollectionsKt.l();
        }
        return e11;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("snifferh5page", false, 2, (DefaultConstructorMarker) null);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        if (!this.f70170u && !getLogViewConfig().i() && this.f70169t && Q0()) {
            p1();
        }
    }

    public void onCreate(Bundle bundle) {
        FragmentActivity activity;
        String str = null;
        try {
            super.onCreate(bundle);
            k1(o0());
        } catch (Throwable th2) {
            th2.printStackTrace();
            FragmentActivity activity2 = getActivity();
            if ((activity2 == null || !StringsKt.c0(activity2.getClass().getSimpleName(), "MainActivity", false, 2, (Object) null)) && (activity = getActivity()) != null) {
                activity.finish();
            }
        }
        getLogViewConfig().g().put("original_url", n0());
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString(WebConstants.TAB_CODE);
        }
        getLogViewConfig().g().put(WebConstants.TAB_CODE, str);
    }

    public void onDestroy() {
        super.onDestroy();
        ILoginApi iLoginApi = this.f70168s;
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
    }

    public void onDestroyView() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            super.onDestroyView();
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            a.C0299a aVar = lg.a.f27369a;
            String str = B;
            Intrinsics.g(str, "TAG");
            String message = r02.getMessage();
            aVar.i(str, "onDestroyView cleanup failed: " + message, true);
        }
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!isResumed()) {
            return;
        }
        if (z10) {
            g.a.b(this);
        } else {
            g.a.c(this);
        }
    }

    public void onLogin(UserInfo userInfo) {
        a.C0800a.a(this, userInfo);
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onPause() {
        Boolean bool;
        super.onPause();
        if (!isHidden()) {
            HashMap g11 = getLogViewConfig().g();
            d m02 = m0();
            if (m02 != null) {
                bool = Boolean.valueOf(m02.b());
            } else {
                bool = null;
            }
            g11.put("is_from_cache", String.valueOf(bool));
            getLogViewConfig().g().put("dom", o.j(j0().getDom_performance()));
            g.a.b(this);
        }
    }

    public void onResume() {
        super.onResume();
        g.a.c(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        try {
            super.onViewCreated(view, bundle);
        } catch (Throwable th2) {
            th2.printStackTrace();
            FragmentActivity activity2 = getActivity();
            if ((activity2 == null || !StringsKt.c0(activity2.getClass().getSimpleName(), "MainActivity", false, 2, (Object) null)) && (activity = getActivity()) != null) {
                activity.finish();
            }
        }
        j1();
        k1(o0());
        this.f70167r = new k(this, new d(this));
        ILoginApi iLoginApi = this.f70168s;
        if (iLoginApi != null) {
            iLoginApi.g(this);
        }
    }

    public final boolean u1() {
        BridgeWebView o02 = o0();
        if (o02 == null || !o02.canGoBack()) {
            return false;
        }
        o02.goBack();
        return true;
    }

    /* compiled from: source */
    public static final class b extends AthenaJsInterface {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WebFragmentV2 f70180b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(WebFragmentV2 webFragmentV2, Context context) {
            super(context);
            this.f70180b = webFragmentV2;
        }

        @JavascriptInterface
        public void track(int i11, String str, String str2) {
            super.track(i11, str, str2);
            this.f70180b.h0().getRoot().post(new g());
        }

        /* access modifiers changed from: private */
        public static final void b() {
        }
    }
}
