/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.result.SearchResultFragment;

public final class SearchResultFragment$e
extends FragmentStateAdapter {
    final /* synthetic */ SearchResultFragment a;

    SearchResultFragment$e(SearchResultFragment searchResultFragment) {
        this.a = searchResultFragment;
        super(searchResultFragment);
    }

    public Fragment createFragment(int n8) {
        TabItem tabItem;
        SearchResultFragment searchResultFragment = this.a;
        Object object = SearchResultFragment.j0(searchResultFragment);
        if (object != null && (object = ((SearchResultEntity)object).getTabs()) != null) {
            tabItem = (TabItem)object.get(n8);
        } else {
            n8 = 0;
            tabItem = null;
        }
        return SearchResultFragment.f0(searchResultFragment, tabItem);
    }

    public int getItemCount() {
        int n8;
        Object object = SearchResultFragment.j0(this.a);
        if (object != null && (object = ((SearchResultEntity)object).getTabs()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }
}

