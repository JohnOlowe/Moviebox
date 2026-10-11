/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ SearchResultFragment a;

    public /* synthetic */ c(SearchResultFragment searchResultFragment) {
        this.a = searchResultFragment;
    }

    public final Object invoke(Object object) {
        SearchResultFragment searchResultFragment = this.a;
        object = (UGCSearchResultData)object;
        return SearchResultFragment.c0(searchResultFragment, (UGCSearchResultData)object);
    }
}

