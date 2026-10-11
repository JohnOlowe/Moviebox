/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2;
import com.transsion.web.fragment.WebFragmentV2$addJsInterface$2$1;

public final class k
implements Runnable {
    public final /* synthetic */ WebFragmentV2 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ k(WebFragmentV2 webFragmentV2, String string2, String string3) {
        this.a = webFragmentV2;
        this.b = string2;
        this.c = string3;
    }

    public final void run() {
        WebFragmentV2 webFragmentV2 = this.a;
        String string2 = this.b;
        String string3 = this.c;
        WebFragmentV2$addJsInterface$2$1.r(webFragmentV2, string2, string3);
    }
}

