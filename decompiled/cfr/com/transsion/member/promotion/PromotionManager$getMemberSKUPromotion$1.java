/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.member.promotion.PromotionManager;
import com.transsion.member.promotion.SkuPromotionRepository;
import com.transsion.memberapi.SkuPromotionDto;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PromotionManager$getMemberSKUPromotion$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PromotionManager this$0;

    PromotionManager$getMemberSKUPromotion$1(PromotionManager promotionManager, Continuation continuation) {
        this.this$0 = promotionManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PromotionManager promotionManager = this.this$0;
        PromotionManager$getMemberSKUPromotion$1 promotionManager$getMemberSKUPromotion$1 = new PromotionManager$getMemberSKUPromotion$1(promotionManager, continuation);
        promotionManager$getMemberSKUPromotion$1.L$0 = object;
        return promotionManager$getMemberSKUPromotion$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PromotionManager$getMemberSKUPromotion$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PromotionManager$getMemberSKUPromotion$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block7: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block7;
            }
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.this$0;
            try {
                // empty try
            }
            catch (Throwable throwable2) {}
            object = PromotionManager.l((PromotionManager)object);
            this.label = n9;
            object = ((SkuPromotionRepository)object).d(this);
            if (object != object2) break block7;
            return object2;
        }
        object = (SkuPromotionDto)object;
        Result.constructor-impl(object);
        return Unit.a;
        object2 = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return Unit.a;
    }
}

