package com.transsion.search_pugc.fragment.result.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.search_pugc.bean.SearchResultItem;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchResultItem f64672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s f64673b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f64674c;

    public /* synthetic */ o(SearchResultItem searchResultItem, s sVar, BaseViewHolder baseViewHolder) {
        this.f64672a = searchResultItem;
        this.f64673b = sVar;
        this.f64674c = baseViewHolder;
    }

    public final void onClick(View view) {
        s.H(this.f64672a, this.f64673b, this.f64674c, view);
    }
}
