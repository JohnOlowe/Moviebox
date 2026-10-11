/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.home.fragment.home.HomeSearchViewManager;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class HomeSearchViewManager$a$a
extends f {
    final /* synthetic */ HomeSearchViewManager e;
    final /* synthetic */ int f;

    HomeSearchViewManager$a$a(HomeSearchViewManager homeSearchViewManager, int n8) {
        this.e = homeSearchViewManager;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View view) {
        view = HomeSearchViewManager.k((HomeSearchViewManager)this.e).s;
        int n8 = this.f;
        ((ViewPager2)view).setCurrentItem(n8, false);
        view = HomeSearchViewManager.k((HomeSearchViewManager)this.e).k;
        n8 = this.f;
        ((MagicIndicator)view).onPageScrolled(n8, 0.0f, 0);
    }
}

