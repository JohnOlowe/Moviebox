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
public final class TWebViewAdCacheManager {

    /* renamed from: a  reason: collision with root package name */
    public static final TWebViewAdCacheManager f55093a = new TWebViewAdCacheManager();

    /* renamed from: b  reason: collision with root package name */
    private static volatile String f55094b = "";
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static volatile BridgeWebView f55095c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile boolean f55096d;

    private TWebViewAdCacheManager() {
    }

    private final BridgeWebView c(Context context) {
        try {
            return b.f55102a.b(context);
        } catch (Exception e11) {
            b bVar = b.f55102a;
            String message = e11.getMessage();
            bVar.g("createWebViewSafely() --> WebView 创建失败: " + message);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final void g(String str) {
        BridgeWebView bridgeWebView = f55095c;
        if (bridgeWebView != null) {
            bridgeWebView.setTag(-1001, String.valueOf(System.currentTimeMillis()));
            bridgeWebView.stopLoading();
            bridgeWebView.clearHistory();
            bridgeWebView.clearCache(true);
            bridgeWebView.loadUrl(TmcConstants.LOAD_BASE_DATA_URL);
            bridgeWebView.loadUrl(str);
            b bVar = b.f55102a;
            bVar.g("preloadInternal() --> 创建新对象加入缓存池 --> 预加载埋点 --> url = " + str);
            bVar.h(str, "preload");
            bridgeWebView.setTag(-1001, Boolean.TRUE);
            f55094b = str;
        }
    }

    public final void d(BridgeWebView bridgeWebView) {
        ViewGroup viewGroup;
        b bVar = b.f55102a;
        BridgeWebView bridgeWebView2 = f55095c;
        bVar.g("destroy webview curWebview = " + bridgeWebView2 + " ## desWeb = " + bridgeWebView);
        if (n.f61586a.f(bridgeWebView)) {
            if (bridgeWebView != null) {
                h(bridgeWebView);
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

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0070 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$1 r0 = (com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$1 r0 = new com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r5)
            goto L_0x006c
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0031:
            kotlin.ResultKt.b(r5)
            gm.n r5 = gm.n.f61586a
            com.github.lzyzsd.jsbridge.BridgeWebView r2 = f55095c
            boolean r5 = r5.f(r2)
            if (r5 == 0) goto L_0x0049
            com.github.lzyzsd.jsbridge.BridgeWebView r5 = f55095c
            java.lang.String r0 = "webview 已失效"
            if (r5 != 0) goto L_0x0045
            return r0
        L_0x0045:
            r4.h(r5)
            return r0
        L_0x0049:
            com.github.lzyzsd.jsbridge.BridgeWebView r5 = f55095c
            if (r5 != 0) goto L_0x0050
            java.lang.String r5 = "webview 没有预热"
            return r5
        L_0x0050:
            java.lang.String r5 = f55094b
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto L_0x005b
            java.lang.String r5 = "webview url为空"
            return r5
        L_0x005b:
            com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$2 r5 = new com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            r2 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r5 = kotlinx.coroutines.TimeoutKt.e(r2, r5, r0)
            if (r5 != r1) goto L_0x006c
            return r1
        L_0x006c:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L_0x0072
            java.lang.String r5 = "超时还没回来"
        L_0x0072:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.cache.TWebViewAdCacheManager.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final BridgeWebView f(String str, Context context) {
        Intrinsics.h(str, "url");
        b bVar = b.f55102a;
        String str2 = f55094b;
        bVar.g("getWebView() preload --> url = " + str + "  ## mCurrentH5Url = " + str2);
        if (n.f61586a.f(f55095c)) {
            BridgeWebView bridgeWebView = f55095c;
            if (bridgeWebView == null) {
                return null;
            }
            h(bridgeWebView);
        }
        if (Build.VERSION.SDK_INT < 36) {
            if (f55095c == null) {
                if (context == null) {
                    context = Utils.a().getApplicationContext();
                }
                Intrinsics.e(context);
                BridgeWebView c11 = c(context);
                if (c11 == null) {
                    return null;
                }
                f55095c = c11;
            }
            if (!i(str)) {
                g(str);
            }
            f55096d = true;
            return f55095c;
        } else if (context == null) {
            return null;
        } else {
            return c(context);
        }
    }

    public final void h(WebView webView) {
        Intrinsics.h(webView, "webView");
        if (f55095c == webView) {
            f55095c = null;
            f55094b = null;
            f55096d = false;
            b.f55102a.g("invalidate() --> 清空失效的广告缓存 WebView");
        }
    }

    public final boolean i(String str) {
        Intrinsics.h(str, "url");
        if (Build.VERSION.SDK_INT >= 36 || !TextUtils.equals(str, f55094b)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00df  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$1 r0 = (com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$1 r0 = new com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$1
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x003b
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.ResultKt.b(r10)
            goto L_0x00db
        L_0x002e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0036:
            kotlin.ResultKt.b(r10)
            goto L_0x00c6
        L_0x003b:
            kotlin.ResultKt.b(r10)
            gm.n r10 = gm.n.f61586a
            com.github.lzyzsd.jsbridge.BridgeWebView r2 = f55095c
            boolean r10 = r10.f(r2)
            if (r10 == 0) goto L_0x0059
            com.github.lzyzsd.jsbridge.BridgeWebView r9 = f55095c
            if (r9 != 0) goto L_0x0051
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r9
        L_0x0051:
            r8.h(r9)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r9
        L_0x0059:
            int r10 = android.os.Build.VERSION.SDK_INT
            r2 = 36
            if (r10 < r2) goto L_0x006b
            com.transsion.lib_web.cache.b r9 = com.transsion.lib_web.cache.b.f55102a
            java.lang.String r10 = "isWebviewLoaded API 36+，因为 WebView 无法创建，所以这里返回取决于是否需要加载"
            r9.g(r10)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r4)
            return r9
        L_0x006b:
            com.transsion.lib_web.cache.b r10 = com.transsion.lib_web.cache.b.f55102a
            java.lang.String r2 = f55094b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "isWebviewLoaded url = "
            r6.append(r7)
            r6.append(r9)
            java.lang.String r7 = " ## mCurrentH5Url = "
            r6.append(r7)
            r6.append(r2)
            java.lang.String r2 = r6.toString()
            r10.g(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 == 0) goto L_0x0096
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r9
        L_0x0096:
            com.github.lzyzsd.jsbridge.BridgeWebView r2 = f55095c
            if (r2 != 0) goto L_0x00a4
            java.lang.String r9 = "isWebviewLoaded mCurrentWebView = null"
            r10.g(r9)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r9
        L_0x00a4:
            java.lang.String r2 = f55094b
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r9, r2)
            r6 = 0
            if (r2 != 0) goto L_0x00cb
            java.lang.String r2 = "isWebviewLoaded mCurrentWebView != url"
            r10.g(r2)
            if (r9 == 0) goto L_0x00c6
            kotlinx.coroutines.a2 r10 = kotlinx.coroutines.y0.c()
            com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$2$1 r2 = new com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$2$1
            r2.<init>(r9, r6)
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.i.g(r10, r2, r0)
            if (r9 != r1) goto L_0x00c6
            return r1
        L_0x00c6:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r9
        L_0x00cb:
            com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$3 r9 = new com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$3
            r9.<init>(r6)
            r0.label = r3
            r2 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.e(r2, r9, r0)
            if (r10 != r1) goto L_0x00db
            return r1
        L_0x00db:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            if (r10 == 0) goto L_0x00e3
            boolean r5 = r10.booleanValue()
        L_0x00e3:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.a(r5)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.cache.TWebViewAdCacheManager.j(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void k(String str) {
        Intrinsics.h(str, "url");
        b bVar = b.f55102a;
        String str2 = f55094b;
        bVar.g("preload() --> url = " + str + "  ## mCurrentH5Url = " + str2);
        if (!n.f61586a.g()) {
            bVar.g("preload() --> renderer 异常后当前进程关闭预加载");
        } else if (TextUtils.equals(str, f55094b)) {
            bVar.g("preload() --> 正在缓存的地址，无需重复创建 --> url = " + str);
        } else if (Build.VERSION.SDK_INT >= 36) {
            bVar.g("preload() --> API 36+，跳过 WebView 预创建 --> url = " + str);
        } else if (f55096d) {
            bVar.g("preload() --> WebView 使用中，仅记录目标 URL，待归还后再加载 --> url = " + str);
        } else {
            if (f55095c == null) {
                Context applicationContext = Utils.a().getApplicationContext();
                Intrinsics.g(applicationContext, "getApplicationContext(...)");
                BridgeWebView c11 = c(applicationContext);
                if (c11 == null) {
                    bVar.g("preload() --> 设备缺少 WebView 实现，跳过预加载 --> url = " + str);
                    return;
                }
                f55095c = c11;
                bVar.g("preloadInternal() --> 不存在创建新的对象");
            }
            g(str);
        }
    }

    public final void l(BridgeWebView bridgeWebView, String str) {
        ViewGroup viewGroup;
        Intrinsics.h(bridgeWebView, "webView");
        Intrinsics.h(str, "url");
        if (n.f61586a.f(bridgeWebView)) {
            h(bridgeWebView);
        } else if (Build.VERSION.SDK_INT >= 36) {
            d(bridgeWebView);
        } else {
            ViewParent parent = bridgeWebView.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(bridgeWebView);
            }
            f55096d = false;
            b bVar = b.f55102a;
            bVar.g("recycle() --> WebView 归还缓存池 --> url = " + str);
            String str2 = f55094b;
            if (TextUtils.equals(str2, str) || str2 == null || str2.length() == 0) {
                BridgeWebView bridgeWebView2 = f55095c;
                bVar.g("recycle() --> 检测到待加载 URL 一致 mCurrentWebView = " + bridgeWebView2);
                return;
            }
            bVar.g("recycle() --> 检测到待加载 URL，补触 preload --> url = " + str2);
            g(str2);
        }
    }
}
