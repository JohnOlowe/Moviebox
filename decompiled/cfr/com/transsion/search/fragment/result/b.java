/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.fragment.result.SearchResultFragment;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ SearchResultFragment a;

    public /* synthetic */ b(SearchResultFragment searchResultFragment) {
        this.a = searchResultFragment;
    }

    public final Object invoke(Object object) {
        SearchResultFragment searchResultFragment = this.a;
        object = (SearchResultEntity)object;
        return SearchResultFragment.c0(searchResultFragment, (SearchResultEntity)object);
    }
}

