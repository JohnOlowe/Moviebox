/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.app.Activity;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.usercenter.setting.WebViewActivity;
import gm.j;
import gm.n;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class WebViewActivity$c
extends WebViewClient {
    final /* synthetic */ WebViewActivity a;

    WebViewActivity$c(WebViewActivity webViewActivity) {
        this.a = webViewActivity;
    }

    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail object) {
        String string2;
        boolean bl;
        Intrinsics.h(webView, "view");
        Intrinsics.h(object, "detail");
        Object object2 = WebViewActivity.f0(this.a);
        if (object2 == webView) {
            object2 = this.a;
            bl = false;
            string2 = null;
            WebViewActivity.g0((WebViewActivity)object2, null);
        }
        object2 = lg.a.a;
        bl = j.a((RenderProcessGoneDetail)object);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("renderer gone, didCrash=");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        boolean bl2 = true;
        String string3 = "WebViewActivity";
        ((a$a)object2).i(string3, string2, bl2);
        object2 = n.a;
        string2 = "user_center";
        boolean bl3 = ((n)object2).c(webView, (RenderProcessGoneDetail)object, string2);
        object = this.a;
        boolean bl4 = ((Activity)object).isDestroyed();
        if (!bl4 && !(bl4 = ((Activity)(object = this.a)).isFinishing())) {
            object = this.a;
            ((BaseCommonActivity)object).finish();
        }
        return bl3;
    }
}

