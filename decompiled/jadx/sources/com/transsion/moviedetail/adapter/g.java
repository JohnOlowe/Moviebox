package com.transsion.moviedetail.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.moviedetail.adapter.i;
import com.transsion.moviedetailapi.bean.PostSubjectItem;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostSubjectItem f55856a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f55857b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i.a f55858c;

    public /* synthetic */ g(PostSubjectItem postSubjectItem, BaseViewHolder baseViewHolder, i.a aVar) {
        this.f55856a = postSubjectItem;
        this.f55857b = baseViewHolder;
        this.f55858c = aVar;
    }

    public final void onClick(View view) {
        i.a.E1(this.f55856a, this.f55857b, this.f55858c, view);
    }
}
