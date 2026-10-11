/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.home.activity.MovieFilterActivity;
import gl.c;

public final class MovieFilterActivity$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ MovieFilterActivity a;

    MovieFilterActivity$b(MovieFilterActivity movieFilterActivity) {
        this.a = movieFilterActivity;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        ((c)this.a.getMViewBinding()).b.onPageScrollStateChanged(n8);
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        ((c)this.a.getMViewBinding()).b.onPageScrolled(n8, f9, n9);
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        ((c)this.a.getMViewBinding()).b.onPageSelected(n8);
    }
}

