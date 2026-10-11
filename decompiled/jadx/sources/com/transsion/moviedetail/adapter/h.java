package com.transsion.moviedetail.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.adapter.i;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i.a f55859a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f55860b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f55861c;

    public /* synthetic */ h(i.a aVar, PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder) {
        this.f55859a = aVar;
        this.f55860b = postSubjectItem;
        this.f55861c = baseViewHolder;
    }

    public final void onClick(View view) {
        i.a.F1(this.f55859a, this.f55860b, this.f55861c, view);
    }
}
