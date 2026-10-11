/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import com.transsion.publish.model.PostEntity;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ SearchResultTabFragment a;

    public /* synthetic */ m(SearchResultTabFragment searchResultTabFragment) {
        this.a = searchResultTabFragment;
    }

    public final Object invoke(Object object) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        object = (PostEntity)object;
        return SearchResultTabFragment.c0(searchResultTabFragment, (PostEntity)object);
    }
}

