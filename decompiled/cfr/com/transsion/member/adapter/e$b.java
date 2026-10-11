/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.os.CountDownTimer;
import android.widget.TextView;
import com.transsion.member.adapter.e;
import com.transsion.memberapi.SkuPromotionItem;

public final class e$b
extends CountDownTimer {
    final /* synthetic */ e a;
    final /* synthetic */ TextView b;
    final /* synthetic */ SkuPromotionItem c;

    e$b(long l8, e e9, TextView textView, SkuPromotionItem skuPromotionItem) {
        this.a = e9;
        this.b = textView;
        this.c = skuPromotionItem;
        super(l8, 1000L);
    }

    public void onFinish() {
        e e9 = this.a;
        TextView textView = this.b;
        e.D1(e9, 0L, textView);
        e9 = this.a;
        SkuPromotionItem skuPromotionItem = this.c;
        e.C1(e9, skuPromotionItem);
    }

    public void onTick(long l8) {
        e e9 = this.a;
        TextView textView = this.b;
        e.D1(e9, l8, textView);
    }
}

