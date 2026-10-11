/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.content.b;
import androidx.viewpager2.widget.ViewPager2;
import com.tn.lib.widget.R$color;
import com.transsnet.downloader.ugc.fragment.UGCMyDownloadsFragment;
import com.transsnet.downloader.ugc.fragment.o0;
import com.transsnet.downloader.widget.UGCMyDownloadsTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class UGCMyDownloadsFragment$b
extends a {
    private final ViewPager2 b;
    private final List c;
    final /* synthetic */ UGCMyDownloadsFragment d;

    public UGCMyDownloadsFragment$b(UGCMyDownloadsFragment uGCMyDownloadsFragment, ViewPager2 viewPager2, List list2) {
        Intrinsics.h(list2, "tabList");
        this.d = uGCMyDownloadsFragment;
        this.b = viewPager2;
        this.c = list2;
    }

    public static /* synthetic */ void i(UGCMyDownloadsFragment$b uGCMyDownloadsFragment$b, int n8, View view) {
        UGCMyDownloadsFragment$b.j(uGCMyDownloadsFragment$b, n8, view);
    }

    private static final void j(UGCMyDownloadsFragment$b object, int n8, View view) {
        object = ((UGCMyDownloadsFragment$b)object).b;
        if (object != null) {
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }

    public int a() {
        return this.c.size();
    }

    public c b(Context object) {
        Intrinsics.h(object, "context");
        LinePagerIndicator linePagerIndicator = new LinePagerIndicator((Context)object);
        int n8 = 2;
        linePagerIndicator.setMode(n8);
        float f9 = dk.a.b(n8);
        linePagerIndicator.setLineHeight(f9);
        f9 = dk.a.b(98);
        linePagerIndicator.setLineWidth(f9);
        Object object2 = new AccelerateInterpolator();
        linePagerIndicator.setStartInterpolator((Interpolator)object2);
        object2 = new DecelerateInterpolator(2.0f);
        linePagerIndicator.setEndInterpolator((Interpolator)object2);
        int n9 = R$color.text_01;
        object2 = androidx.core.content.b.getColor((Context)object, n9);
        int n10 = R$color.text_01;
        Integer n11 = androidx.core.content.b.getColor((Context)object, n10);
        int n12 = R$color.text_01;
        object = androidx.core.content.b.getColor((Context)object, n12);
        Integer[] integerArray = new Integer[3];
        integerArray[0] = object2;
        integerArray[1] = n11;
        integerArray[n8] = object;
        linePagerIndicator.setColors(integerArray);
        return linePagerIndicator;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        UGCMyDownloadsTabTitleView uGCMyDownloadsTabTitleView = new UGCMyDownloadsTabTitleView((Context)object);
        object = (CharSequence)this.c.get(n8);
        uGCMyDownloadsTabTitleView.setText((CharSequence)object);
        object = new o0(this, n8);
        uGCMyDownloadsTabTitleView.setOnClickListener((View.OnClickListener)object);
        return uGCMyDownloadsTabTitleView;
    }
}

