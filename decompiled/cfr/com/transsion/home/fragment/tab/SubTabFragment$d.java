/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.SubTabFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class SubTabFragment$d
extends RecyclerView$r {
    final /* synthetic */ SubTabFragment a;

    SubTabFragment$d(SubTabFragment subTabFragment) {
        this.a = subTabFragment;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        float f9;
        Intrinsics.h(object, "recyclerView");
        SubTabFragment subTabFragment = this.a;
        n8 = SubTabFragment.P0(subTabFragment) ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        int n10 = ((RecyclerView)object).computeVerticalScrollOffset();
        subTabFragment = this.a;
        float f10 = n10;
        float f11 = 1.0f;
        f10 *= f11;
        int n11 = SubTabFragment.Q0(subTabFragment);
        float f12 = n11;
        f10 = RangesKt.h(f10 / f12, f11);
        SubTabFragment.T0(subTabFragment, f10);
        object = this.a;
        n10 = ((BaseHomeSubFragment)object).k0() ? 1 : 0;
        n8 = 0x3F333333;
        float f13 = 0.7f;
        if (n10 == 0 && (n10 = (int)((f9 = (f10 = SubTabFragment.O0((SubTabFragment)(object = this.a))) - f13) == 0.0f ? 0 : (f9 < 0.0f ? -1 : 1))) < 0) {
            object = this.a;
            n8 = 1;
            f13 = Float.MIN_VALUE;
            ((BaseHomeSubFragment)object).b0(n8 != 0);
        } else {
            float f14;
            object = this.a;
            n10 = ((BaseHomeSubFragment)object).k0() ? 1 : 0;
            if (n10 != 0 && (n10 = (int)((f14 = (f10 = SubTabFragment.O0((SubTabFragment)(object = this.a))) - f13) == 0.0f ? 0 : (f14 > 0.0f ? 1 : -1))) >= 0) {
                object = this.a;
                n8 = 0;
                f13 = 0.0f;
                subTabFragment = null;
                ((BaseHomeSubFragment)object).b0(false);
            }
        }
    }
}

