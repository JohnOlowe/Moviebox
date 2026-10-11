/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.fragment.result.provider.s;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ SearchResultItem a;
    public final /* synthetic */ s b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ o(SearchResultItem searchResultItem, s s8, BaseViewHolder baseViewHolder) {
        this.a = searchResultItem;
        this.b = s8;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        SearchResultItem searchResultItem = this.a;
        s s8 = this.b;
        BaseViewHolder baseViewHolder = this.c;
        s.D(searchResultItem, s8, baseViewHolder, view);
    }
}

