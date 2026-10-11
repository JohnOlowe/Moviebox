/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import com.transsion.publish.model.PostEntity;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment;
import kotlin.jvm.functions.Function1;

public final class k
implements Function1 {
    public final /* synthetic */ SearchResultTabFragment a;

    public /* synthetic */ k(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    public final Object invoke(Object object) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        object = (PostEntity)object;
        return SearchResultTabFragment.a0(searchResultTabFragment, (PostEntity)object);
    }
}

