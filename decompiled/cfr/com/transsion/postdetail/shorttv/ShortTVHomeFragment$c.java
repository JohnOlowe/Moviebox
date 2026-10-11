/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;
import so.t;

public final class ShortTVHomeFragment$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ ShortTVHomeFragment a;

    ShortTVHomeFragment$c(ShortTVHomeFragment shortTVHomeFragment) {
        this.a = shortTVHomeFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (t)this.a.getMViewBinding();
        if (object != null && (object = ((t)object).b) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (t)this.a.getMViewBinding();
        if (object != null && (object = ((t)object).b) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = (t)this.a.getMViewBinding();
        if (object != null && (object = ((t)object).b) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        ShortTVHomeFragment.e0(this.a);
        object = this.a;
        boolean bl = true;
        ShortTVHomeFragment.b0((ShortTVHomeFragment)object, bl);
        ShortTVHomeFragment.c0(this.a, bl);
        ShortTVHomeFragment.j0(this.a, n8);
        ShortTVHomeFragment shortTVHomeFragment = this.a;
        boolean bl2 = ShortTVHomeFragment.i0(shortTVHomeFragment);
        shortTVHomeFragment.m0(bl2);
    }
}

