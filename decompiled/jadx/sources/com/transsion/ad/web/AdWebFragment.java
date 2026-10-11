package com.transsion.ad.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.blankj.utilcode.util.o;
import com.cloud.hisavana.sdk.bridge.HisavanaAdJsBridge;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.hisavana.mediation.bridge.MediationJsBridge;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.ad.MBAd;
import com.transsion.ad.strategy.AdOverridePendingTransitionManager;
import com.transsion.lib_web.BaseLibWebFragment;
import com.transsion.lib_web.zip.loader.c;
import com.transsion.lib_web.zip.loader.d;
import gm.f;
import hj.i;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0003J\u0019\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\u0003J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J)\u0010*\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J)\u00100\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010-\u001a\u00020,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J5\u00104\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010-\u001a\u0002022\b\u0010/\u001a\u0004\u0018\u00010\u00042\b\u00103\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b4\u00105J\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020706H\u0016¢\u0006\u0004\b8\u00109R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001b\u0010N\u001a\u00020I8FX\u0002¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/transsion/ad/web/AdWebFragment;", "Lcom/transsion/lib_web/BaseLibWebFragment;", "<init>", "()V", "", "url", "", "c1", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "Lcom/github/lzyzsd/jsbridge/BridgeWebView;", "bridgeWebView", "d0", "(Lcom/github/lzyzsd/jsbridge/BridgeWebView;)V", "onDestroy", "d1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "hidden", "onHiddenChanged", "(Z)V", "onResume", "onPause", "Landroid/webkit/WebView;", "view", "K0", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "Landroid/graphics/Bitmap;", "favicon", "L0", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceError;", "error", "N0", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "", "failingUrl", "M0", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "", "Lcom/transsion/lib_web/zip/loader/c;", "i0", "()Ljava/util/List;", "Lcom/transsion/ad/web/d;", "r", "Lcom/transsion/ad/web/d;", "pageListener", "s", "Z", "isError", "Lcom/hisavana/mediation/bridge/MediationJsBridge;", "t", "Lcom/hisavana/mediation/bridge/MediationJsBridge;", "mediationJsBridge", "Lcom/transsion/ad/web/e;", "u", "Lcom/transsion/ad/web/e;", "mbAdJsBridge", "Lhj/b;", "v", "Lkotlin/Lazy;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AdWebFragment extends BaseLibWebFragment {

    /* renamed from: r  reason: collision with root package name */
    private d f51800r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f51801s;

    /* renamed from: t  reason: collision with root package name */
    private MediationJsBridge f51802t;

    /* renamed from: u  reason: collision with root package name */
    private e f51803u;

    /* renamed from: v  reason: collision with root package name */
    private final Lazy f51804v = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a implements c {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ MediationJsBridge f51805b;

        a(MediationJsBridge mediationJsBridge) {
            this.f51805b = mediationJsBridge;
        }

        public WebResourceResponse a(WebResourceRequest webResourceRequest) {
            Uri url;
            String uri;
            WebResourceResponse shouldInterceptRequest;
            if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (uri = url.toString()) == null || (shouldInterceptRequest = this.f51805b.shouldInterceptRequest(uri)) == null) {
                return null;
            }
            return shouldInterceptRequest;
        }
    }

    /* compiled from: source */
    public static final class b implements f {
        b() {
        }

        public void a(String str) {
            hi.a e11;
            Intrinsics.h(str, "url");
            MBAd.a c11 = MBAd.f51109a.c();
            if (c11 != null && (e11 = c11.e()) != null) {
                e11.a(str, (AdOverridePendingTransitionManager.AdOverridePendingTransitionEnum) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final hj.b b1() {
        return new hj.b("ad_web_page", false, 2, (DefaultConstructorMarker) null);
    }

    private final void c1(String str) {
        getLogViewConfig().k(j0().isLoadSuccess());
        getLogViewConfig().g().put("load_time", String.valueOf(j0().getLoad_time()));
        getLogViewConfig().g().put("error_code", String.valueOf(j0().getError_code()));
        getLogViewConfig().g().put(OfflineConstantsKt.TRACK_KEY_PRE_ERROR_MSG, j0().getError_msg());
    }

    public void K0(WebView webView, String str) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "url");
        super.K0(webView, str);
        c1(str);
    }

    public void L0(WebView webView, String str, Bitmap bitmap) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "url");
        super.L0(webView, str, bitmap);
        getLogViewConfig().g().put("url", str);
        this.f51801s = false;
    }

    public void M0(WebView webView, int i11, String str, String str2) {
        super.M0(webView, i11, str, str2);
        this.f51801s = true;
    }

    public void N0(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceError, "error");
        super.N0(webView, webResourceRequest, webResourceError);
        this.f51801s = true;
    }

    public void d0(BridgeWebView bridgeWebView) {
        Intrinsics.h(bridgeWebView, "bridgeWebView");
        MediationJsBridge mediationJsBridge = new MediationJsBridge(bridgeWebView);
        this.f51802t = mediationJsBridge;
        bridgeWebView.addJavascriptInterface(mediationJsBridge, HisavanaAdJsBridge.INTERFACE_NAME);
        e eVar = new e(o0());
        this.f51803u = eVar;
        eVar.b(this.f51800r);
        bridgeWebView.addJavascriptInterface(eVar, "MBAdJsBridge");
    }

    public final void d1() {
        e eVar = this.f51803u;
        if (eVar != null) {
            eVar.b((d) null);
        }
    }

    public final hj.b getLogViewConfig() {
        return (hj.b) this.f51804v.getValue();
    }

    public List i0() {
        List e11;
        MediationJsBridge mediationJsBridge = this.f51802t;
        if (mediationJsBridge == null || (e11 = CollectionsKt.e(new a(mediationJsBridge))) == null) {
            return CollectionsKt.l();
        }
        return e11;
    }

    public void onAttach(Context context) {
        d dVar;
        Intrinsics.h(context, "context");
        super.onAttach(context);
        if (context instanceof d) {
            dVar = (d) context;
        } else {
            dVar = null;
        }
        this.f51800r = dVar;
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        if (!getLogViewConfig().i() && this.f51801s) {
            o0().reload();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getLogViewConfig().g().put("original_url", n0());
        W0(new b());
    }

    public void onDestroy() {
        d1();
        super.onDestroy();
    }

    public void onDetach() {
        super.onDetach();
        this.f51800r = null;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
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
            i.f61672a.B(getLogViewConfig());
        }
    }

    public void onResume() {
        super.onResume();
        getLogViewConfig().o(SystemClock.elapsedRealtime());
    }
}
