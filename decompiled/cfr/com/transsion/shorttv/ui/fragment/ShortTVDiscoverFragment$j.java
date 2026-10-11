/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;

public final class ShortTVDiscoverFragment$j
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ ShortTVDiscoverFragment a;

    ShortTVDiscoverFragment$j(ShortTVDiscoverFragment shortTVDiscoverFragment) {
        this.a = shortTVDiscoverFragment;
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        int n10 = ShortTVDiscoverFragment.z0(shortTVDiscoverFragment);
        ShortTVDiscoverFragment.D0(shortTVDiscoverFragment, n8, n10, f9);
    }

    public void onPageSelected(int n8) {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.a;
        boolean bl = shortTVDiscoverFragment.isResumed();
        if (bl) {
            ShortTVDiscoverFragment.C0(this.a);
            shortTVDiscoverFragment = this.a;
            long l8 = System.currentTimeMillis();
            ShortTVDiscoverFragment.F0(shortTVDiscoverFragment, l8);
        }
        ShortTVDiscoverFragment.G0(this.a, n8);
    }
}

