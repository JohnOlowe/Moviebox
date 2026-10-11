/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.hot;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import com.transsion.search_pugc.fragment.hot.SearchRankPagerFragment;
import com.transsion.search_pugc.fragment.hot.SearchRankPagerFragment$a;

public final class SearchHotFragment$e
extends FragmentStateAdapter {
    final /* synthetic */ SearchHotFragment a;

    SearchHotFragment$e(SearchHotFragment searchHotFragment) {
        this.a = searchHotFragment;
        super(searchHotFragment);
    }

    public Fragment createFragment(int n8) {
        SearchRankPagerFragment$a searchRankPagerFragment$a = SearchRankPagerFragment.c;
        HotRank hotRank = (HotRank)SearchHotFragment.access$getRankList$p(this.a).get(n8);
        return searchRankPagerFragment$a.a(hotRank, n8);
    }

    public int getItemCount() {
        return SearchHotFragment.access$getRankList$p(this.a).size();
    }
}

