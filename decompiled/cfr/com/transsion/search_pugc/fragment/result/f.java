/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.search_pugc.fragment.result.SearchResultTabFragment;
import com.transsion.search_pugc.fragment.result.adapter.c;
import p6.d;

public final class f
implements d {
    public final /* synthetic */ SearchResultTabFragment a;
    public final /* synthetic */ c b;

    public /* synthetic */ f(SearchResultTabFragment searchResultTabFragment, c c9) {
        this.a = searchResultTabFragment;
        this.b = c9;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SearchResultTabFragment searchResultTabFragment = this.a;
        c c9 = this.b;
        SearchResultTabFragment.b0(searchResultTabFragment, c9, baseQuickAdapter, view, n8);
    }
}

