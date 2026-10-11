/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.rewardscenter.RewardsCenterProvider;
import com.transsion.rewardscenter.utils.n;
import com.transsion.rewardscenterapi.RewardsCenterData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import up.a;

final class RewardsCenterProvider$fetchRewardsCenterData$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RewardsCenterProvider this$0;

    RewardsCenterProvider$fetchRewardsCenterData$1(RewardsCenterProvider rewardsCenterProvider, Continuation continuation) {
        this.this$0 = rewardsCenterProvider;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        RewardsCenterProvider rewardsCenterProvider = this.this$0;
        RewardsCenterProvider$fetchRewardsCenterData$1 rewardsCenterProvider$fetchRewardsCenterData$1 = new RewardsCenterProvider$fetchRewardsCenterData$1(rewardsCenterProvider, continuation);
        rewardsCenterProvider$fetchRewardsCenterData$1.L$0 = object;
        return rewardsCenterProvider$fetchRewardsCenterData$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RewardsCenterProvider$fetchRewardsCenterData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RewardsCenterProvider$fetchRewardsCenterData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        Object object2;
        Throwable throwable2;
        Object object3;
        int n8;
        int n9;
        Object object4;
        block10: {
            block9: {
                object4 = IntrinsicsKt.f();
                n9 = this.label;
                n8 = 1;
                if (n9 != 0) {
                    if (n9 != n8) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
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
                object = this.this$0;
                try {
                    object3 = Result.Companion;
                    object = RewardsCenterProvider.g((RewardsCenterProvider)object);
                    this.label = n8;
                    n9 = 0;
                    object3 = null;
                    object = up.a$a.d((a)object, null, this, n8, null);
                    if (object != object4) break block9;
                    return object4;
                }
                catch (Throwable throwable2) {}
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object4 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object4 = this.this$0;
        n9 = Result.isSuccess-impl(object) ? 1 : 0;
        if (n9 != 0) {
            object3 = object;
            object3 = (BaseDto)object;
            n8 = n.a((BaseDto)object3) ? 1 : 0;
            if (n8 != 0) {
                object3 = (RewardsCenterData)((BaseDto)object3).getData();
                RewardsCenterProvider.i((RewardsCenterProvider)object4, (RewardsCenterData)object3);
                object2 = lg.a.a;
                int n10 = 4;
                string2 = "RewardsCenter";
                String string3 = "fetchRewardsCenterData: Success";
                a$a.f((a$a)object2, string2, string3, false, n10, null);
            }
        }
        if ((object = Result.exceptionOrNull-impl(object)) == null) return Unit.a;
        object4 = lg.a.a;
        object = ((Throwable)object).getMessage();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("fetchRewardsCenterData error: ");
        ((StringBuilder)object3).append((String)object);
        object2 = ((StringBuilder)object3).toString();
        int n11 = 4;
        object3 = "RewardsCenter";
        string2 = null;
        a$a.f((a$a)object4, (String)object3, (String)object2, false, n11, null);
        return Unit.a;
    }
}

