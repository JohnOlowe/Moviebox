/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.Image;
import il.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class SubHorizontalBannerProvider$a
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ OperateItem a;
    final /* synthetic */ SubHorizontalBannerProvider b;

    SubHorizontalBannerProvider$a(OperateItem operateItem, SubHorizontalBannerProvider subHorizontalBannerProvider) {
        this.a = operateItem;
        this.b = subHorizontalBannerProvider;
    }

    public void onPageSelected(int n8) {
        Object object;
        int n9;
        Object object2;
        Object object3 = this.a.getBanner();
        if (object3 != null) {
            object3 = ((BannerBean)object3).getAutoPlay();
            object2 = Boolean.TRUE;
            n9 = Intrinsics.c(object3, object2);
        } else {
            n9 = 0;
            object3 = null;
        }
        if (n9 != 0) {
            object3 = SubHorizontalBannerProvider.B(this.b);
            if (object3 != null) {
                object2 = SubHorizontalBannerProvider.E(this.b);
                ((Handler)object3).removeCallbacks((Runnable)object2);
            }
            if ((object3 = SubHorizontalBannerProvider.B(this.b)) != null) {
                object2 = SubHorizontalBannerProvider.E(this.b);
                object = this.b;
                long l8 = SubHorizontalBannerProvider.z((SubHorizontalBannerProvider)object);
                ((Handler)object3).postDelayed((Runnable)object2, l8);
            }
        }
        SubHorizontalBannerProvider.G(this.b, n8);
        object3 = this.a.getBanner();
        n9 = object3 != null && (object3 = ((BannerBean)object3).getBanners()) != null ? object3.size() : 1;
        object3 = this.a.getBanner();
        if (object3 != null && (object3 = ((BannerBean)object3).getBanners()) != null && (object3 = (BannerData)object3.get(n8 %= n9)) != null && (object3 = ((BannerData)object3).getImage()) != null && (object3 = ((Image)object3).getAverageHueLight()) != null) {
            SubHorizontalBannerProvider subHorizontalBannerProvider = this.b;
            int n10 = 4;
            object2 = object3;
            String string2 = StringsKt.Q((String)object3, "#", "#ff", false, n10, null);
            String string3 = "#00";
            object3 = StringsKt.Q((String)object3, "#", string3, false, n10, null);
            int n11 = 4;
            object = null;
            object3 = il.a.c(string2, (String)object3, null, n11, null);
            object2 = SubHorizontalBannerProvider.A(subHorizontalBannerProvider);
            if (object2 == null) {
                object2 = "bgColorView";
                Intrinsics.z((String)object2);
            } else {
                object = object2;
            }
            ((View)object).setBackground((Drawable)object3);
        }
        object3 = this.b;
        object2 = this.a;
        SubHorizontalBannerProvider.F((SubHorizontalBannerProvider)object3, (OperateItem)object2, n8);
    }
}

