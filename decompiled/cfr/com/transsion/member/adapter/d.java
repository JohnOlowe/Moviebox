/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.member.adapter.e;
import com.transsion.memberapi.MemberPriceItem;
import com.transsion.memberapi.SkuPromotionItem;

public final class d
implements View.OnClickListener {
    public final /* synthetic */ e a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ SkuPromotionItem c;
    public final /* synthetic */ String d;
    public final /* synthetic */ MemberPriceItem e;

    public /* synthetic */ d(e e9, BaseViewHolder baseViewHolder, SkuPromotionItem skuPromotionItem, String string2, MemberPriceItem memberPriceItem) {
        this.a = e9;
        this.b = baseViewHolder;
        this.c = skuPromotionItem;
        this.d = string2;
        this.e = memberPriceItem;
    }

    public final void onClick(View view) {
        e e9 = this.a;
        BaseViewHolder baseViewHolder = this.b;
        SkuPromotionItem skuPromotionItem = this.c;
        String string2 = this.d;
        MemberPriceItem memberPriceItem = this.e;
        com.transsion.member.adapter.e.B1(e9, baseViewHolder, skuPromotionItem, string2, memberPriceItem, view);
    }
}

