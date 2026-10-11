/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.shorttv_pugc.ui.adapter.provider.j;

public final class j$a
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ j a;
    final /* synthetic */ View b;

    j$a(j j8, View view) {
        this.a = j8;
        this.b = view;
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        j j8 = this.a;
        View view = this.b;
        int n10 = j.B(j8);
        j.E(j8, view, n8, n10, f9);
    }

    public void onPageSelected(int n8) {
        Object object = j.C(this.a);
        boolean bl = ((Fragment)object).isResumed();
        if (bl) {
            j.D(this.a);
            object = this.a;
            long l8 = System.currentTimeMillis();
            j.F((j)object, l8);
        }
        j.G(this.a, n8);
    }
}

