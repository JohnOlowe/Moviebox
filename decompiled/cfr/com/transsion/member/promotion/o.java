/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import androidx.fragment.app.FragmentActivity;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.SkuPromotionItem;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

public final class o
implements Function2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ o(String string2, Function0 function0, Function0 function02, Function0 function03) {
        this.a = string2;
        this.b = function0;
        this.c = function02;
        this.d = function03;
    }

    public final Object invoke(Object object, Object object2) {
        String string2 = this.a;
        Function0 function0 = this.b;
        Function0 function02 = this.c;
        Function0 function03 = this.d;
        Object object3 = object;
        object3 = (FragmentActivity)object;
        Object object4 = object2;
        object4 = (SkuPromotionItem)object2;
        return PromotionManager.f(string2, function0, function02, function03, (FragmentActivity)object3, (SkuPromotionItem)object4);
    }
}

