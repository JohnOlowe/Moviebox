package com.transsion.ad.monopoly.plan;

import com.transsion.ad.db.plan.MbAdDbPlans;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.n0;
import mi.l;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/n0;", "Lkotlin/Result;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lkotlin/Result;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.monopoly.plan.AdPlanMaterialManager$hasPsOffer$2", f = "AdPlanMaterialManager.kt", l = {51}, m = "invokeSuspend")
/* compiled from: source */
final class AdPlanMaterialManager$hasPsOffer$2 extends SuspendLambda implements Function2<n0, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ Ref.BooleanRef $hasResource;
    final /* synthetic */ MbAdDbPlans $plan;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AdPlanMaterialManager$hasPsOffer$2(MbAdDbPlans mbAdDbPlans, Ref.BooleanRef booleanRef, Continuation<? super AdPlanMaterialManager$hasPsOffer$2> continuation) {
        super(2, continuation);
        this.$plan = mbAdDbPlans;
        this.$hasResource = booleanRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdPlanMaterialManager$hasPsOffer$2 adPlanMaterialManager$hasPsOffer$2 = new AdPlanMaterialManager$hasPsOffer$2(this.$plan, this.$hasResource, continuation);
        adPlanMaterialManager$hasPsOffer$2.L$0 = obj;
        return adPlanMaterialManager$hasPsOffer$2;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Ref.BooleanRef booleanRef;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        boolean z10 = true;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            MbAdDbPlans mbAdDbPlans = this.$plan;
            Ref.BooleanRef booleanRef2 = this.$hasResource;
            Result.Companion companion = Result.Companion;
            if (mbAdDbPlans != null) {
                str = mbAdDbPlans.getExtAdSlot();
            } else {
                str = null;
            }
            l b11 = AdPlanMaterialManager.f51522a.c();
            String valueOf = String.valueOf(str);
            this.L$0 = booleanRef2;
            this.label = 1;
            obj = b11.c(valueOf, this);
            if (obj == f11) {
                return f11;
            }
            booleanRef = booleanRef2;
        } else if (i11 == 1) {
            booleanRef = (Ref.BooleanRef) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Number) obj).intValue() <= 0) {
            z10 = false;
        }
        booleanRef.element = z10;
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        return Result.m0boximpl(obj2);
    }

    public final Object invoke(n0 n0Var, Continuation<? super Result<Unit>> continuation) {
        return ((AdPlanMaterialManager$hasPsOffer$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
