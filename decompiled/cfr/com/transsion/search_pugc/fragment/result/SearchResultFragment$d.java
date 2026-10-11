/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.content.Context;
import com.transsion.search_pugc.bean.SearchTab;
import com.transsion.search_pugc.bean.UGCSearchResultData;
import com.transsion.search_pugc.fragment.result.SearchResultFragment;
import j00.a;
import j00.c;
import j00.d;
import kotlin.jvm.internal.Intrinsics;

public final class SearchResultFragment$d
extends a {
    final /* synthetic */ SearchResultFragment b;

    SearchResultFragment$d(SearchResultFragment searchResultFragment) {
        this.b = searchResultFragment;
    }

    public int a() {
        int n8;
        Object object = SearchResultFragment.k0(this.b);
        if (object != null && (object = ((UGCSearchResultData)object).getTabs()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        return n8;
    }

    public c b(Context context) {
        Intrinsics.h(context, "context");
        return SearchResultFragment.h0(this.b, context);
    }

    public d c(Context context, int n8) {
        Intrinsics.h(context, "context");
        SearchResultFragment searchResultFragment = this.b;
        Object object = SearchResultFragment.k0(searchResultFragment);
        object = object != null && (object = ((UGCSearchResultData)object).getTabs()) != null && (object = (SearchTab)object.get(n8)) != null ? ((SearchTab)object).getName() : null;
        return SearchResultFragment.g0(searchResultFragment, context, n8, (String)object);
    }
}

