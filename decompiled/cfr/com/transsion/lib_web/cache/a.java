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
import com.transsion.lib_web.cache.b;
import gm.n;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;
    private static String b;
    private static BridgeWebView c;

    static {
        a a9;
        a = a9 = new a();
        b = "";
    }

    private a() {
    }

    private final BridgeWebView a(Context object) {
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

    public final void b(BridgeWebView bridgeWebView) {
        Object object = n.a;
        boolean bl = ((n)object).f(bridgeWebView);
        if (bl) {
            if (bridgeWebView == null) {
                return;
            }
            this.d(bridgeWebView);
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

    public final BridgeWebView c(String object, Context context) {
        Intrinsics.h(object, "url");
        Object object2 = n.a;
        Object object3 = c;
        boolean bl = ((n)object2).f((WebView)object3);
        object3 = null;
        if (bl) {
            object2 = c;
            if (object2 == null) {
                return null;
            }
            this.d((WebView)object2);
        }
        if (bl = this.e((String)object)) {
            object2 = c;
            c = null;
            b = null;
            object3 = com.transsion.lib_web.cache.b.a;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "get() --> \u7f13\u5b58\u547d\u4e2d\uff0c\u76f4\u63a5\u590d\u7528 --> url = ";
            stringBuilder.append(string2);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            ((b)object3).g((String)object);
            if (object2 == null) {
                if (context == null) {
                    object = Utils.a();
                    context = ((Context)object).getApplicationContext();
                }
                Intrinsics.e(context);
                object2 = this.a(context);
            }
        } else {
            object2 = com.transsion.lib_web.cache.b.a;
            object3 = new StringBuilder();
            String string3 = "get() --> \u6ca1\u6709\u7f13\u5b58\uff0c\u76f4\u63a5\u521b\u5efa\u4e00\u4e2a\u65b0\u7684 --> url = ";
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append((String)object);
            object = ((StringBuilder)object3).toString();
            ((b)object2).g((String)object);
            if (context == null) {
                object = Utils.a();
                context = ((Context)object).getApplicationContext();
            }
            Intrinsics.e(context);
            object2 = this.a(context);
        }
        return object2;
    }

    public final void d(WebView object) {
        Intrinsics.h(object, "webView");
        Object object2 = c;
        if (object2 == object) {
            c = null;
            b = null;
            object = com.transsion.lib_web.cache.b.a;
            object2 = "invalidate() --> \u6e05\u7a7a\u5931\u6548\u7684\u666e\u901a\u7f13\u5b58 WebView";
            ((b)object).g((String)object2);
        }
    }

    public final boolean e(String string2) {
        Intrinsics.h(string2, "url");
        String string3 = b;
        return TextUtils.equals(string2, string3);
    }

    public final void f(String object) {
        Object object2;
        Intrinsics.h(object, "url");
        Object object3 = n.a;
        boolean n8 = ((n)object3).g();
        if (!n8) {
            com.transsion.lib_web.cache.b.a.g("preload() --> renderer \u5f02\u5e38\u540e\u5f53\u524d\u8fdb\u7a0b\u5173\u95ed\u9884\u52a0\u8f7d");
            return;
        }
        object3 = b;
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)object3);
        if (bl) {
            object3 = com.transsion.lib_web.cache.b.a;
            StringBuilder object22 = new StringBuilder();
            object22.append("preload() --> \u6b63\u5728\u7f13\u5b58\u7684\u5730\u5740\uff0c\u65e0\u9700\u91cd\u590d\u521b\u5efa --> url = ");
            object22.append((String)object);
            object = object22.toString();
            ((b)object3).g((String)object);
            return;
        }
        b = object;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 36;
        if (n9 >= n10) {
            object3 = com.transsion.lib_web.cache.b.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("preload() --> API 36+\uff0c\u8df3\u8fc7 WebView \u9884\u521b\u5efa --> url = ");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            ((b)object3).g((String)object);
            return;
        }
        object3 = c;
        if (object3 == null) {
            object3 = ((Context)Utils.a()).getApplicationContext();
            object2 = "getApplicationContext(...)";
            Intrinsics.g(object3, (String)object2);
            object3 = this.a((Context)object3);
            if (object3 == null) {
                object3 = com.transsion.lib_web.cache.b.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("preload() --> \u8bbe\u5907\u7f3a\u5c11 WebView \u5b9e\u73b0\uff0c\u8df3\u8fc7\u9884\u52a0\u8f7d --> url = ");
                ((StringBuilder)object2).append((String)object);
                object = ((StringBuilder)object2).toString();
                ((b)object3).g((String)object);
                return;
            }
            c = object3;
            object3 = com.transsion.lib_web.cache.b.a;
            object2 = "preloadInternal() --> \u4e0d\u5b58\u5728\u521b\u5efa\u65b0\u7684\u5bf9\u8c61";
            ((b)object3).g((String)object2);
        }
        if ((object3 = c) != null) {
            long l8 = System.currentTimeMillis();
            object2 = String.valueOf(l8);
            int n11 = -1001;
            ((View)object3).setTag(n11, object2);
            ((WebView)object3).stopLoading();
            ((WebView)object3).clearHistory();
            n10 = 1;
            ((WebView)object3).clearCache(n10 != 0);
            ((WebView)object3).loadUrl("about:blank");
            ((WebView)object3).loadUrl((String)object);
            object2 = com.transsion.lib_web.cache.b.a;
            CharSequence charSequence = new StringBuilder();
            String string2 = "preloadInternal() --> \u521b\u5efa\u65b0\u5bf9\u8c61\u52a0\u5165\u7f13\u5b58\u6c60 --> \u9884\u52a0\u8f7d\u57cb\u70b9 --> url = ";
            charSequence.append(string2);
            charSequence.append((String)object);
            charSequence = charSequence.toString();
            ((b)object2).g((String)charSequence);
            charSequence = "preload";
            ((b)object2).h((String)object, (String)charSequence);
            object = Boolean.TRUE;
            ((View)object3).setTag(n11, object);
        }
    }
}

