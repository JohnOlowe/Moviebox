/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.suggest;

import com.transsion.search.fragment.suggest.SearchSuggestFragment;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ SearchSuggestFragment a;

    public /* synthetic */ a(SearchSuggestFragment searchSuggestFragment) {
        this.a = searchSuggestFragment;
    }

    public final Object invoke(Object object) {
        SearchSuggestFragment searchSuggestFragment = this.a;
        object = (String)object;
        return SearchSuggestFragment.a0(searchSuggestFragment, (String)object);
    }
}

