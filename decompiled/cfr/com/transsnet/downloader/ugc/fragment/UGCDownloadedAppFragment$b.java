/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.transsnet.downloader.ugc.fragment.t;
import com.transsnet.downloader.widget.UGCSecondTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class UGCDownloadedAppFragment$b
extends a {
    private final ViewPager2 b;
    private final List c;

    public UGCDownloadedAppFragment$b(ViewPager2 viewPager2, List list2) {
        Intrinsics.h(list2, "tabList");
        this.b = viewPager2;
        this.c = list2;
    }

    public static /* synthetic */ void i(UGCDownloadedAppFragment$b uGCDownloadedAppFragment$b, int n8, View view) {
        UGCDownloadedAppFragment$b.j(uGCDownloadedAppFragment$b, n8, view);
    }

    private static final void j(UGCDownloadedAppFragment$b object, int n8, View view) {
        object = ((UGCDownloadedAppFragment$b)object).b;
        if (object != null) {
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }

    public int a() {
        return this.c.size();
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator(context);
        Integer n8 = 0;
        Integer[] integerArray = new Integer[]{n8, n8, n8};
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        UGCSecondTabTitleView uGCSecondTabTitleView = new UGCSecondTabTitleView((Context)object);
        object = (String)this.c.get(n8);
        uGCSecondTabTitleView.setTitle((String)object);
        object = new t(this, n8);
        uGCSecondTabTitleView.setOnClickListener((View.OnClickListener)object);
        return uGCSecondTabTitleView;
    }

    public LinearLayout.LayoutParams h(Context object, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        object = new LinearLayout.LayoutParams(-2, -1);
        int n9 = dk.a.b(4);
        int n10 = 0;
        if (n8 == 0) {
            n10 = n9 * 3;
            n9 = 0;
            string2 = null;
        } else {
            List list2 = this.c;
            int n11 = list2.size() + -1;
            if (n8 == n11) {
                n9 *= 3;
            } else {
                n9 = 0;
                string2 = null;
            }
        }
        ((ViewGroup.MarginLayoutParams)object).setMarginStart(n10);
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n9);
        return object;
    }
}

