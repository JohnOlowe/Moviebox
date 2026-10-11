/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import com.transsion.search_pugc.fragment.hot.SearchRankPagerFragment;
import net.lucode.hackware.magicindicator.MagicIndicator;
import rq.n;

public final class SearchHotFragment$f
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ SearchHotFragment a;

    SearchHotFragment$f(SearchHotFragment searchHotFragment) {
        this.a = searchHotFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        super.onPageScrollStateChanged(n8);
        Object object = (n)this.a.getMViewBinding();
        if (object != null && (object = ((n)object).o) != null) {
            ((MagicIndicator)object).onPageScrollStateChanged(n8);
        }
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        super.onPageScrolled(n8, f9, n9);
        Object object = (n)this.a.getMViewBinding();
        if (object != null && (object = ((n)object).o) != null) {
            ((MagicIndicator)object).onPageScrolled(n8, f9, n9);
        }
    }

    public void onPageSelected(int n8) {
        super.onPageSelected(n8);
        Object object = this.a.getChildFragmentManager();
        CharSequence charSequence = new StringBuilder();
        String string2 = "f";
        charSequence.append(string2);
        charSequence.append(n8);
        charSequence = charSequence.toString();
        object = ((FragmentManager)object).k0((String)charSequence);
        boolean bl = object instanceof SearchRankPagerFragment;
        if (bl) {
            object = (SearchRankPagerFragment)object;
            ((SearchRankPagerFragment)object).b0();
        }
        if ((object = (n)this.a.getMViewBinding()) != null && (object = ((n)object).o) != null) {
            ((MagicIndicator)object).onPageSelected(n8);
        }
    }
}

