/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.cache;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.blankj.utilcode.util.Utils;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$1;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$getAdStatus$2;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$1;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$2$1;
import com.transsion.lib_web.cache.TWebViewAdCacheManager$isWebviewLoaded$3;
import com.transsion.lib_web.cache.b;
import gm.n;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

public final class TWebViewAdCacheManager {
    public static final TWebViewAdCacheManager a;
    private static volatile String b;
    private static volatile BridgeWebView c;
    private static volatile boolean d;

    static {
        TWebViewAdCacheManager tWebViewAdCacheManager;
        a = tWebViewAdCacheManager = new TWebViewAdCacheManager();
        b = "";
    }

    private TWebViewAdCacheManager() {
    }

    public static final /* synthetic */ BridgeWebView a() {
        return c;
    }

    public static final /* synthetic */ void b(TWebViewAdCacheManager tWebViewAdCacheManager, String string2) {
        tWebViewAdCacheManager.g(string2);
    }

    private final BridgeWebView c(Context object) {
        b b9 = com.transsion.lib_web.cache.b.a;
        try {
            object = b9.b((Context)object);
        }
        catch (Exception exception) {
            b9 = com.transsion.lib_web.cache.b.a;
            object = exception.getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "createWebViewSafely() --> WebView \u521b\u5efa\u5931\u8d25: ";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            b9.g((String)object);
            object = null;
        }
        return object;
    }

    private final void g(String string2) {
        BridgeWebView bridgeWebView = c;
        if (bridgeWebView != null) {
            long l8 = System.currentTimeMillis();
            Object object = String.valueOf(l8);
            int n8 = -1001;
            bridgeWebView.setTag(n8, object);
            bridgeWebView.stopLoading();
            bridgeWebView.clearHistory();
            boolean bl = true;
            bridgeWebView.clearCache(bl);
            bridgeWebView.loadUrl("about:blank");
            bridgeWebView.loadUrl(string2);
            object = com.transsion.lib_web.cache.b.a;
            CharSequence charSequence = new StringBuilder();
            String string3 = "preloadInternal() --> \u521b\u5efa\u65b0\u5bf9\u8c61\u52a0\u5165\u7f13\u5b58\u6c60 --> \u9884\u52a0\u8f7d\u57cb\u70b9 --> url = ";
            charSequence.append(string3);
            charSequence.append(string2);
            charSequence = charSequence.toString();
            ((b)object).g((String)charSequence);
            charSequence = "preload";
            ((b)object).h(string2, (String)charSequence);
            object = Boolean.TRUE;
            bridgeWebView.setTag(n8, object);
            b = string2;
        }
    }

    public final void d(BridgeWebView bridgeWebView) {
        Object object = com.transsion.lib_web.cache.b.a;
        Object object2 = c;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "destroy webview curWebview = ";
        stringBuilder.append(string2);
        stringBuilder.append(object2);
        stringBuilder.append(" ## desWeb = ");
        stringBuilder.append(bridgeWebView);
        object2 = stringBuilder.toString();
        ((b)object).g((String)object2);
        object = n.a;
        boolean bl = ((n)object).f(bridgeWebView);
        if (bl) {
            if (bridgeWebView == null) {
                return;
            }
            this.h(bridgeWebView);
            return;
        }
        if (bridgeWebView != null) {
            object = bridgeWebView.getParent();
            boolean bl2 = object instanceof ViewGroup;
            if (bl2) {
                object = (ViewGroup)object;
            } else {
                bl = false;
                object = null;
            }
            if (object != null) {
                ((ViewGroup)object).removeView(bridgeWebView);
            }
            bridgeWebView.stopLoading();
            bridgeWebView.clearHistory();
            bl = true;
            bridgeWebView.clearCache(bl);
            object = "about:blank";
            bridgeWebView.loadUrl((String)object);
            bridgeWebView.destroy();
        }
    }

    /*
     * Unable to fully structure code
     */
    public final Object e(Continuation var1_1) {
        var2_2 = var1_1 instanceof TWebViewAdCacheManager$getAdStatus$1;
        if (!var2_2) ** GOTO lbl-1000
        var3_3 = var1_1;
        var3_3 = (TWebViewAdCacheManager$getAdStatus$1)var1_1;
        var4_4 = var3_3.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6 != 0) {
            var3_3.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new TWebViewAdCacheManager$getAdStatus$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_3.result;
        var7_7 = IntrinsicsKt.f();
        var5_5 = var3_3.label;
        var6_6 = 1;
        if (var5_5 == 0) ** GOTO lbl22
        if (var5_5 == var6_6) {
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var1_1);
            var1_1 = n.a;
            var8_8 = TWebViewAdCacheManager.c;
            var9_9 = var1_1.f(var8_8);
            if (var9_9) {
                var1_1 = TWebViewAdCacheManager.c;
                var3_3 = "webview \u5df2\u5931\u6548";
                if (var1_1 == null) {
                    return var3_3;
                }
                this.h((WebView)var1_1);
                return var3_3;
            }
            var1_1 = TWebViewAdCacheManager.c;
            if (var1_1 == null) {
                return "webview \u6ca1\u6709\u9884\u70ed";
            }
            var1_1 = TWebViewAdCacheManager.b;
            var9_9 = TextUtils.isEmpty((CharSequence)var1_1);
            if (var9_9) {
                return "webview url\u4e3a\u7a7a";
            }
            var5_5 = 0;
            var8_8 = null;
            var1_1 = new TWebViewAdCacheManager$getAdStatus$2(null);
            var3_3.label = var6_6;
            var10_10 = 3000L;
            if ((var1_1 = TimeoutKt.e(var10_10, (Function2)var1_1, (Continuation)var3_3)) == var7_7) {
                return var7_7;
            }
        }
        var1_1 = (String)var1_1;
        if (var1_1 == null) {
            var1_1 = "\u8d85\u65f6\u8fd8\u6ca1\u56de\u6765";
        }
        return var1_1;
    }

    public final BridgeWebView f(String string2, Context object) {
        boolean bl;
        int n8;
        int n9;
        Intrinsics.h(string2, "url");
        Object object2 = com.transsion.lib_web.cache.b.a;
        Object object3 = b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getWebView() preload --> url = ");
        stringBuilder.append(string2);
        String string3 = "  ## mCurrentH5Url = ";
        stringBuilder.append(string3);
        stringBuilder.append((String)object3);
        object3 = stringBuilder.toString();
        ((b)object2).g((String)object3);
        object2 = n.a;
        object3 = c;
        boolean n92 = ((n)object2).f((WebView)object3);
        object3 = null;
        if (n92) {
            object2 = c;
            if (object2 == null) {
                return null;
            }
            this.h((WebView)object2);
        }
        if ((n9 = Build.VERSION.SDK_INT) >= (n8 = 36)) {
            if (object == null) {
                return null;
            }
            return this.c((Context)object);
        }
        object2 = c;
        if (object2 == null) {
            if (object == null) {
                object = ((Context)Utils.a()).getApplicationContext();
            }
            Intrinsics.e(object);
            object = this.c((Context)object);
            if (object == null) {
                return null;
            }
            c = object;
        }
        if (!(bl = this.i(string2))) {
            this.g(string2);
        }
        d = true;
        return c;
    }

    public final void h(WebView object) {
        Intrinsics.h(object, "webView");
        Object object2 = c;
        if (object2 == object) {
            c = null;
            b = null;
            d = false;
            object = com.transsion.lib_web.cache.b.a;
            object2 = "invalidate() --> \u6e05\u7a7a\u5931\u6548\u7684\u5e7f\u544a\u7f13\u5b58 WebView";
            ((b)object).g((String)object2);
        }
    }

    public final boolean i(String string2) {
        boolean bl;
        String string3 = "url";
        Intrinsics.h(string2, string3);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 36;
        if (n8 < n9 && (bl = TextUtils.equals(string2, string3 = b))) {
            bl = true;
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    public final Object j(String var1_1, Continuation var2_2) {
        block15: {
            block17: {
                block16: {
                    block12: {
                        block13: {
                            block14: {
                                var3_3 = var2_2 instanceof TWebViewAdCacheManager$isWebviewLoaded$1;
                                if (!var3_3) ** GOTO lbl-1000
                                var4_4 = var2_2;
                                var4_4 = (TWebViewAdCacheManager$isWebviewLoaded$1)var2_2;
                                var5_5 = var4_4.label;
                                var6_6 = -1 << -1;
                                var7_7 = var5_5 & var6_6;
                                if (var7_7 != 0) {
                                    var4_4.label = var5_5 -= var6_6;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var4_4 = new TWebViewAdCacheManager$isWebviewLoaded$1(this, (Continuation)var2_2);
                                }
                                var2_2 = var4_4.result;
                                var8_8 = IntrinsicsKt.f();
                                var6_6 = var4_4.label;
                                var7_7 = 2;
                                var9_9 = 1;
                                var10_10 = false;
                                if (var6_6 == 0) break block12;
                                if (var6_6 == var9_9) break block13;
                                if (var6_6 != var7_7) break block14;
                                ResultKt.b(var2_2);
                                break block15;
                            }
                            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw var1_1;
                        }
                        ResultKt.b(var2_2);
                        break block16;
                    }
                    ResultKt.b(var2_2);
                    var2_2 = n.a;
                    var11_11 = TWebViewAdCacheManager.c;
                    var12_12 = var2_2.f((WebView)var11_11);
                    if (var12_12 != 0) {
                        var1_1 = TWebViewAdCacheManager.c;
                        if (var1_1 == null) {
                            return Boxing.a(false);
                        }
                        this.h((WebView)var1_1);
                        return Boxing.a(false);
                    }
                    var12_12 = Build.VERSION.SDK_INT;
                    var6_6 = 36;
                    if (var12_12 >= var6_6) {
                        com.transsion.lib_web.cache.b.a.g("isWebviewLoaded API 36+\uff0c\u56e0\u4e3a WebView \u65e0\u6cd5\u521b\u5efa\uff0c\u6240\u4ee5\u8fd9\u91cc\u8fd4\u56de\u53d6\u51b3\u4e8e\u662f\u5426\u9700\u8981\u52a0\u8f7d");
                        return Boxing.a((boolean)var9_9);
                    }
                    var2_2 = com.transsion.lib_web.cache.b.a;
                    var11_11 = TWebViewAdCacheManager.b;
                    var13_13 = new StringBuilder();
                    var13_13.append("isWebviewLoaded url = ");
                    var13_13.append((String)var1_1);
                    var14_14 = " ## mCurrentH5Url = ";
                    var13_13.append(var14_14);
                    var13_13.append((String)var11_11);
                    var11_11 = var13_13.toString();
                    var2_2.g((String)var11_11);
                    var6_6 = TextUtils.isEmpty((CharSequence)var1_1);
                    if (var6_6 != 0) {
                        return Boxing.a(false);
                    }
                    var11_11 = TWebViewAdCacheManager.c;
                    if (var11_11 == null) {
                        var2_2.g("isWebviewLoaded mCurrentWebView = null");
                        return Boxing.a(false);
                    }
                    var11_11 = TWebViewAdCacheManager.b;
                    var6_6 = Intrinsics.c(var1_1, var11_11);
                    var13_13 = null;
                    if (var6_6 == 0) {
                        var11_11 = "isWebviewLoaded mCurrentWebView != url";
                        var2_2.g((String)var11_11);
                        if (var1_1 != null) {
                            var2_2 = y0.c();
                            var11_11 = new TWebViewAdCacheManager$isWebviewLoaded$2$1((String)var1_1, null);
                            var4_4.label = var9_9;
                            var1_1 = i.g((CoroutineContext)var2_2, (Function2)var11_11, var4_4);
                            if (var1_1 == var8_8) {
                                return var8_8;
                            } else {
                                ** GOTO lbl80
                            }
                        } else {
                            ** GOTO lbl80
                        }
                    }
                    break block17;
                }
                return Boxing.a(false);
            }
            var1_1 = new TWebViewAdCacheManager$isWebviewLoaded$3(null);
            var4_4.label = var7_7;
            var15_15 = 3000L;
            var2_2 = TimeoutKt.e(var15_15, (Function2)var1_1, var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (Boolean)var2_2;
        if (var2_2 != null) {
            var10_10 = var2_2.booleanValue();
        }
        return Boxing.a(var10_10);
    }

    public final void k(String string2) {
        Intrinsics.h(string2, "url");
        b b9 = com.transsion.lib_web.cache.b.a;
        Object object = b;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("preload() --> url = ");
        charSequence.append(string2);
        String string3 = "  ## mCurrentH5Url = ";
        charSequence.append(string3);
        charSequence.append((String)object);
        object = charSequence.toString();
        b9.g((String)object);
        object = n.a;
        boolean n8 = ((n)object).g();
        if (!n8) {
            b9.g("preload() --> renderer \u5f02\u5e38\u540e\u5f53\u524d\u8fdb\u7a0b\u5173\u95ed\u9884\u52a0\u8f7d");
            return;
        }
        object = b;
        boolean bl = TextUtils.equals(string2, (CharSequence)object);
        if (bl) {
            object = new StringBuilder();
            ((StringBuilder)object).append("preload() --> \u6b63\u5728\u7f13\u5b58\u7684\u5730\u5740\uff0c\u65e0\u9700\u91cd\u590d\u521b\u5efa --> url = ");
            ((StringBuilder)object).append(string2);
            string2 = ((StringBuilder)object).toString();
            b9.g(string2);
            return;
        }
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 36;
        if (n9 >= n10) {
            object = new StringBuilder();
            ((StringBuilder)object).append("preload() --> API 36+\uff0c\u8df3\u8fc7 WebView \u9884\u521b\u5efa --> url = ");
            ((StringBuilder)object).append(string2);
            string2 = ((StringBuilder)object).toString();
            b9.g(string2);
            return;
        }
        boolean bl2 = d;
        if (bl2) {
            object = new StringBuilder();
            ((StringBuilder)object).append("preload() --> WebView \u4f7f\u7528\u4e2d\uff0c\u4ec5\u8bb0\u5f55\u76ee\u6807 URL\uff0c\u5f85\u5f52\u8fd8\u540e\u518d\u52a0\u8f7d --> url = ");
            ((StringBuilder)object).append(string2);
            string2 = ((StringBuilder)object).toString();
            b9.g(string2);
            return;
        }
        object = c;
        if (object == null) {
            object = ((Context)Utils.a()).getApplicationContext();
            charSequence = "getApplicationContext(...)";
            Intrinsics.g(object, (String)charSequence);
            object = this.c((Context)object);
            if (object == null) {
                object = new StringBuilder();
                ((StringBuilder)object).append("preload() --> \u8bbe\u5907\u7f3a\u5c11 WebView \u5b9e\u73b0\uff0c\u8df3\u8fc7\u9884\u52a0\u8f7d --> url = ");
                ((StringBuilder)object).append(string2);
                string2 = ((StringBuilder)object).toString();
                b9.g(string2);
                return;
            }
            c = object;
            object = "preloadInternal() --> \u4e0d\u5b58\u5728\u521b\u5efa\u65b0\u7684\u5bf9\u8c61";
            b9.g((String)object);
        }
        this.g(string2);
    }

    public final void l(BridgeWebView object, String object2) {
        Intrinsics.h(object, "webView");
        Intrinsics.h(object2, "url");
        Object object3 = n.a;
        boolean n8 = ((n)object3).f((WebView)object);
        if (n8) {
            this.h((WebView)object);
            return;
        }
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 36;
        if (n9 >= n10) {
            this.d((BridgeWebView)object);
            return;
        }
        object3 = ((View)object).getParent();
        n10 = object3 instanceof ViewGroup;
        if (n10 != 0) {
            object3 = (ViewGroup)object3;
        } else {
            boolean bl = false;
            object3 = null;
        }
        if (object3 != null) {
            ((ViewGroup)object3).removeView((View)object);
        }
        d = false;
        object = com.transsion.lib_web.cache.b.a;
        object3 = new StringBuilder();
        String string2 = "recycle() --> WebView \u5f52\u8fd8\u7f13\u5b58\u6c60 --> url = ";
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append((String)object2);
        object3 = ((StringBuilder)object3).toString();
        ((b)object).g((String)object3);
        object3 = b;
        int n11 = TextUtils.equals((CharSequence)object3, (CharSequence)object2);
        if (n11 == 0 && object3 != null && (n11 = object3.length()) != 0) {
            object2 = new StringBuilder();
            string2 = "recycle() --> \u68c0\u6d4b\u5230\u5f85\u52a0\u8f7d URL\uff0c\u8865\u89e6 preload --> url = ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append((String)object3);
            object2 = ((StringBuilder)object2).toString();
            ((b)object).g((String)object2);
            this.g((String)object3);
        } else {
            object2 = c;
            object3 = new StringBuilder();
            string2 = "recycle() --> \u68c0\u6d4b\u5230\u5f85\u52a0\u8f7d URL \u4e00\u81f4 mCurrentWebView = ";
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(object2);
            object2 = ((StringBuilder)object3).toString();
            ((b)object).g((String)object2);
        }
    }
}

