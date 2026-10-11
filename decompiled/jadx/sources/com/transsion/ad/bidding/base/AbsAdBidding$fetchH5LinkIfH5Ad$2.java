package com.transsion.ad.bidding.base;

import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.bidding.base.AbsAdBidding$fetchH5LinkIfH5Ad$2", f = "AbsAdBidding.kt", l = {211}, m = "invokeSuspend")
/* compiled from: source */
final class AbsAdBidding$fetchH5LinkIfH5Ad$2 extends SuspendLambda implements Function2<n0, Continuation<? super String>, Object> {
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbsAdBidding$fetchH5LinkIfH5Ad$2(AbsAdBidding absAdBidding, Continuation<? super AbsAdBidding$fetchH5LinkIfH5Ad$2> continuation) {
        super(2, continuation);
        this.this$0 = absAdBidding;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsAdBidding$fetchH5LinkIfH5Ad$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        AdPlans adPlans;
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            AbsAdBidding absAdBidding = this.this$0;
            this.label = 1;
            obj = absAdBidding.b0(this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            if (!Intrinsics.c(((AdPlans) next).getAdSource(), AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue())) {
                arrayList.add(next);
            }
        }
        if (arrayList.isEmpty() || (adPlans = (AdPlans) CollectionsKt.x0(arrayList, new AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1(new AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$compareBy$1()))) == null || !AdPlanSourceManager.f51524a.c(adPlans)) {
            return "";
        }
        AdMaterialList a11 = AdPlanUtil.f51525a.a(adPlans);
        if (a11 != null) {
            str = a11.getH5Link();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final Object invoke(n0 n0Var, Continuation<? super String> continuation) {
        return ((AbsAdBidding$fetchH5LinkIfH5Ad$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
