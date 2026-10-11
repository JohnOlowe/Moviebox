/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.result.SearchResultFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;
import net.lucode.hackware.magicindicator.MagicIndicator;

public final class SearchResultFragment$b
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ MagicIndicator a;
    final /* synthetic */ SearchResultFragment b;

    SearchResultFragment$b(MagicIndicator magicIndicator, SearchResultFragment searchResultFragment) {
        this.a = magicIndicator;
        this.b = searchResultFragment;
    }

    public void onPageScrollStateChanged(int n8) {
        this.a.onPageScrollStateChanged(n8);
    }

    public void onPageScrolled(int n8, float f9, int n9) {
        this.a.onPageScrolled(n8, f9, n9);
    }

    public void onPageSelected(int n8) {
        Object object;
        this.a.onPageSelected(n8);
        d$a d$a = d.a;
        String string2 = SearchResultFragment.i0(this.b);
        Object object2 = SearchResultFragment.j0(this.b);
        if (object2 != null && (object2 = ((SearchResultEntity)object2).getTabs()) != null && (object = (TabItem)object2.get(n8)) != null) {
            object = ((TabItem)object).getTabId();
        } else {
            n8 = 0;
            object = null;
        }
        object2 = SearchResultFragment.k0(this.b);
        if (object2 == null || (object2 = ((SearchViewModel)object2).s()) == null) {
            object2 = "mb_sug";
        }
        d$a.x(string2, (String)object, (String)object2);
    }
}

