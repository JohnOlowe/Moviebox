package com.transsion.member.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.memberapi.SkuItem;

/* compiled from: source */
public final /* synthetic */ class j implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f55341a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f55342b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SkuItem f55343c;

    public /* synthetic */ j(k kVar, BaseViewHolder baseViewHolder, SkuItem skuItem) {
        this.f55341a = kVar;
        this.f55342b = baseViewHolder;
        this.f55343c = skuItem;
    }

    public final void onClick(View view) {
        k.D1(this.f55341a, this.f55342b, this.f55343c, view);
    }
}
