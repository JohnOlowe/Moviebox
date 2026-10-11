/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.suggest;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.bean.SuggestEntity;
import com.transsion.search.fragment.suggest.SearchSuggestFragment;
import com.transsion.search.widget.d;
import com.transsion.search.widget.d$a;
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
        Object object = SearchSuggestFragment.d0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onItemViewVisible(boolean bl, int n8) {
        Object object = SearchSuggestFragment.d0(this.a);
        object = object != null && (object = ((BaseQuickAdapter)object).getData()) != null ? (SuggestEntity)CollectionsKt.l0((List)object, n8) : null;
        Object object2 = object;
        d$a d$a = d.a;
        Integer n9 = n8;
        String string2 = SearchSuggestFragment.e0(this.a);
        String string3 = SearchSuggestFragment.f0(this.a);
        String string4 = SearchSuggestFragment.g0(this.a).s();
        d$a.v((SuggestEntity)object2, n9, string2, string3, string4);
    }
}

