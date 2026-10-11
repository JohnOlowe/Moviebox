/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web.cct;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.MBAd;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import oi.a;

public final class CCTWebviewActivity
extends AppCompatActivity {
    protected void onCreate(Bundle object) {
        WebViewClient webViewClient;
        boolean bl;
        Object object2;
        Object object3;
        super.onCreate((Bundle)object);
        object = MBAd.a;
        boolean n8 = ((MBAd)object).g();
        if (n8) {
            object3 = a.a;
            int n9 = 6;
            object2 = "CCTWebviewActivity --> openH5InCustomTab() --> \u964d\u7ea7\u5904\u7406";
            bl = false;
            webViewClient = null;
            a.e((a)object3, (String)object2, 0, false, n9, null);
        }
        int n10 = R$layout.activity_cct_webview_layout;
        this.setContentView(n10);
        object = this.getIntent();
        object3 = null;
        if (object != null) {
            object2 = "extra.url";
            object = ((Intent)object).getStringExtra((String)object2);
        } else {
            boolean bl2 = false;
            object = null;
        }
        int n11 = R$id.webview;
        object2 = (WebView)this.findViewById(n11);
        if (object2 != null) {
            webViewClient = new WebViewClient();
            ((WebView)object2).setWebViewClient(webViewClient);
        }
        if (object2 != null) {
            object3 = ((WebView)object2).getSettings();
        }
        if (object3 != null) {
            bl = true;
            ((WebSettings)object3).setJavaScriptEnabled(bl);
        }
        if (object2 != null) {
            if (object == null) {
                object = "";
            }
            ((WebView)object2).loadUrl((String)object);
        }
    }
}

