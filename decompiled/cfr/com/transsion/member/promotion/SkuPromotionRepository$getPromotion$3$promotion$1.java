/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.promotion.SkuPromotionRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SkuPromotionRepository$getPromotion$3$promotion$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $host;
    int label;
    final /* synthetic */ SkuPromotionRepository this$0;

    SkuPromotionRepository$getPromotion$3$promotion$1(SkuPromotionRepository skuPromotionRepository, String string2, Continuation continuation) {
        this.this$0 = skuPromotionRepository;
        this.$host = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SkuPromotionRepository skuPromotionRepository = this.this$0;
        String string2 = this.$host;
        object = new SkuPromotionRepository$getPromotion$3$promotion$1(skuPromotionRepository, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SkuPromotionRepository$getPromotion$3$promotion$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SkuPromotionRepository$getPromotion$3$promotion$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = SkuPromotionRepository.b(this.this$0);
            String string2 = this.$host;
            this.label = n9;
            object = object.t(string2, this);
            if (object != object2) return ((BaseDto)object).getData();
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return ((BaseDto)object).getData();
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

