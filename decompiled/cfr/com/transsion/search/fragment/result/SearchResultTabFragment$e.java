/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import androidx.recyclerview.widget.GridLayoutManager$c;
import com.transsion.search.fragment.result.ResultType;
import com.transsion.search.fragment.result.ResultWrapData;
import com.transsion.search.fragment.result.SearchResultTabFragment;

public final class SearchResultTabFragment$e
extends GridLayoutManager$c {
    final /* synthetic */ SearchResultTabFragment e;

    SearchResultTabFragment$e(SearchResultTabFragment searchResultTabFragment) {
        this.e = searchResultTabFragment;
    }

    public int f(int n8) {
        Object object;
        Object object2 = SearchResultTabFragment.n0(this.e);
        if (object2 != null && (object = (ResultWrapData)object2.getItem(n8)) != null) {
            object = object.getType();
        } else {
            n8 = 0;
            object = null;
        }
        object2 = ResultType.MORE;
        n8 = object != object2 && object != (object2 = ResultType.TITLE) ? 1 : 2;
        return n8;
    }
}

