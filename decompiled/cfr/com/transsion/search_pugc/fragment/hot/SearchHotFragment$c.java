/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.transsion.baseui.util.f;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rq.n;

public final class SearchHotFragment$c
extends f {
    final /* synthetic */ SearchHotFragment e;
    final /* synthetic */ int f;

    SearchHotFragment$c(SearchHotFragment searchHotFragment, int n8) {
        this.e = searchHotFragment;
        this.f = n8;
    }

    public void c(View view) {
    }

    public void d(View object) {
        int n8;
        object = (n)this.e.getMViewBinding();
        if (object != null && (object = ((n)object).r) != null) {
            n8 = this.f;
            ((ViewPager2)object).setCurrentItem(n8, false);
        }
        if ((object = (n)this.e.getMViewBinding()) != null && (object = ((n)object).o) != null) {
            n8 = this.f;
            ((MagicIndicator)object).onPageScrolled(n8, 0.0f, 0);
        }
    }
}

