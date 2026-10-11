/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.adapter.operateUGC.adapter.BannerUGCAdapter;
import com.transsion.home.bean.BannerData;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ BannerData a;
    public final /* synthetic */ BannerUGCAdapter b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(BannerData bannerData, BannerUGCAdapter bannerUGCAdapter, int n8) {
        this.a = bannerData;
        this.b = bannerUGCAdapter;
        this.c = n8;
    }

    public final void onClick(View view) {
        BannerData bannerData = this.a;
        BannerUGCAdapter bannerUGCAdapter = this.b;
        int n8 = this.c;
        BannerUGCAdapter.g(bannerData, bannerUGCAdapter, n8, view);
    }
}

