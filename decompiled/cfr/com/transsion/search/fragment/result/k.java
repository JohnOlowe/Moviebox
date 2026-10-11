/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ SearchResultTabFragment a;

    public /* synthetic */ k(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    public final Object invoke(Object object) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        object = (SearchResultEntity)object;
        return SearchResultTabFragment.d0(searchResultTabFragment, (SearchResultEntity)object);
    }
}

