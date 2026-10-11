package com.transsion.member.promotion;

import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class u implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f55622a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SkuPromotionItem f55623b;

    public /* synthetic */ u(Function1 function1, SkuPromotionItem skuPromotionItem) {
        this.f55622a = function1;
        this.f55623b = skuPromotionItem;
    }

    public final Object invoke() {
        return PromotionManager.C(this.f55622a, this.f55623b);
    }
}
