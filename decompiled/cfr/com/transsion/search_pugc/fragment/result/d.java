/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import com.transsion.publish.model.PostEntity;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ SearchResultFragment a;

    public /* synthetic */ d(SearchResultFragment searchResultFragment) {
        this.a = searchResultFragment;
    }

    public final Object invoke(Object object) {
        SearchResultFragment searchResultFragment = this.a;
        object = (PostEntity)object;
        return SearchResultFragment.b0(searchResultFragment, (PostEntity)object);
    }
}

