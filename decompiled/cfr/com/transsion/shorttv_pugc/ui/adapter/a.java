/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.view.View;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ BannerData a;
    public final /* synthetic */ ShortTVBannerAdapter b;
    public final /* synthetic */ int c;

    public /* synthetic */ a(BannerData bannerData, ShortTVBannerAdapter shortTVBannerAdapter, int n8) {
        this.a = bannerData;
        this.b = shortTVBannerAdapter;
        this.c = n8;
    }

    public final void onClick(View view) {
        BannerData bannerData = this.a;
        ShortTVBannerAdapter shortTVBannerAdapter = this.b;
        int n8 = this.c;
        ShortTVBannerAdapter.g(bannerData, shortTVBannerAdapter, n8, view);
    }
}

