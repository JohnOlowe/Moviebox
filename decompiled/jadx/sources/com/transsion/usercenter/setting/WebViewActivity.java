package com.transsion.usercenter.setting;

import android.os.Bundle;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baseui.activity.BaseActivity;
import fw.d1;
import gm.n;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/transsion/usercenter/setting/WebViewActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/d1;", "<init>", "()V", "", "initView", "initData", "m0", "l0", "k0", "h0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "onDestroy", "i0", "()Lfw/d1;", "Landroid/webkit/WebView;", "a", "Landroid/webkit/WebView;", "webView", "", "b", "Ljava/lang/String;", "url", "c", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WebViewActivity extends BaseActivity<d1> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f69470c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public WebView f69471a;

    /* renamed from: b  reason: collision with root package name */
    private String f69472b = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends WebChromeClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebViewActivity f69473a;

        b(WebViewActivity webViewActivity) {
            this.f69473a = webViewActivity;
        }

        public void onProgressChanged(WebView webView, int i11) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            super.onProgressChanged(webView, i11);
        }

        public void onReceivedTitle(WebView webView, String str) {
            AppCompatTextView appCompatTextView;
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            super.onReceivedTitle(webView, str);
            d1 d1Var = (d1) this.f69473a.getMViewBinding();
            if (d1Var != null && (appCompatTextView = d1Var.f73234d) != null) {
                appCompatTextView.setText(str);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WebViewActivity f69474a;

        c(WebViewActivity webViewActivity) {
            this.f69474a = webViewActivity;
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(renderProcessGoneDetail, "detail");
            if (this.f69474a.f69471a == webView) {
                this.f69474a.f69471a = null;
            }
            a.C0299a aVar = lg.a.f27369a;
            boolean a11 = renderProcessGoneDetail.didCrash();
            aVar.i("WebViewActivity", "renderer gone, didCrash=" + a11, true);
            boolean c11 = n.f61586a.c(webView, renderProcessGoneDetail, "user_center");
            if (!this.f69474a.isDestroyed() && !this.f69474a.isFinishing()) {
                this.f69474a.finish();
            }
            return c11;
        }
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [android.view.ViewParent] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void h0() {
        /*
            r4 = this;
            android.webkit.WebView r0 = r4.f69471a
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            r1 = 0
            r4.f69471a = r1
            gm.n r2 = gm.n.f61586a
            boolean r2 = r2.f(r0)
            if (r2 == 0) goto L_0x0011
            return
        L_0x0011:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x001f }
            android.view.ViewParent r2 = r0.getParent()     // Catch:{ all -> 0x001f }
            boolean r3 = r2 instanceof android.view.ViewGroup     // Catch:{ all -> 0x001f }
            if (r3 == 0) goto L_0x0021
            r1 = r2
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1     // Catch:{ all -> 0x001f }
            goto L_0x0021
        L_0x001f:
            r0 = move-exception
            goto L_0x0041
        L_0x0021:
            if (r1 == 0) goto L_0x0026
            r1.removeView(r0)     // Catch:{ all -> 0x001f }
        L_0x0026:
            r0.stopLoading()     // Catch:{ all -> 0x001f }
            android.webkit.WebSettings r1 = r0.getSettings()     // Catch:{ all -> 0x001f }
            r2 = 0
            r1.setJavaScriptEnabled(r2)     // Catch:{ all -> 0x001f }
            r0.clearHistory()     // Catch:{ all -> 0x001f }
            r0.removeAllViews()     // Catch:{ all -> 0x001f }
            r0.destroy()     // Catch:{ all -> 0x001f }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x001f }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x001f }
            goto L_0x004b
        L_0x0041:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x004b:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x006e
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "destroy WebView failed: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 1
            java.lang.String r3 = "WebViewActivity"
            r1.i(r3, r0, r2)
        L_0x006e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.setting.WebViewActivity.h0():void");
    }

    private final void initData() {
        String stringExtra = getIntent().getStringExtra("url");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f69472b = stringExtra;
        WebView webView = new WebView(this);
        this.f69471a = webView;
        ((d1) getMViewBinding()).f73233c.addView(webView);
        WebSettings settings = webView.getSettings();
        Intrinsics.g(settings, "getSettings(...)");
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        WebSettings.LayoutAlgorithm layoutAlgorithm = WebSettings.LayoutAlgorithm.SINGLE_COLUMN;
        settings.setLayoutAlgorithm(layoutAlgorithm);
        settings.supportMultipleWindows();
        settings.setAllowFileAccess(true);
        settings.setNeedInitialFocus(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName("utf-8");
        settings.setLayoutAlgorithm(layoutAlgorithm);
        settings.setDomStorageEnabled(true);
        k0();
        l0();
        m0();
    }

    private final void initView() {
        AppCompatImageButton appCompatImageButton;
        d1 d1Var = (d1) getMViewBinding();
        if (d1Var != null && (appCompatImageButton = d1Var.f73232b) != null) {
            appCompatImageButton.setOnClickListener(new c0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void j0(WebViewActivity webViewActivity, View view) {
        webViewActivity.finish();
    }

    private final void k0() {
        WebView webView = this.f69471a;
        if (webView != null) {
            webView.setWebChromeClient(new b(this));
        }
    }

    private final void l0() {
        WebView webView = this.f69471a;
        if (webView != null) {
            webView.setWebViewClient(new c(this));
        }
    }

    private final void m0() {
        WebView webView;
        if (this.f69472b.length() > 0 && (webView = this.f69471a) != null) {
            webView.loadUrl(this.f69472b);
        }
    }

    /* renamed from: i0 */
    public d1 getViewBinding() {
        d1 c11 = d1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initData();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        h0();
        super.onDestroy();
    }
}
