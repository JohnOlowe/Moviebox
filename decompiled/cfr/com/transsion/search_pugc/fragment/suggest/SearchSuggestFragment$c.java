/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.suggest;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment;
import com.transsion.search_pugc.g;
import java.util.List;
import kh.a$b;
import kotlin.collections.CollectionsKt;

public final class SearchSuggestFragment$c
implements a$b {
    final /* synthetic */ SearchSuggestFragment a;

    SearchSuggestFragment$c(SearchSuggestFragment searchSuggestFragment) {
        this.a = searchSuggestFragment;
    }

    public int a() {
        int n8;
        Object object = SearchSuggestFragment.e0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public void onItemViewVisible(boolean bl, int n8) {
        Object object = SearchSuggestFragment.e0(this.a);
        object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null ? (SearchSuggestItem)CollectionsKt.l0((List)object, n8) : null;
        g g9 = SearchSuggestFragment.h0(this.a);
        Integer n9 = n8;
        String string2 = SearchSuggestFragment.f0(this.a);
        String string3 = SearchSuggestFragment.g0(this.a);
        g9.A((SearchSuggestItem)object, n9, string2, string3);
    }
}

