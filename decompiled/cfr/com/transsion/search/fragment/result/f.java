/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.result;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search.fragment.result.SearchResultTabFragment;
import com.transsion.search.fragment.result.adapter.b;
import p6.d;

public final class f
implements d {
    public final /* synthetic */ SearchResultTabFragment a;
    public final /* synthetic */ b b;

    public /* synthetic */ f(SearchResultTabFragment searchResultTabFragment, b b9) {
        this.a = searchResultTabFragment;
        this.b = b9;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        b b9 = this.b;
        SearchResultTabFragment.a0(searchResultTabFragment, b9, baseQuickAdapter, view, n8);
    }
}

