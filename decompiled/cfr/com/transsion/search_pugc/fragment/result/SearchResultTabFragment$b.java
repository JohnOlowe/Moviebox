/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.SecondTab;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment;
import com.transsion.search_pugc.g;
import sj.a;

public final class SearchResultTabFragment$b
implements a {
    final /* synthetic */ SearchResultTabFragment a;

    SearchResultTabFragment$b(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    public void a(int n8, long l8, View object) {
        int n9;
        object = SearchResultTabFragment.k0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n8 >= n9) {
            return;
        }
        object = SearchResultTabFragment.k0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            Object object2 = object = object.get(n8);
            object2 = (SearchResultItem)object;
            if (object2 != null) {
                g g9 = SearchResultTabFragment.l0(this.a);
                String string2 = SearchResultTabFragment.j0(this.a);
                SearchTab searchTab = SearchResultTabFragment.n0(this.a);
                object = SearchResultTabFragment.m0(this.a);
                SecondTab secondTab = ((ar.a)object).a();
                g9.v((SearchResultItem)object2, n8, l8, string2, searchTab, secondTab);
            }
        }
    }
}

