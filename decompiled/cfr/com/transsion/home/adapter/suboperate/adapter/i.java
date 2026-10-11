/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter$SubViewPagerViewHolder;
import com.transsion.home.bean.BannerData;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ BannerData a;
    public final /* synthetic */ SubBannerChildPagerAdapter$SubViewPagerViewHolder b;
    public final /* synthetic */ int c;

    public /* synthetic */ i(BannerData bannerData, SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder, int n8) {
        this.a = bannerData;
        this.b = subBannerChildPagerAdapter$SubViewPagerViewHolder;
        this.c = n8;
    }

    public final Object invoke(Object object) {
        BannerData bannerData = this.a;
        SubBannerChildPagerAdapter$SubViewPagerViewHolder subBannerChildPagerAdapter$SubViewPagerViewHolder = this.b;
        int n8 = this.c;
        object = (View)object;
        return SubBannerChildPagerAdapter$SubViewPagerViewHolder.f(bannerData, subBannerChildPagerAdapter$SubViewPagerViewHolder, n8, (View)object);
    }
}

