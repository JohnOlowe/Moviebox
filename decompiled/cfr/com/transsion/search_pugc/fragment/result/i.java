/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment;
import kotlin.jvm.functions.Function1;

public final class i
implements Function1 {
    public final /* synthetic */ SearchResultTabFragment a;

    public /* synthetic */ i(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    public final Object invoke(Object object) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        object = (UGCSearchResultData)object;
        return SearchResultTabFragment.f0(searchResultTabFragment, (UGCSearchResultData)object);
    }
}

