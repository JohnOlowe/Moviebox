/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import androidx.fragment.app.FragmentActivity;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

public final class s
implements Function2 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ s(Function1 function1, Function0 function0) {
        this.a = function1;
        this.b = function0;
    }

    public final Object invoke(Object object, Object object2) {
        Function1 function1 = this.a;
        Function0 function0 = this.b;
        object = (FragmentActivity)object;
        object2 = (SkuPromotionItem)object2;
        return PromotionManager.a(function1, function0, (FragmentActivity)object, (SkuPromotionItem)object2);
    }
}

