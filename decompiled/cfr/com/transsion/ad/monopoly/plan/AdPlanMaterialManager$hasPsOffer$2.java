/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.plan;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.plan.AdPlanMaterialManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.n0;

final class AdPlanMaterialManager$hasPsOffer$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$BooleanRef $hasResource;
    final /* synthetic */ MbAdDbPlans $plan;
    private /* synthetic */ Object L$0;
    int label;

    AdPlanMaterialManager$hasPsOffer$2(MbAdDbPlans mbAdDbPlans, Ref$BooleanRef ref$BooleanRef, Continuation continuation) {
        this.$plan = mbAdDbPlans;
        this.$hasResource = ref$BooleanRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MbAdDbPlans mbAdDbPlans = this.$plan;
        Ref$BooleanRef ref$BooleanRef = this.$hasResource;
        AdPlanMaterialManager$hasPsOffer$2 adPlanMaterialManager$hasPsOffer$2 = new AdPlanMaterialManager$hasPsOffer$2(mbAdDbPlans, ref$BooleanRef, continuation);
        adPlanMaterialManager$hasPsOffer$2.L$0 = object;
        return adPlanMaterialManager$hasPsOffer$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdPlanMaterialManager$hasPsOffer$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdPlanMaterialManager$hasPsOffer$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block10: {
            int n8;
            int n9;
            block9: {
                Object object3;
                Ref$BooleanRef ref$BooleanRef;
                block12: {
                    block11: {
                        object2 = IntrinsicsKt.f();
                        int n10 = this.label;
                        n9 = 1;
                        if (n10 != 0) {
                            if (n10 != n9) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            object2 = (Ref$BooleanRef)this.L$0;
                            try {
                                ResultKt.b(object);
                                break block9;
                            }
                            finally {
                                break block10;
                            }
                        }
                        ResultKt.b(object);
                        object = (n0)this.L$0;
                        object = this.$plan;
                        ref$BooleanRef = this.$hasResource;
                        try {
                            object3 = Result.Companion;
                            if (object == null) break block11;
                        }
                        catch (Throwable throwable2) {}
                        object = ((MbAdDbPlans)object).getExtAdSlot();
                        break block12;
                    }
                    n8 = 0;
                    object = null;
                }
                object3 = AdPlanMaterialManager.a;
                object3 = AdPlanMaterialManager.b((AdPlanMaterialManager)object3);
                object = String.valueOf(object);
                this.L$0 = ref$BooleanRef;
                this.label = n9;
                object = object3.c((String)object, this);
                if (object == object2) {
                    return object2;
                }
                object2 = ref$BooleanRef;
            }
            object = (Number)object;
            n8 = ((Number)object).intValue();
            if (n8 <= 0) {
                n9 = 0;
            }
            ((Ref$BooleanRef)object2).element = n9;
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        return Result.box-impl(object);
    }
}

