/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.text.TextUtils;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.ps.distribute.PsDistributeRequestManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PsAdPlanRetryManager$retry$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AdPlans $plan;
    int label;

    PsAdPlanRetryManager$retry$1(AdPlans adPlans2, Continuation continuation) {
        this.$plan = adPlans2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AdPlans adPlans2 = this.$plan;
        object = new PsAdPlanRetryManager$retry$1(adPlans2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PsAdPlanRetryManager$retry$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PsAdPlanRetryManager$retry$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$plan;
        if (object != null) {
            object = ((AdPlans)object).getExtAdSlot();
        } else {
            bl = false;
            object = null;
        }
        bl = TextUtils.isEmpty((CharSequence)object);
        n8 = -1;
        if (!bl && (object = this.$plan) != null && (object = ((AdPlans)object).getExtAdSlot()) != null) {
            n8 = Integer.parseInt((String)object);
        }
        if (n8 < 0) {
            return Unit.a;
        }
        object = PsDistributeRequestManager.a;
        Integer n10 = Boxing.d(n8);
        Object object3 = this.$plan;
        if (object3 == null || (object3 = ((AdPlans)object3).getId()) == null) {
            object3 = "";
        }
        Object object4 = object3;
        this.label = n9;
        n9 = 0;
        int n11 = 10;
        object3 = object;
        object = ((PsDistributeRequestManager)object).n(0, n11, n10, (String)object4, this);
        if (object != object2) return Unit.a;
        return object2;
    }
}

