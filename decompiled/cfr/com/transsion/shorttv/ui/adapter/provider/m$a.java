/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.shorttv.ui.adapter.provider.m;

public final class m$a
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ m a;
    final /* synthetic */ View b;

    m$a(m m8, View view) {
        this.a = m8;
        this.b = view;
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        m m8 = this.a;
        View view = this.b;
        int n10 = m.B(m8);
        m.E(m8, view, n8, n10, f9);
    }

    public void onPageSelected(int n8) {
        Object object = m.C(this.a);
        boolean bl = ((Fragment)object).isResumed();
        if (bl) {
            m.D(this.a);
            object = this.a;
            long l8 = System.currentTimeMillis();
            m.F((m)object, l8);
        }
        m.G(this.a, n8);
    }
}

