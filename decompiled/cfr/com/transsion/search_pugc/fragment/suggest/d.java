/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.suggest;

import com.transsion.search_pugc.bean.UGCSearchSuggestData;
import com.transsion.search_pugc.fragment.suggest.SearchSuggestFragment;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ SearchSuggestFragment a;

    public /* synthetic */ d(SearchSuggestFragment searchSuggestFragment) {
        this.a = searchSuggestFragment;
    }

    public final Object invoke(Object object) {
        SearchSuggestFragment searchSuggestFragment = this.a;
        object = (UGCSearchSuggestData)object;
        return SearchSuggestFragment.d0(searchSuggestFragment, (UGCSearchSuggestData)object);
    }
}

