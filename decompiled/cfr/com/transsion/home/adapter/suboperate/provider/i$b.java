/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.home.adapter.suboperate.provider.i;

public final class i$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ i a;

    i$b(i i8) {
        this.a = i8;
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        i i8 = this.a;
        n8 = i.E(i8);
        int n9 = -1;
        if (n8 != n9) {
            i i9 = this.a;
            i.I(i9, n8);
        }
    }
}

