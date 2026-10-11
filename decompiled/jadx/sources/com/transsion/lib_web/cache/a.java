package com.transsion.lib_web.cache;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import gm.n;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55099a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static String f55100b = "";

    /* renamed from: c  reason: collision with root package name */
    private static BridgeWebView f55101c;

    private a() {
    }

    private final BridgeWebView a(Context context) {
        try {
            return b.f55102a.b(context);
        } catch (Exception e11) {
            b bVar = b.f55102a;
            String message = e11.getMessage();
            bVar.g("createWebViewSafely() --> WebView 创建失败: " + message);
            return null;
        }
    }

    public final void b(BridgeWebView bridgeWebView) {
        ViewGroup viewGroup;
        if (n.f61586a.f(bridgeWebView)) {
            if (bridgeWebView != null) {
                d(bridgeWebView);
            }
        } else if (bridgeWebView != null) {
            ViewParent parent = bridgeWebView.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(bridgeWebView);
            }
            bridgeWebView.stopLoading();
            bridgeWebView.clearHistory();
            bridgeWebView.clearCache(true);
            bridgeWebView.loadUrl(TmcConstants.LOAD_BASE_DATA_URL);
            bridgeWebView.destroy();
        }
    }

    public final BridgeWebView c(String str, Context context) {
        Intrinsics.h(str, "url");
        if (n.f61586a.f(f55101c)) {
            BridgeWebView bridgeWebView = f55101c;
            if (bridgeWebView == null) {
                return null;
            }
            d(bridgeWebView);
        }
        if (e(str)) {
            BridgeWebView bridgeWebView2 = f55101c;
            f55101c = null;
            f55100b = null;
            b bVar = b.f55102a;
            bVar.g("get() --> 缓存命中，直接复用 --> url = " + str);
            if (bridgeWebView2 != null) {
                return bridgeWebView2;
            }
            if (context == null) {
                context = Utils.a().getApplicationContext();
            }
            Intrinsics.e(context);
            return a(context);
        }
        b bVar2 = b.f55102a;
        bVar2.g("get() --> 没有缓存，直接创建一个新的 --> url = " + str);
        if (context == null) {
            context = Utils.a().getApplicationContext();
        }
        Intrinsics.e(context);
        return a(context);
    }

    public final void d(WebView webView) {
        Intrinsics.h(webView, "webView");
        if (f55101c == webView) {
            f55101c = null;
            f55100b = null;
            b.f55102a.g("invalidate() --> 清空失效的普通缓存 WebView");
        }
    }

    public final boolean e(String str) {
        Intrinsics.h(str, "url");
        return TextUtils.equals(str, f55100b);
    }

    public final void f(String str) {
        Intrinsics.h(str, "url");
        if (!n.f61586a.g()) {
            b.f55102a.g("preload() --> renderer 异常后当前进程关闭预加载");
        } else if (TextUtils.equals(str, f55100b)) {
            b bVar = b.f55102a;
            bVar.g("preload() --> 正在缓存的地址，无需重复创建 --> url = " + str);
        } else {
            f55100b = str;
            if (Build.VERSION.SDK_INT >= 36) {
                b bVar2 = b.f55102a;
                bVar2.g("preload() --> API 36+，跳过 WebView 预创建 --> url = " + str);
                return;
            }
            if (f55101c == null) {
                Context applicationContext = Utils.a().getApplicationContext();
                Intrinsics.g(applicationContext, "getApplicationContext(...)");
                BridgeWebView a11 = a(applicationContext);
                if (a11 == null) {
                    b bVar3 = b.f55102a;
                    bVar3.g("preload() --> 设备缺少 WebView 实现，跳过预加载 --> url = " + str);
                    return;
                }
                f55101c = a11;
                b.f55102a.g("preloadInternal() --> 不存在创建新的对象");
            }
            BridgeWebView bridgeWebView = f55101c;
            if (bridgeWebView != null) {
                bridgeWebView.setTag(-1001, String.valueOf(System.currentTimeMillis()));
                bridgeWebView.stopLoading();
                bridgeWebView.clearHistory();
                bridgeWebView.clearCache(true);
                bridgeWebView.loadUrl(TmcConstants.LOAD_BASE_DATA_URL);
                bridgeWebView.loadUrl(str);
                b bVar4 = b.f55102a;
                bVar4.g("preloadInternal() --> 创建新对象加入缓存池 --> 预加载埋点 --> url = " + str);
                bVar4.h(str, "preload");
                bridgeWebView.setTag(-1001, Boolean.TRUE);
            }
        }
    }
}
