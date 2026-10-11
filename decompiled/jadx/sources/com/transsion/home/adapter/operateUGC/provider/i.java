package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.adapter.operateUGC.provider.j;
import com.transsion.home.bean.FilterItem;

/* compiled from: source */
public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FilterItem f53483a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ j.a f53484b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53485c;

    public /* synthetic */ i(FilterItem filterItem, j.a aVar, BaseViewHolder baseViewHolder) {
        this.f53483a = filterItem;
        this.f53484b = aVar;
        this.f53485c = baseViewHolder;
    }

    public final void onClick(View view) {
        j.a.D1(this.f53483a, this.f53484b, this.f53485c, view);
    }
}
