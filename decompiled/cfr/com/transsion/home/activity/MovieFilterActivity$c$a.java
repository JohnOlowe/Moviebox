/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.home.activity.MovieFilterActivity;
import gl.c;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class MovieFilterActivity$c$a
extends f {
    final /* synthetic */ MovieFilterActivity e;
    final /* synthetic */ int f;

    MovieFilterActivity$c$a(MovieFilterActivity movieFilterActivity, int n8) {
        this.e = movieFilterActivity;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View view) {
        view = ((c)this.e.getMViewBinding()).d;
        int n8 = this.f;
        ((ViewPager2)view).setCurrentItem(n8, false);
        view = ((c)this.e.getMViewBinding()).b;
        n8 = this.f;
        ((MagicIndicator)view).onPageScrolled(n8, 0.0f, 0);
    }
}

