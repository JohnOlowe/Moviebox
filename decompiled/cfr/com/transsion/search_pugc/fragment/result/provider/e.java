/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.fragment.result.provider.k;

public final class e
implements View.OnClickListener {
    public final /* synthetic */ SearchResultItem a;
    public final /* synthetic */ k b;
    public final /* synthetic */ BaseViewHolder c;

    public /* synthetic */ e(SearchResultItem searchResultItem, k k8, BaseViewHolder baseViewHolder) {
        this.a = searchResultItem;
        this.b = k8;
        this.c = baseViewHolder;
    }

    public final void onClick(View view) {
        SearchResultItem searchResultItem = this.a;
        k k8 = this.b;
        BaseViewHolder baseViewHolder = this.c;
        k.C(searchResultItem, k8, baseViewHolder, view);
    }
}

