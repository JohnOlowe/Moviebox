/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.hisavana.mediation.ad.TMediaView;
import com.transsion.postdetail.ad.BaseVideoAdHelper;

public final class o
implements Runnable {
    public final /* synthetic */ TMediaView a;
    public final /* synthetic */ BaseVideoAdHelper b;

    public /* synthetic */ o(TMediaView tMediaView, BaseVideoAdHelper baseVideoAdHelper) {
        this.a = tMediaView;
        this.b = baseVideoAdHelper;
    }

    public final void run() {
        TMediaView tMediaView = this.a;
        BaseVideoAdHelper baseVideoAdHelper = this.b;
        BaseVideoAdHelper.c(tMediaView, baseVideoAdHelper);
    }
}

