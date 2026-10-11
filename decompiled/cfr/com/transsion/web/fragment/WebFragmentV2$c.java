/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.hisavana.mediation.bridge.MediationJsBridge;
import com.transsion.lib_web.zip.loader.c;

public final class WebFragmentV2$c
implements c {
    final /* synthetic */ MediationJsBridge b;

    WebFragmentV2$c(MediationJsBridge mediationJsBridge) {
        this.b = mediationJsBridge;
    }

    public WebResourceResponse a(WebResourceRequest object) {
        MediationJsBridge mediationJsBridge;
        if (object != null && (object = object.getUrl()) != null && (object = ((Uri)object).toString()) != null && (object = (mediationJsBridge = this.b).shouldInterceptRequest((String)object)) != null) {
            return object;
        }
        return null;
    }
}

