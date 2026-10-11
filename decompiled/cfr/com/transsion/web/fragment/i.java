/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;

public final class i
implements Runnable {
    public final /* synthetic */ WebFragmentV2 a;
    public final /* synthetic */ String b;

    public /* synthetic */ i(WebFragmentV2 webFragmentV2, String string2) {
        this.a = webFragmentV2;
        this.b = string2;
    }

    public final void run() {
        WebFragmentV2 webFragmentV2 = this.a;
        String string2 = this.b;
        WebFragmentV2$addJsInterface$2$1.w(webFragmentV2, string2);
    }
}

