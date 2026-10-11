/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.premium;

import com.transsion.member.premium.PremiumContentController;
import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.SkuPromotionDto;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class PremiumContentController$loadInitialData$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PremiumContentController this$0;

    PremiumContentController$loadInitialData$1(PremiumContentController premiumContentController, Continuation continuation) {
        this.this$0 = premiumContentController;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PremiumContentController premiumContentController = this.this$0;
        PremiumContentController$loadInitialData$1 premiumContentController$loadInitialData$1 = new PremiumContentController$loadInitialData$1(premiumContentController, continuation);
        premiumContentController$loadInitialData$1.L$0 = object;
        return premiumContentController$loadInitialData$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PremiumContentController$loadInitialData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PremiumContentController$loadInitialData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        boolean bl;
        boolean bl2;
        Object object3;
        block11: {
            object3 = IntrinsicsKt.f();
            bl2 = this.label;
            bl = true;
            if (bl2) {
                if (bl2 != bl) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                object3 = (PremiumContentController)this.L$0;
                ResultKt.b(object);
            } else {
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.this$0;
                object2 = Result.Companion;
                object2 = PremiumContentController.o((PremiumContentController)object);
                this.L$0 = object;
                this.label = bl;
                object2 = ((PromotionManager)object2).o(this);
                if (object2 == object3) {
                    return object3;
                }
                object3 = object;
                object = object2;
            }
            try {
                object = (SkuPromotionDto)object;
                PremiumContentController.q((PremiumContentController)object3, (SkuPromotionDto)object);
                object = Unit.a;
                Result.constructor-impl(object);
                break block11;
            }
            catch (Throwable throwable) {}
            object3 = Result.Companion;
            object = ResultKt.a(throwable);
            Result.constructor-impl(object);
        }
        PremiumContentController.r(this.this$0, bl);
        a$a a$a = a.a;
        object = PremiumContentController.m(this.this$0);
        object3 = new StringBuilder();
        object2 = "promotion\u8fd4\u56de\uff01pendingGoodsData ->";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(object);
        String string2 = ((StringBuilder)object3).toString();
        int n8 = 4;
        String string3 = "liyang";
        a$a.f(a$a, string3, string2, false, n8, null);
        object = PremiumContentController.m(this.this$0);
        if (object != null) {
            object3 = this.this$0;
            object2 = PremiumContentController.n((PremiumContentController)object3);
            if (object2 != null) {
                object2 = ((SkuPromotionDto)object2).getItems();
            } else {
                bl2 = false;
                object2 = null;
            }
            PremiumContentController.i((PremiumContentController)object3, (MemberPriceData)object, (List)object2);
        }
        return Unit.a;
    }
}

