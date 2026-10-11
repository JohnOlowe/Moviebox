package com.transsion.lib_web.cache;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.o;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.mbridge.msdk.MBridgeConstans;
import gm.i;
import gm.n;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh.m;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f55102a = new b();

    private b() {
    }

    private final void c(BridgeWebView bridgeWebView) {
        int i11;
        WebSettings settings = bridgeWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(false);
        m mVar = m.f34545a;
        Context context = bridgeWebView.getContext();
        Intrinsics.g(context, "getContext(...)");
        if (mVar.j(context)) {
            i11 = -1;
        } else {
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
    }

    private final void d(BridgeWebView bridgeWebView) {
        bridgeWebView.setGson(o.f());
        bridgeWebView.setLayerType(2, (Paint) null);
        bridgeWebView.setOverScrollMode(2);
        bridgeWebView.setWebViewClient(new a(bridgeWebView));
    }

    /* access modifiers changed from: private */
    public final void f(BridgeWebView bridgeWebView, String str) {
        Boolean bool;
        Object tag = bridgeWebView.getTag(-1001);
        if (tag instanceof Boolean) {
            bool = (Boolean) tag;
        } else {
            bool = null;
        }
        if (Intrinsics.c(Boolean.TRUE, bool)) {
            bridgeWebView.setTag(-1001, Boolean.FALSE);
            if (str == null) {
                str = "";
            }
            h(str, "finish");
        }
    }

    public final BridgeWebView b(Context context) {
        Intrinsics.h(context, "context");
        BridgeWebView bridgeWebView = new BridgeWebView(context);
        e(bridgeWebView);
        return bridgeWebView;
    }

    public final void e(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "webView");
        d(bridgeWebView);
        c(bridgeWebView);
    }

    public final void g(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        i iVar = i.f61582a;
        iVar.c("TWebViewProvider --> " + str);
    }

    public final void h(String str, String str2) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, EventConstants.KEY_ACTION);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", str);
        linkedHashMap.put(EventConstants.KEY_ACTION, str2);
        hj.i.f61672a.z("preload", linkedHashMap, "web");
        g("上报 --> action = " + str2 + " --> url = " + str);
    }

    /* compiled from: source */
    public static final class a extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BridgeWebView f55103a;

        a(BridgeWebView bridgeWebView) {
            this.f55103a = bridgeWebView;
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            b.f55102a.f(this.f55103a, str);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            return n.f61586a.c(webView, renderProcessGoneDetail, "preload");
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String str;
            Uri url;
            if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (str = url.toString()) == null) {
                str = "";
            }
            String str2 = null;
            if (StringsKt.W(str, "http", false, 2, (Object) null) || StringsKt.W(str, "https", false, 2, (Object) null) || StringsKt.W(str, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE, false, 2, (Object) null)) {
                return false;
            }
            try {
                b bVar = b.f55102a;
                BridgeWebView bridgeWebView = this.f55103a;
                if (webView != null) {
                    str2 = webView.getUrl();
                }
                bVar.f(bridgeWebView, str2);
            } catch (Exception e11) {
                i iVar = i.f61582a;
                String message = e11.getMessage();
                iVar.d("TWebViewProvider --> loadFinish failed: " + message);
            }
            return true;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, "url");
            if (StringsKt.W(str, "http", false, 2, (Object) null) || StringsKt.W(str, "https", false, 2, (Object) null) || StringsKt.W(str, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE, false, 2, (Object) null)) {
                return false;
            }
            try {
                b.f55102a.f(this.f55103a, str);
            } catch (Exception e11) {
                i iVar = i.f61582a;
                String message = e11.getMessage();
                iVar.d("TWebViewProvider --> loadFinish failed: " + message);
            }
            return true;
        }
    }
}
