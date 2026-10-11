/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.ui.adapter.provider.m;
import kotlin.jvm.functions.Function3;

public final class j
implements Function3 {
    public final /* synthetic */ m a;

    public /* synthetic */ j(m m8) {
        this.a = m8;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        m m8 = this.a;
        object = (View)object;
        int n8 = (Integer)object2;
        object3 = (BannerData)object3;
        return m.z(m8, (View)object, n8, (BannerData)object3);
    }
}

