/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.content.Context;
import com.transsion.search.bean.SearchResultEntity;
import com.transsion.search.bean.TabItem;
import com.transsion.search.fragment.result.SearchResultFragment;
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
        Object object = SearchResultFragment.j0(this.b);
        if (object != null && (object = ((SearchResultEntity)object).getTabs()) != null) {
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
        Object object = SearchResultFragment.j0(searchResultFragment);
        object = object != null && (object = ((SearchResultEntity)object).getTabs()) != null && (object = (TabItem)object.get(n8)) != null ? ((TabItem)object).getName() : null;
        return SearchResultFragment.g0(searchResultFragment, context, n8, (String)object);
    }
}

