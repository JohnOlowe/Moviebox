/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$compareBy$1;
import com.transsion.ad.bidding.base.AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class AbsAdBidding$fetchH5LinkIfH5Ad$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    AbsAdBidding$fetchH5LinkIfH5Ad$2(AbsAdBidding absAdBidding, Continuation continuation) {
        this.this$0 = absAdBidding;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AbsAdBidding absAdBidding = this.this$0;
        object = new AbsAdBidding$fetchH5LinkIfH5Ad$2(absAdBidding, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsAdBidding$fetchH5LinkIfH5Ad$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsAdBidding$fetchH5LinkIfH5Ad$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0;
            this.label = n9;
            object = ((AbsAdBidding)object).b0(this);
            if (object == object2) {
                return object2;
            }
        }
        object = (List)object;
        boolean bl = object.isEmpty();
        String string2 = "";
        if (bl) {
            return string2;
        }
        object = (Iterable)object;
        object2 = new ArrayList();
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            String string3;
            Object t8;
            Object t9 = t8 = object.next();
            String string4 = ((AdPlans)t8).getAdSource();
            boolean bl2 = Intrinsics.c(string4, string3 = AdPlanSourceManager$AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue());
            if (bl2) continue;
            object2.add(t8);
        }
        boolean bl3 = object2.isEmpty();
        if (bl3) {
            return string2;
        }
        object = new AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$compareBy$1();
        AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1 absAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1 = new AbsAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1((Comparator)object);
        if ((object = (AdPlans)CollectionsKt.x0(object2, absAdBidding$fetchH5LinkIfH5Ad$2$invokeSuspend$$inlined$thenBy$1)) == null) {
            return string2;
        }
        object2 = AdPlanSourceManager.a;
        bl = ((AdPlanSourceManager)object2).c((AdPlans)object);
        if (!bl) {
            return string2;
        }
        object2 = AdPlanUtil.a;
        if ((object = ((AdPlanUtil)object2).a((AdPlans)object)) != null) {
            object = ((AdMaterialList)object).getH5Link();
        } else {
            bl3 = false;
            object = null;
        }
        if (object != null) return object;
        return string2;
    }
}

