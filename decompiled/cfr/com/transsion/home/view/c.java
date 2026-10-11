/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.view;

import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.view.CustomTabAdView;
import kotlin.jvm.functions.Function3;

public final class c
implements Function3 {
    public final /* synthetic */ CustomTabAdView a;
    public final /* synthetic */ AppCompatImageView b;
    public final /* synthetic */ HomeTabItem c;

    public /* synthetic */ c(CustomTabAdView customTabAdView, AppCompatImageView appCompatImageView, HomeTabItem homeTabItem) {
        this.a = customTabAdView;
        this.b = appCompatImageView;
        this.c = homeTabItem;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        CustomTabAdView customTabAdView = this.a;
        AppCompatImageView appCompatImageView = this.b;
        HomeTabItem homeTabItem = this.c;
        boolean bl = (Boolean)object;
        boolean bl2 = (Boolean)object2;
        long l8 = (Long)object3;
        return CustomTabAdView.c(customTabAdView, appCompatImageView, homeTabItem, bl, bl2, l8);
    }
}

