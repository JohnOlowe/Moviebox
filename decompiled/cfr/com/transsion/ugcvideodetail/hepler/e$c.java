/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.ugcvideodetail.hepler.e;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class e$c
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ e a;

    e$c(e e9) {
        this.a = e9;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        MagicIndicator magicIndicator = e.d(this.a);
        if (magicIndicator != null) {
            magicIndicator.onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        MagicIndicator magicIndicator = e.d(this.a);
        if (magicIndicator != null) {
            magicIndicator.onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = e.d(this.a);
        if (object != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
        object = this.a;
        e.k((e)object, n8);
        int n9 = 1;
        if (n8 == n9) {
            e e9 = this.a;
            e.j(e9);
        }
    }
}

