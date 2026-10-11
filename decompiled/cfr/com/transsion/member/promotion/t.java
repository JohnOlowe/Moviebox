/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import androidx.fragment.app.FragmentActivity;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class t
implements Function2 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ t(Function1 function1) {
        this.a = function1;
    }

    public final Object invoke(Object object, Object object2) {
        Function1 function1 = this.a;
        object = (FragmentActivity)object;
        object2 = (SkuPromotionItem)object2;
        return PromotionManager.b(function1, (FragmentActivity)object, (SkuPromotionItem)object2);
    }
}

