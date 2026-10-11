/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.member.adapter.k;
import com.transsion.memberapi.SkuItem;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ k a;
    public final /* synthetic */ BaseViewHolder b;
    public final /* synthetic */ SkuItem c;

    public /* synthetic */ j(k k8, BaseViewHolder baseViewHolder, SkuItem skuItem) {
        this.a = k8;
        this.b = baseViewHolder;
        this.c = skuItem;
    }

    public final void onClick(View view) {
        k k8 = this.a;
        BaseViewHolder baseViewHolder = this.b;
        SkuItem skuItem = this.c;
        k.B1(k8, baseViewHolder, skuItem, view);
    }
}

