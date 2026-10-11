/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import com.transsion.search.viewmodel.SearchViewModel;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;
import kotlin.jvm.internal.Intrinsics;
import rq.h;

public final class SearchResultTabFragment$d
extends RecyclerView$r {
    final /* synthetic */ SearchResultTabFragment a;

    SearchResultTabFragment$d(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onScrollStateChanged(RecyclerView object, int n8) {
        Object object2 = "recyclerView";
        Intrinsics.h(object, (String)object2);
        if (n8 == 0) {
            object = this.a;
            long l8 = System.currentTimeMillis();
            SearchResultTabFragment.q0((SearchResultTabFragment)object, l8);
            return;
        }
        int n9 = 1;
        if (n8 != n9) {
            return;
        }
        object = (h)this.a.getMViewBinding();
        if (object != null && (object = ((h)object).b) != null) {
            object = ((RecyclerView)object).getLayoutManager();
        } else {
            n9 = 0;
            object = null;
        }
        n8 = object instanceof LinearLayoutManager;
        if (n8 != 0) {
            object = (LinearLayoutManager)object;
            n9 = ((LinearLayoutManager)object).findLastVisibleItemPosition();
        } else {
            n9 = -1;
        }
        int n10 = n9;
        object2 = d.a;
        String string2 = SearchResultTabFragment.k0(this.a);
        String string3 = SearchResultTabFragment.l0(this.a);
        long l9 = System.currentTimeMillis();
        SearchResultTabFragment searchResultTabFragment = this.a;
        long l10 = SearchResultTabFragment.m0(searchResultTabFragment);
        l10 = l9 - l10;
        object = SearchResultTabFragment.p0(this.a);
        if (object == null || (object = ((SearchViewModel)object).s()) == null) {
            object = "mb_sug";
        }
        ((d$a)object2).p(string2, string3, l10, n10, (String)object);
    }
}

