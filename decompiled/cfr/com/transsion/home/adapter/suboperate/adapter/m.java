/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter$a;
import com.transsion.home.bean.BannerData;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ SubHorizontalViewPagerAdapter$a a;
    public final /* synthetic */ BannerData b;
    public final /* synthetic */ SubHorizontalViewPagerAdapter c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;

    public /* synthetic */ m(SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a, BannerData bannerData, SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter, Context context, int n8) {
        this.a = subHorizontalViewPagerAdapter$a;
        this.b = bannerData;
        this.c = subHorizontalViewPagerAdapter;
        this.d = context;
        this.e = n8;
    }

    public final void onClick(View view) {
        SubHorizontalViewPagerAdapter$a subHorizontalViewPagerAdapter$a = this.a;
        BannerData bannerData = this.b;
        SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter = this.c;
        Context context = this.d;
        int n8 = this.e;
        SubHorizontalViewPagerAdapter.h(subHorizontalViewPagerAdapter$a, bannerData, subHorizontalViewPagerAdapter, context, n8, view);
    }
}

