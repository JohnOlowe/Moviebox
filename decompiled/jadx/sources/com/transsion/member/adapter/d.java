package com.transsion.member.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionItem;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f55331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f55332b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SkuPromotionItem f55333c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f55334d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ MemberPriceItem f55335e;

    public /* synthetic */ d(e eVar, BaseViewHolder baseViewHolder, SkuPromotionItem skuPromotionItem, String str, MemberPriceItem memberPriceItem) {
        this.f55331a = eVar;
        this.f55332b = baseViewHolder;
        this.f55333c = skuPromotionItem;
        this.f55334d = str;
        this.f55335e = memberPriceItem;
    }

    public final void onClick(View view) {
        e.F1(this.f55331a, this.f55332b, this.f55333c, this.f55334d, this.f55335e, view);
    }
}
