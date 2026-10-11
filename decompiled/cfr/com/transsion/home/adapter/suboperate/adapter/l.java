/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter;
import com.transsion.home.bean.BannerData;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ BannerData a;
    public final /* synthetic */ SubHorizontalViewPagerAdapter b;
    public final /* synthetic */ int c;

    public /* synthetic */ l(BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, int n8) {
        this.a = bannerData;
        this.b = subHorizontalViewPagerAdapter;
        this.c = n8;
    }

    public final void onClick(View view) {
        BannerData bannerData = this.a;
        SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter = this.b;
        int n8 = this.c;
        SubHorizontalViewPagerAdapter.g(bannerData, subHorizontalViewPagerAdapter, n8, view);
    }
}

