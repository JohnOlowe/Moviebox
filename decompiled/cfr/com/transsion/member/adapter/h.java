/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.view.View;
import com.transsion.member.adapter.i;
import com.transsion.memberapi.SkuItem;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ i a;
    public final /* synthetic */ SkuItem b;

    public /* synthetic */ h(i i8, SkuItem skuItem) {
        this.a = i8;
        this.b = skuItem;
    }

    public final void onClick(View view) {
        i i8 = this.a;
        SkuItem skuItem = this.b;
        i.B1(i8, skuItem, view);
    }
}

