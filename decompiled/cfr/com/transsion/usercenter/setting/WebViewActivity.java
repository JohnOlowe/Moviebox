/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.usercenter.setting.WebViewActivity$a;
import com.transsion.usercenter.setting.WebViewActivity$b;
import com.transsion.usercenter.setting.WebViewActivity$c;
import com.transsion.usercenter.setting.c0;
import fw.d1;
import gm.n;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class WebViewActivity
extends BaseActivity {
    public static final WebViewActivity$a c;
    private WebView a;
    private String b = "";

    static {
        WebViewActivity$a webViewActivity$a;
        c = webViewActivity$a = new WebViewActivity$a(null);
    }

    public static /* synthetic */ void e0(WebViewActivity webViewActivity, View view) {
        WebViewActivity.j0(webViewActivity, view);
    }

    public static final /* synthetic */ WebView f0(WebViewActivity webViewActivity) {
        return webViewActivity.a;
    }

    public static final /* synthetic */ void g0(WebViewActivity webViewActivity, WebView webView) {
        webViewActivity.a = webView;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void h0() {
        boolean bl;
        Object object;
        Object object2;
        Object object3;
        block9: {
            Throwable throwable2;
            block8: {
                object3 = this.a;
                if (object3 == null) {
                    return;
                }
                object2 = null;
                this.a = null;
                object = n.a;
                bl = ((n)object).f((WebView)object3);
                if (bl) {
                    return;
                }
                try {
                    object = Result.Companion;
                    object = ((View)object3).getParent();
                }
                catch (Throwable throwable2) {
                    break block8;
                }
                boolean bl2 = object instanceof ViewGroup;
                if (bl2) {
                    object2 = object;
                    object2 = (ViewGroup)object;
                }
                if (object2 != null) {
                    ((ViewGroup)object2).removeView((View)object3);
                }
                ((WebView)object3).stopLoading();
                object2 = ((WebView)object3).getSettings();
                bl = false;
                object = null;
                ((WebSettings)object2).setJavaScriptEnabled(false);
                ((WebView)object3).clearHistory();
                ((ViewGroup)object3).removeAllViews();
                ((WebView)object3).destroy();
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block9;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 != null) {
            object2 = lg.a.a;
            object3 = ((Throwable)object3).getMessage();
            object = new StringBuilder();
            ((StringBuilder)object).append("destroy WebView failed: ");
            ((StringBuilder)object).append((String)object3);
            object3 = ((StringBuilder)object).toString();
            bl = true;
            String string2 = "WebViewActivity";
            ((a$a)object2).i(string2, (String)object3, bl);
        }
    }

    private final void initData() {
        Object object = this.getIntent();
        String string2 = "url";
        if ((object = ((Intent)object).getStringExtra(string2)) == null) {
            object = "";
        }
        this.b = object;
        this.a = object = new WebView(this);
        ((d1)this.getMViewBinding()).c.addView((View)object);
        object = ((WebView)object).getSettings();
        Intrinsics.g(object, "getSettings(...)");
        boolean bl = true;
        ((WebSettings)object).setJavaScriptEnabled(bl);
        ((WebSettings)object).setJavaScriptCanOpenWindowsAutomatically(bl);
        ((WebSettings)object).setUseWideViewPort(bl);
        ((WebSettings)object).setLoadWithOverviewMode(bl);
        ((WebSettings)object).setSupportZoom(bl);
        ((WebSettings)object).setBuiltInZoomControls(bl);
        ((WebSettings)object).setDisplayZoomControls(false);
        WebSettings.LayoutAlgorithm layoutAlgorithm = WebSettings.LayoutAlgorithm.SINGLE_COLUMN;
        ((WebSettings)object).setLayoutAlgorithm(layoutAlgorithm);
        ((WebSettings)object).supportMultipleWindows();
        ((WebSettings)object).setAllowFileAccess(bl);
        ((WebSettings)object).setNeedInitialFocus(bl);
        ((WebSettings)object).setLoadsImagesAutomatically(bl);
        ((WebSettings)object).setDefaultTextEncodingName("utf-8");
        ((WebSettings)object).setLayoutAlgorithm(layoutAlgorithm);
        ((WebSettings)object).setDomStorageEnabled(bl);
        this.k0();
        this.l0();
        this.m0();
    }

    private final void initView() {
        Object object = (d1)this.getMViewBinding();
        if (object != null && (object = ((d1)object).b) != null) {
            c0 c02 = new c0(this);
            ((View)object).setOnClickListener(c02);
        }
    }

    private static final void j0(WebViewActivity webViewActivity, View view) {
        webViewActivity.finish();
    }

    private final void k0() {
        WebView webView = this.a;
        if (webView != null) {
            WebViewActivity$b webViewActivity$b = new WebViewActivity$b(this);
            webView.setWebChromeClient(webViewActivity$b);
        }
    }

    private final void l0() {
        WebView webView = this.a;
        if (webView != null) {
            WebViewActivity$c webViewActivity$c = new WebViewActivity$c(this);
            webView.setWebViewClient(webViewActivity$c);
        }
    }

    private final void m0() {
        Object object = this.b;
        int n8 = object.length();
        if (n8 > 0 && (object = this.a) != null) {
            String string2 = this.b;
            ((WebView)object).loadUrl(string2);
        }
    }

    public d1 i0() {
        d1 d12 = d1.c(this.getLayoutInflater());
        Intrinsics.g(d12, "inflate(...)");
        return d12;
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

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
        this.initData();
    }

    protected void onDestroy() {
        this.h0();
        super.onDestroy();
    }
}

