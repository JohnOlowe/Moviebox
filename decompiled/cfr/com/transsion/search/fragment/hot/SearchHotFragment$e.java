/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.hot;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.search.bean.HotRankItem;
import com.transsion.search.bean.HotSubjectEntity;
import com.transsion.search.fragment.hot.SearchHotFragment;
import com.transsion.search.fragment.hot.SearchRankPagerFragment;

public final class SearchHotFragment$e
extends FragmentStateAdapter {
    final /* synthetic */ SearchHotFragment a;

    SearchHotFragment$e(SearchHotFragment searchHotFragment) {
        this.a = searchHotFragment;
        super(searchHotFragment);
    }

    public Fragment createFragment(int n8) {
        Object object = SearchHotFragment.access$getMHotSubjectEntity$p(this.a);
        object = object != null && (object = ((HotSubjectEntity)object).getHot()) != null ? (HotRankItem)object.get(n8) : null;
        if (object != null) {
            ((HotRankItem)object).setIndex(n8);
        }
        return SearchRankPagerFragment.c.a((HotRankItem)object);
    }

    public int getItemCount() {
        int n8;
        Object object = SearchHotFragment.access$getMHotSubjectEntity$p(this.a);
        if (object != null && (object = ((HotSubjectEntity)object).getHot()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }
}

