package com.transsion.payment.lib.strategy.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.u;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.ui.PayWebActivity;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;
import th.h;
import uy.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 V2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00013B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0019\u0010\u0005J\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0005J\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b'\u0010(J\u0019\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020 2\u0006\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b1\u00102R\u0018\u00105\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u00104R\u0016\u0010A\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010@R4\u0010I\u001a\"\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010E0Dj\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010E`F8\u0002X\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bJ\u0010@R\u0016\u0010M\u001a\u00020 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bL\u0010@R\u0016\u0010Q\u001a\u00020N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010U\u001a\u00020R8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006W"}, d2 = {"Lcom/transsion/payment/lib/strategy/ui/PayWebFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lrn/b;", "Lnh/n;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lrn/b;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onDestroyView", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onDisconnected", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "", "w0", "()Z", "", "getClassTag", "()Ljava/lang/String;", "initViewModel", "v0", "(Landroid/view/View;)V", "Landroid/webkit/WebView;", "webView", "q0", "(Landroid/webkit/WebView;)V", "url", "from", "p0", "(Ljava/lang/String;Ljava/lang/String;)Z", "x0", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "strTitle", "Landroid/view/ViewGroup;", "b", "Landroid/view/ViewGroup;", "webLoading", "c", "Landroid/webkit/WebView;", "mCustomWebView", "d", "mUrl", "e", "Z", "isError", "f", "isPayCancel", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "timer", "h", "isTriggerFinishPage", "i", "isRenderProcessGone", "Landroid/webkit/WebChromeClient;", "j", "Landroid/webkit/WebChromeClient;", "mWebChromeClient", "Landroid/webkit/WebViewClient;", "k", "Landroid/webkit/WebViewClient;", "mWebViewClient", "l", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PayWebFragment extends BaseFragment<rn.b> implements n {

    /* renamed from: l  reason: collision with root package name */
    public static final a f56727l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    private static final String f56728m = "https://api.paynicorn.com/sp-gateway/redirect/mock";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f56729a = "";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public ViewGroup f56730b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public WebView f56731c;

    /* renamed from: d  reason: collision with root package name */
    private String f56732d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f56733e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f56734f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final HashMap f56735g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    private boolean f56736h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f56737i;

    /* renamed from: j  reason: collision with root package name */
    private WebChromeClient f56738j = new b(this);

    /* renamed from: k  reason: collision with root package name */
    private WebViewClient f56739k = new c(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final PayWebFragment a() {
            return new PayWebFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends WebChromeClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PayWebFragment f56740a;

        b(PayWebFragment payWebFragment) {
            this.f56740a = payWebFragment;
        }

        public void onProgressChanged(WebView webView, int i11) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            super.onProgressChanged(webView, i11);
        }

        public void onReceivedTitle(WebView webView, String str) {
            rn.b bVar;
            AppCompatTextView appCompatTextView;
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            super.onReceivedTitle(webView, str);
            this.f56740a.f56729a = str;
            String g02 = this.f56740a.f56729a;
            if (g02 != null && (bVar = (rn.b) this.f56740a.getMViewBinding()) != null && (appCompatTextView = bVar.f63077i) != null) {
                appCompatTextView.setText(g02);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PayWebFragment f56741a;

        c(PayWebFragment payWebFragment) {
            this.f56741a = payWebFragment;
        }

        public void onPageFinished(WebView webView, String str) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, "url");
            super.onPageFinished(webView, str);
            if (!this.f56741a.f56733e) {
                this.f56741a.x0(str);
            }
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            HashMap g11;
            ProgressBar progressBar;
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, "url");
            super.onPageStarted(webView, str, bitmap);
            if (!this.f56741a.p0(str, "onPageStarted()")) {
                ViewGroup i02 = this.f56741a.f56730b;
                if (i02 != null) {
                    i02.setVisibility(8);
                }
                rn.b bVar = (rn.b) this.f56741a.getMViewBinding();
                if (!(bVar == null || (progressBar = bVar.f63074f) == null)) {
                    progressBar.setVisibility(8);
                }
                if (this.f56741a.f56735g.get(str) == null) {
                    this.f56741a.f56735g.put(str, Long.valueOf(System.currentTimeMillis()));
                }
                hj.b logViewConfig = this.f56741a.getLogViewConfig();
                if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                    g11.put("url", str);
                }
                this.f56741a.f56733e = false;
            }
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(webResourceRequest, "request");
            Intrinsics.h(webResourceError, "error");
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            d dVar = d.f56668a;
            String e02 = this.f56741a.getClassTag();
            Uri url = webResourceRequest.getUrl();
            dVar.b(e02 + " --> mWebViewClient --> onReceivedError() --> url = " + url + " --> error = " + webResourceError);
            this.f56741a.f56733e = true;
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(webResourceRequest, "request");
            Intrinsics.h(webResourceResponse, "errorResponse");
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            d dVar = d.f56668a;
            String e02 = this.f56741a.getClassTag();
            Uri url = webResourceRequest.getUrl();
            dVar.b(e02 + " --> mWebViewClient --> onReceivedHttpError() --> url = " + url + " --> errorResponse = " + webResourceResponse);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(renderProcessGoneDetail, "detail");
            this.f56741a.f56737i = true;
            FragmentActivity fragmentActivity = null;
            if (this.f56741a.f56731c == webView) {
                this.f56741a.f56731c = null;
            }
            d dVar = d.f56668a;
            String e02 = this.f56741a.getClassTag();
            boolean a11 = renderProcessGoneDetail.didCrash();
            dVar.b(e02 + " --> renderer gone, didCrash = " + a11 + ", close cashier");
            boolean c11 = gm.n.f61586a.c(webView, renderProcessGoneDetail, "payment");
            FragmentActivity activity = this.f56741a.getActivity();
            if (activity != null) {
                if (!activity.isDestroyed() && !activity.isFinishing()) {
                    fragmentActivity = activity;
                }
                if (fragmentActivity != null) {
                    fragmentActivity.finish();
                }
            }
            return c11;
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(webResourceRequest, "request");
            PayWebFragment payWebFragment = this.f56741a;
            String uri = webResourceRequest.getUrl().toString();
            Intrinsics.g(uri, "toString(...)");
            boolean unused = payWebFragment.p0(uri, "shouldInterceptRequest()");
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            String uri;
            Context context;
            if (!(webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (uri = url.toString()) == null)) {
                PayWebFragment payWebFragment = this.f56741a;
                if (StringsKt.W(uri, "tel:", false, 2, (Object) null)) {
                    d dVar = d.f56668a;
                    String e02 = payWebFragment.getClassTag();
                    dVar.b(e02 + " --> mWebViewClient --> shouldOverrideUrlLoading() --> 使用Intent来处理拨号请求 --> url = " + uri);
                    Intent intent = new Intent("android.intent.action.DIAL");
                    intent.setData(Uri.parse(uri));
                    if (!(webView == null || (context = webView.getContext()) == null)) {
                        context.startActivity(intent);
                    }
                    return true;
                } else if (payWebFragment.p0(uri, "shouldOverrideUrlLoading()")) {
                    return true;
                }
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = PayWebFragment.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final void initViewModel() {
        String str;
        boolean z10;
        rn.b bVar;
        AppCompatTextView appCompatTextView;
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString(PayWebActivity.f56721d.a())) == null) {
            str = "";
        }
        this.f56732d = str;
        String[] a11 = u.a(str, "\\/");
        if (a11 != null) {
            if (a11.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                String str2 = a11[a11.length - 1];
                this.f56729a = str2;
                if (str2 != null && (bVar = (rn.b) getMViewBinding()) != null && (appCompatTextView = bVar.f63077i) != null) {
                    appCompatTextView.setText(str2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean p0(String str, String str2) {
        if (this.f56736h) {
            return true;
        }
        if (StringsKt.c0(str, f56728m, false, 2, (Object) null)) {
            this.f56736h = true;
            d dVar = d.f56668a;
            String classTag = getClassTag();
            dVar.b(classTag + " --> mWebViewClient --> checkUrl() --> from = " + str2 + " --> url = " + str);
            e eVar = new e(0);
            String name = e.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, eVar, 0);
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return true;
            }
            activity.finish();
            return true;
        } else if (!StringsKt.c0(str, "https://cashier-serverweb.paynicorn.com/api/cancelPay", false, 2, (Object) null)) {
            return false;
        } else {
            this.f56736h = true;
            d dVar2 = d.f56668a;
            String classTag2 = getClassTag();
            dVar2.b(classTag2 + " --> mWebViewClient --> checkUrl() --> from = " + str2 + " --> url = " + str);
            this.f56734f = true;
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                return true;
            }
            activity2.finish();
            return true;
        }
    }

    private final void q0(WebView webView) {
        Object obj;
        ViewGroup viewGroup;
        if (webView != null && !gm.n.f61586a.f(webView)) {
            try {
                Result.Companion companion = Result.Companion;
                ViewParent parent = webView.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                webView.stopLoading();
                webView.removeAllViews();
                webView.destroy();
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r42 = Result.m4exceptionOrNullimpl(obj);
            if (r42 != null) {
                d dVar = d.f56668a;
                String classTag = getClassTag();
                String message = r42.getMessage();
                dVar.b(classTag + " --> destroy WebView failed: " + message);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(PayWebFragment payWebFragment, View view) {
        WebView webView;
        if (!payWebFragment.f56737i && (webView = payWebFragment.f56731c) != null) {
            webView.reload();
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(PayWebFragment payWebFragment, View view) {
        FragmentActivity activity = payWebFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(PayWebFragment payWebFragment, View view) {
        FragmentActivity activity = payWebFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    private final void v0(View view) {
        ProgressBar progressBar;
        HashMap g11;
        HashMap g12;
        FrameLayout frameLayout;
        Context context = view.getContext();
        WebView webView = new WebView(context);
        rn.b bVar = (rn.b) getMViewBinding();
        int i11 = -1;
        if (!(bVar == null || (frameLayout = bVar.f63070b) == null)) {
            frameLayout.addView(webView, 0, new FrameLayout.LayoutParams(-1, -1));
        }
        webView.setLayerType(2, (Paint) null);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        settings.setSavePassword(false);
        m mVar = m.f34545a;
        Intrinsics.e(context);
        if (!mVar.j(context)) {
            i11 = 1;
        }
        settings.setCacheMode(i11);
        settings.setMixedContentMode(0);
        settings.setTextZoom(100);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setSupportMultipleWindows(false);
        settings.setBlockNetworkImage(false);
        settings.setAllowFileAccess(true);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        settings.setLoadWithOverviewMode(false);
        settings.setUseWideViewPort(false);
        settings.setDomStorageEnabled(true);
        settings.setNeedInitialFocus(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setDefaultFontSize(16);
        settings.setMinimumFontSize(12);
        settings.setGeolocationEnabled(true);
        webView.setWebChromeClient(this.f56738j);
        webView.setWebViewClient(this.f56739k);
        webView.setOverScrollMode(2);
        this.f56731c = webView;
        String str = this.f56732d;
        if (str != null) {
            this.f56735g.put(str, Long.valueOf(System.currentTimeMillis()));
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
                g12.put("url", this.f56732d);
            }
            hj.b logViewConfig2 = getLogViewConfig();
            if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                g11.put("loading", "1");
            }
            rn.b bVar2 = (rn.b) getMViewBinding();
            if (!(bVar2 == null || (progressBar = bVar2.f63074f) == null)) {
                progressBar.setVisibility(0);
            }
            d.f56668a.a(getClassTag() + " --> initWeb() --> WebView初始化完成 --> mCustomWebView?.loadUrl(it) 开始加载收银台 -- url = " + this.f56732d);
            WebView webView2 = this.f56731c;
            if (webView2 != null) {
                webView2.loadUrl(str);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void x0(String str) {
        HashMap g11;
        long j11;
        HashMap g12;
        HashMap g13;
        HashMap g14;
        String str2 = null;
        if (this.f56735g.get(str) != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Long l11 = (Long) this.f56735g.get(str);
            if (l11 != null) {
                j11 = l11.longValue();
            } else {
                j11 = currentTimeMillis;
            }
            long j12 = currentTimeMillis - j11;
            d dVar = d.f56668a;
            String classTag = getClassTag();
            String str3 = this.f56732d;
            dVar.a(classTag + " --> pageFinish() --> mUrl = " + str3 + " -- used time = " + j12);
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g14 = logViewConfig.g()) == null)) {
                g14.put("load_h5_time", String.valueOf(j12));
            }
            if (this.f56735g.get("on_create") != null) {
                Object obj = this.f56735g.get("on_create");
                Intrinsics.e(obj);
                long longValue = currentTimeMillis - ((Number) obj).longValue();
                hj.b logViewConfig2 = getLogViewConfig();
                if (!(logViewConfig2 == null || (g13 = logViewConfig2.g()) == null)) {
                    g13.put("load_time", String.valueOf(longValue));
                }
                this.f56735g.put("on_create", (Object) null);
            }
            hj.b logViewConfig3 = getLogViewConfig();
            if (!(logViewConfig3 == null || (g12 = logViewConfig3.g()) == null)) {
                g12.put("load_h5_time", String.valueOf(j12));
            }
        }
        hj.b logViewConfig4 = getLogViewConfig();
        if (!(logViewConfig4 == null || (g11 = logViewConfig4.g()) == null)) {
            PayWebActivity.a aVar = PayWebActivity.f56721d;
            String b11 = aVar.b();
            Bundle arguments = getArguments();
            if (arguments != null) {
                str2 = arguments.getString(aVar.b());
            }
            g11.put(b11, str2);
        }
        hj.b logViewConfig5 = getLogViewConfig();
        if (logViewConfig5 != null) {
            logViewConfig5.k(true);
        }
    }

    public void initView(View view, Bundle bundle) {
        ConstraintLayout constraintLayout;
        h hVar;
        AppCompatImageView appCompatImageView;
        AppCompatImageView appCompatImageView2;
        AppCompatImageView appCompatImageView3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        rn.b bVar = (rn.b) getMViewBinding();
        if (bVar != null) {
            ConstraintLayout constraintLayout2 = bVar.f63076h;
            Intrinsics.g(constraintLayout2, "toolBar");
            jg.c.k(constraintLayout2);
        }
        this.f56735g.put("on_create", Long.valueOf(System.currentTimeMillis()));
        rn.b bVar2 = (rn.b) getMViewBinding();
        if (!(bVar2 == null || (appCompatImageView3 = bVar2.f63073e) == null)) {
            appCompatImageView3.setOnClickListener(new sn.a(this));
        }
        rn.b bVar3 = (rn.b) getMViewBinding();
        if (!(bVar3 == null || (appCompatImageView2 = bVar3.f63071c) == null)) {
            appCompatImageView2.setOnClickListener(new sn.b(this));
        }
        rn.b bVar4 = (rn.b) getMViewBinding();
        if (!(bVar4 == null || (appCompatImageView = bVar4.f63072d) == null)) {
            appCompatImageView.setOnClickListener(new sn.c(this));
        }
        rn.b bVar5 = (rn.b) getMViewBinding();
        if (bVar5 == null || (hVar = bVar5.f63078j) == null) {
            constraintLayout = null;
        } else {
            constraintLayout = hVar.f35442b;
        }
        this.f56730b = constraintLayout;
        initViewModel();
        v0(view);
        m.f34545a.l(this);
    }

    public hj.b newLogViewConfig() {
        return new hj.b("snifferh5page", false, 2, (DefaultConstructorMarker) null);
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        d dVar = d.f56668a;
        String classTag = getClassTag();
        dVar.a(classTag + " --> onCreate() --> 聚合支付收银台容器初始化");
    }

    public void onDestroy() {
        super.onDestroy();
        m.f34545a.m(this);
        Class<e> cls = e.class;
        Class cls2 = FlowEventBus.class;
        if (this.f56734f) {
            e eVar = new e(-1);
            String name = cls.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name, eVar, 0);
            return;
        }
        e eVar2 = new e(0);
        String name2 = cls.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(cls2)).postEvent(name2, eVar2, 0);
    }

    public void onDestroyView() {
        q0(this.f56731c);
        this.f56731c = null;
        super.onDestroyView();
    }

    /* renamed from: r0 */
    public rn.b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        rn.b c11 = rn.b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final boolean w0() {
        WebView webView = this.f56731c;
        if (webView == null || !webView.canGoBack()) {
            return false;
        }
        WebView webView2 = this.f56731c;
        if (webView2 == null) {
            return true;
        }
        webView2.goBack();
        return true;
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        WebView webView;
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        if (!this.f56737i) {
            hj.b logViewConfig = getLogViewConfig();
            if ((logViewConfig == null || !logViewConfig.i()) && this.f56733e && (webView = this.f56731c) != null) {
                webView.reload();
            }
        }
    }

    public void lazyLoadData() {
    }

    public void onDisconnected() {
    }
}
