/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.os.Handler;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.tn.lib.view.indicator.BaseIndicator;
import com.transsion.home.adapter.operateUGC.provider.c;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.OperateItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class c$a
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ OperateItem a;
    final /* synthetic */ c b;
    final /* synthetic */ List c;

    c$a(OperateItem operateItem, c c9, List list2) {
        this.a = operateItem;
        this.b = c9;
        this.c = list2;
    }

    public void onPageSelected(int n8) {
        boolean bl;
        Object object;
        Object object2 = this.a.getBanner();
        if (object2 != null) {
            object2 = ((BannerBean)object2).getAutoPlay();
            object = Boolean.TRUE;
            bl = Intrinsics.c(object2, object);
        } else {
            bl = false;
            object2 = null;
        }
        if (bl) {
            object2 = com.transsion.home.adapter.operateUGC.provider.c.C(this.b);
            if (object2 != null) {
                object = com.transsion.home.adapter.operateUGC.provider.c.D(this.b);
                ((Handler)object2).removeCallbacks((Runnable)object);
            }
            if ((object2 = com.transsion.home.adapter.operateUGC.provider.c.C(this.b)) != null) {
                object = com.transsion.home.adapter.operateUGC.provider.c.D(this.b);
                c c9 = this.b;
                long l8 = com.transsion.home.adapter.operateUGC.provider.c.A(c9);
                ((Handler)object2).postDelayed((Runnable)object, l8);
            }
        }
        com.transsion.home.adapter.operateUGC.provider.c.E(this.b, n8);
        object2 = com.transsion.home.adapter.operateUGC.provider.c.B(this.b);
        if (object2 == null) {
            Intrinsics.z("circleIndicator");
            bl = false;
            object2 = null;
        }
        int n9 = this.c.size();
        ((BaseIndicator)object2).onPageSelected(n8 %= n9);
    }
}

