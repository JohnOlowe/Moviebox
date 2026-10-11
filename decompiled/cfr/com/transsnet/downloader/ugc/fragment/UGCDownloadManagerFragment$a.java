/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.fragment;

import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.viewpager2.widget.ViewPager2;
import com.transsnet.downloader.ugc.fragment.UGCDownloadManagerFragment;
import com.transsnet.downloader.ugc.fragment.k;
import com.transsnet.downloader.ugc.widget.UGCDownloadMainTabTitleView;
import ik.a;
import j00.c;
import j00.d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.indicators.LinePagerIndicator;

public final class UGCDownloadManagerFragment$a
extends a {
    private final ViewPager2 b;
    private final List c;
    final /* synthetic */ UGCDownloadManagerFragment d;

    public UGCDownloadManagerFragment$a(UGCDownloadManagerFragment uGCDownloadManagerFragment, ViewPager2 viewPager2, List list2) {
        Intrinsics.h(list2, "tabList");
        this.d = uGCDownloadManagerFragment;
        this.b = viewPager2;
        this.c = list2;
    }

    public static /* synthetic */ void i(UGCDownloadManagerFragment$a uGCDownloadManagerFragment$a, int n8, View view) {
        UGCDownloadManagerFragment$a.j(uGCDownloadManagerFragment$a, n8, view);
    }

    private static final void j(UGCDownloadManagerFragment$a object, int n8, View view) {
        object = ((UGCDownloadManagerFragment$a)object).b;
        if (object != null) {
            boolean bl = true;
            ((ViewPager2)object).setCurrentItem(n8, bl);
        }
    }

    public int a() {
        return this.c.size();
    }

    public c b(Context object) {
        Integer[] integerArray;
        int n8 = 2;
        Intrinsics.h(object, "context");
        Integer[] integerArray2 = this.c;
        int n9 = integerArray2.size();
        int n10 = 1;
        if (n9 == n10) {
            integerArray = new LinePagerIndicator((Context)object);
            object = 0;
            integerArray2 = new Integer[n10];
            integerArray2[0] = object;
            integerArray.setColors(integerArray2);
        } else {
            integerArray2 = new LinePagerIndicator((Context)object);
            integerArray2.setMode(n8);
            float f9 = dk.a.b(n8);
            integerArray2.setLineHeight(f9);
            f9 = dk.a.b(97);
            integerArray2.setLineWidth(f9);
            object = new AccelerateInterpolator();
            integerArray2.setStartInterpolator((Interpolator)object);
            float f10 = 2.0f;
            object = new DecelerateInterpolator(f10);
            integerArray2.setEndInterpolator((Interpolator)object);
            int n11 = -1;
            f9 = 0.0f / 0.0f;
            Integer n12 = n11;
            Integer n13 = n11;
            object = n11;
            int n14 = 3;
            Integer[] integerArray3 = new Integer[n14];
            integerArray3[0] = n12;
            integerArray3[n10] = n13;
            integerArray3[n8] = object;
            integerArray2.setColors(integerArray3);
            integerArray = integerArray2;
        }
        return integerArray;
    }

    public d c(Context object, int n8) {
        Intrinsics.h(object, "context");
        UGCDownloadMainTabTitleView uGCDownloadMainTabTitleView = new UGCDownloadMainTabTitleView((Context)object);
        object = (CharSequence)this.c.get(n8);
        uGCDownloadMainTabTitleView.setText((CharSequence)object);
        object = new k(this, n8);
        uGCDownloadMainTabTitleView.setOnClickListener((View.OnClickListener)object);
        return uGCDownloadMainTabTitleView;
    }

    public final void k(List collection) {
        Intrinsics.h(collection, "newTabs");
        this.c.clear();
        List list2 = this.c;
        collection = collection;
        list2.addAll(collection);
        this.e();
    }
}

