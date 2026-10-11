/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.content.Context;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import com.transsion.search_pugc.g;
import com.transsion.search_pugc.g$b;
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
        SearchTab searchTab;
        this.a.onPageSelected(n8);
        Object object = g.h;
        Object object2 = this.b.getContext();
        object = ((g$b)object).a((Context)object2);
        object2 = SearchResultFragment.i0(this.b);
        Object object3 = SearchResultFragment.k0(this.b);
        String string2 = null;
        if (object3 != null) {
            object3 = ((UGCSearchResultData)object3).getTabs();
            searchTab = (SearchTab)object3.get(n8);
        } else {
            n8 = 0;
            searchTab = null;
        }
        object3 = SearchResultFragment.k0(this.b);
        if (object3 != null) {
            string2 = ((UGCSearchResultData)object3).getOps();
        }
        ((g)object).C((String)object2, searchTab, string2);
    }
}

