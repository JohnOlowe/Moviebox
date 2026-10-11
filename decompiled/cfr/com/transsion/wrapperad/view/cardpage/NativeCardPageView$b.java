/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;

public final class NativeCardPageView$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ NativeCardPageView a;

    NativeCardPageView$b(NativeCardPageView nativeCardPageView) {
        this.a = nativeCardPageView;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        NativeCardPageView.access$pageScrollStateChanged(this.a, n8);
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        NativeCardPageView.access$pageScrolled(this.a, n8, f9, n9);
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        NativeCardPageView.access$pageSelected(this.a, n8);
    }
}

