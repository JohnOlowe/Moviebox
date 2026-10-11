/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment$a;

public final class SearchResultFragment$e
extends FragmentStateAdapter {
    final /* synthetic */ SearchResultFragment a;

    SearchResultFragment$e(SearchResultFragment searchResultFragment) {
        this.a = searchResultFragment;
        super(searchResultFragment);
    }

    /*
     * Enabled aggressive block sorting
     */
    public Fragment createFragment(int n8) {
        SearchTab searchTab;
        Object object = SearchResultFragment.k0(this.a);
        if (object != null && (object = ((UGCSearchResultData)object).getTabs()) != null) {
            object = (SearchTab)object.get(n8);
        }
        if ((object = SearchResultFragment.k0(this.a)) != null && (object = ((UGCSearchResultData)object).getTabs()) != null) {
            searchTab = (SearchTab)object.get(n8);
        } else {
            n8 = 0;
            searchTab = null;
        }
        SearchTab searchTab2 = searchTab;
        object = SearchResultTabFragment.n;
        String string2 = SearchResultFragment.i0(this.a);
        String string3 = SearchResultFragment.j0(this.a);
        String string4 = SearchResultFragment.f0(this.a);
        return ((SearchResultTabFragment$a)object).a(string2, null, searchTab2, string3, string4);
    }

    public int getItemCount() {
        int n8;
        Object object = SearchResultFragment.k0(this.a);
        if (object != null && (object = ((UGCSearchResultData)object).getTabs()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }
}

