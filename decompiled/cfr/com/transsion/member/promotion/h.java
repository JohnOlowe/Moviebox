/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.i;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ SkuPromotionItem b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ h(String string2, SkuPromotionItem skuPromotionItem, String string3, String string4, String string5) {
        this.a = string2;
        this.b = skuPromotionItem;
        this.c = string3;
        this.d = string4;
        this.e = string5;
    }

    public final Object invoke(Object object) {
        String string2 = this.a;
        SkuPromotionItem skuPromotionItem = this.b;
        String string3 = this.c;
        String string4 = this.d;
        String string5 = this.e;
        Object object2 = object;
        object2 = (String)object;
        return i.a(string2, skuPromotionItem, string3, string4, string5, (String)object2);
    }
}

