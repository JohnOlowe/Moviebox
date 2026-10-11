/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.view.View;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.ui.adapter.provider.j;
import kotlin.jvm.functions.Function3;

public final class h
implements Function3 {
    public final /* synthetic */ j a;

    public /* synthetic */ h(j j8) {
        this.a = j8;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        j j8 = this.a;
        object = (View)object;
        int n8 = (Integer)object2;
        object3 = (BannerData)object3;
        return j.z(j8, (View)object, n8, (BannerData)object3);
    }
}

