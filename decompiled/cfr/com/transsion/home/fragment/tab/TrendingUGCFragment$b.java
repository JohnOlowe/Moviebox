/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class TrendingUGCFragment$b
extends RecyclerView$r {
    final /* synthetic */ TrendingUGCFragment a;

    TrendingUGCFragment$b(TrendingUGCFragment trendingUGCFragment) {
        this.a = trendingUGCFragment;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        float f9;
        Intrinsics.h(object, "recyclerView");
        TrendingUGCFragment trendingUGCFragment = this.a;
        n8 = TrendingUGCFragment.N0(trendingUGCFragment) ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        int n10 = ((RecyclerView)object).computeVerticalScrollOffset();
        trendingUGCFragment = this.a;
        float f10 = n10;
        float f11 = 1.0f;
        f10 *= f11;
        int n11 = TrendingUGCFragment.J0(trendingUGCFragment);
        float f12 = n11;
        f10 = RangesKt.h(f10 / f12, f11);
        TrendingUGCFragment.R0(trendingUGCFragment, f10);
        object = this.a;
        n10 = ((BaseHomeSubFragment)object).k0() ? 1 : 0;
        n8 = 0x3F333333;
        float f13 = 0.7f;
        if (n10 == 0 && (n10 = (int)((f9 = (f10 = TrendingUGCFragment.I0((TrendingUGCFragment)(object = this.a))) - f13) == 0.0f ? 0 : (f9 < 0.0f ? -1 : 1))) < 0) {
            object = this.a;
            n8 = 1;
            f13 = Float.MIN_VALUE;
            ((BaseHomeSubFragment)object).b0(n8 != 0);
        } else {
            float f14;
            object = this.a;
            n10 = ((BaseHomeSubFragment)object).k0() ? 1 : 0;
            if (n10 != 0 && (n10 = (int)((f14 = (f10 = TrendingUGCFragment.I0((TrendingUGCFragment)(object = this.a))) - f13) == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1))) >= 0) {
                object = this.a;
                n8 = 0;
                f13 = 0.0f;
                trendingUGCFragment = null;
                ((BaseHomeSubFragment)object).b0(false);
            }
        }
    }
}

