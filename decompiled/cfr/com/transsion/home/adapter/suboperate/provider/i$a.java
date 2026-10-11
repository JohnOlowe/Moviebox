/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.os.Handler;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.home.adapter.suboperate.provider.i;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.OperateItem;
import kotlin.jvm.internal.Intrinsics;

public final class i$a
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ OperateItem a;
    final /* synthetic */ i b;

    i$a(OperateItem operateItem, i i8) {
        this.a = operateItem;
        this.b = i8;
    }

    public void onPageSelected(int n8) {
        int n9;
        int n10;
        Object object;
        Object object2 = this.a.getBanner();
        boolean bl = false;
        if (object2 != null) {
            object2 = ((BannerBean)object2).getAutoPlay();
            object = Boolean.TRUE;
            n10 = Intrinsics.c(object2, object);
        } else {
            n10 = 0;
            object2 = null;
        }
        if (n10 != 0) {
            object2 = i.G(this.b);
            if (object2 != null) {
                object = i.H(this.b);
                ((Handler)object2).removeCallbacks((Runnable)object);
            }
            if ((object2 = i.G(this.b)) != null) {
                object = i.H(this.b);
                i i8 = this.b;
                long l8 = i.D(i8);
                ((Handler)object2).postDelayed((Runnable)object, l8);
            }
        }
        if ((n10 = i.F((i)(object2 = this.b))) != (n9 = -1)) {
            bl = true;
        }
        i.K(this.b, n8);
        i.J(this.b, n8, bl);
    }
}

