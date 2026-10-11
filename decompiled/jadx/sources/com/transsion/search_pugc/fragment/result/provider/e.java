package com.transsion.search_pugc.fragment.result.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;

/* compiled from: source */
public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultItem f64655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f64656b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f64657c;

    public /* synthetic */ e(SearchResultItem searchResultItem, k kVar, BaseViewHolder baseViewHolder) {
        this.f64655a = searchResultItem;
        this.f64656b = kVar;
        this.f64657c = baseViewHolder;
    }

    public final void onClick(View view) {
        k.J(this.f64655a, this.f64656b, this.f64657c, view);
    }
}
