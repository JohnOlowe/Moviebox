/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.fragment;

import com.transsion.web.fragment.WebFragmentV2;
import kotlin.jvm.functions.Function2;

public final class d
implements Function2 {
    public final /* synthetic */ WebFragmentV2 a;

    public /* synthetic */ d(WebFragmentV2 webFragmentV2) {
        this.a = webFragmentV2;
    }

    public final Object invoke(Object object, Object object2) {
        WebFragmentV2 webFragmentV2 = this.a;
        object = (String)object;
        object2 = (String)object2;
        return WebFragmentV2.b1(webFragmentV2, (String)object, (String)object2);
    }
}

