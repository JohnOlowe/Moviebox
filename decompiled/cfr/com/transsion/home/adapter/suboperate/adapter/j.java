/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubBannerViewHolder;
import com.transsion.home.bean.BannerData;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ BannerData a;
    public final /* synthetic */ SubBannerViewHolder b;
    public final /* synthetic */ int c;

    public /* synthetic */ j(BannerData bannerData, SubBannerViewHolder subBannerViewHolder, int n8) {
        this.a = bannerData;
        this.b = subBannerViewHolder;
        this.c = n8;
    }

    public final void onClick(View view) {
        BannerData bannerData = this.a;
        SubBannerViewHolder subBannerViewHolder = this.b;
        int n8 = this.c;
        SubBannerViewHolder.f(bannerData, subBannerViewHolder, n8, view);
    }
}

