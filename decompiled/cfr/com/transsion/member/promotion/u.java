/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class u
implements Function0 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ SkuPromotionItem b;

    public /* synthetic */ u(Function1 function1, SkuPromotionItem skuPromotionItem) {
        this.a = function1;
        this.b = skuPromotionItem;
    }

    public final Object invoke() {
        Function1 function1 = this.a;
        SkuPromotionItem skuPromotionItem = this.b;
        return PromotionManager.h(function1, skuPromotionItem);
    }
}

