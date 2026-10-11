/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.utils.n;
import com.transsion.rewardscenterapi.RewardsCenterData;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import up.a;

final class RewardsCenterModel$fetchRewardsCenterData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    RewardsCenterModel$fetchRewardsCenterData$1(Function0 function0, RewardsCenterModel rewardsCenterModel, Continuation continuation) {
        this.$callback = function0;
        this.this$0 = rewardsCenterModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function0 function0 = this.$callback;
        RewardsCenterModel rewardsCenterModel = this.this$0;
        RewardsCenterModel$fetchRewardsCenterData$1 rewardsCenterModel$fetchRewardsCenterData$1 = new RewardsCenterModel$fetchRewardsCenterData$1(function0, rewardsCenterModel, continuation);
        rewardsCenterModel$fetchRewardsCenterData$1.L$0 = object;
        return rewardsCenterModel$fetchRewardsCenterData$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RewardsCenterModel$fetchRewardsCenterData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RewardsCenterModel$fetchRewardsCenterData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        String string2;
        Object object2;
        Object object3;
        boolean bl;
        Object object4;
        Object object5;
        int n8;
        Object object6;
        RewardsCenterModel$fetchRewardsCenterData$1 rewardsCenterModel$fetchRewardsCenterData$1;
        block13: {
            Throwable throwable2;
            block12: {
                rewardsCenterModel$fetchRewardsCenterData$1 = this;
                object6 = IntrinsicsKt.f();
                int n9 = this.label;
                n8 = 1;
                if (n9 != 0) {
                    if (n9 != n8) {
                        object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object6;
                    }
                    ResultKt.b(object);
                    object5 = object;
                    break block12;
                }
                ResultKt.b(object);
                object5 = (n0)this.L$0;
                object5 = this.this$0;
                try {
                    object4 = Result.Companion;
                    object5 = RewardsCenterModel.d((RewardsCenterModel)object5);
                    this.label = n8;
                    bl = false;
                    object4 = null;
                    object5 = up.a$a.d((a)object5, null, this, n8, null);
                    if (object5 != object6) break block12;
                    return object6;
                }
                catch (Throwable throwable2) {}
            }
            object5 = (BaseDto)object5;
            object6 = Result.constructor-impl(object5);
            break block13;
            object5 = Result.Companion;
            object6 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object5 = rewardsCenterModel$fetchRewardsCenterData$1.this$0;
        n8 = Result.isSuccess-impl(object6) ? 1 : 0;
        if (n8 != 0) {
            object3 = object6;
            object3 = (BaseDto)object6;
            bl = n.a((BaseDto)object3);
            if (bl) {
                if ((object3 = (RewardsCenterData)((BaseDto)object3).getData()) != null) {
                    object4 = ((RewardsCenterModel)object5).p();
                    object2 = ((RewardsCenterData)object3).getLottery();
                    ((b0)object4).q(object2);
                    object4 = ((RewardsCenterModel)object5).x();
                    object2 = ((RewardsCenterData)object3).getUser();
                    ((b0)object4).q(object2);
                    object4 = ((RewardsCenterModel)object5).r();
                    object2 = ((RewardsCenterData)object3).getRedeem();
                    ((b0)object4).q(object2);
                    object4 = ((RewardsCenterModel)object5).v();
                    object2 = ((RewardsCenterData)object3).getTask();
                    ((b0)object4).q(object2);
                    object5 = ((RewardsCenterModel)object5).t();
                    object4 = ((RewardsCenterData)object3).getRule();
                    ((b0)object5).q(object4);
                    object2 = lg.a.a;
                    object5 = new StringBuilder();
                    object4 = "fetchRewardsCenterData onSuccess: ";
                    ((StringBuilder)object5).append((String)object4);
                    ((StringBuilder)object5).append(object3);
                    string2 = ((StringBuilder)object5).toString();
                    int n10 = 4;
                    String string3 = "RewardsCenter";
                    a$a.f((a$a)object2, string3, string2, false, n10, null);
                }
            } else {
                a$a a$a = lg.a.a;
                object5 = ((BaseDto)object3).getCode();
                object3 = ((BaseDto)object3).getMsg();
                object4 = new StringBuilder();
                object2 = "fetchRewardsCenterData onFailure: ";
                ((StringBuilder)object4).append((String)object2);
                ((StringBuilder)object4).append((String)object5);
                object5 = ", ";
                ((StringBuilder)object4).append((String)object5);
                ((StringBuilder)object4).append((String)object3);
                String string4 = ((StringBuilder)object4).toString();
                int n11 = 4;
                String string5 = "RewardsCenter";
                a$a.f(a$a, string5, string4, false, n11, null);
            }
        }
        if ((object6 = Result.exceptionOrNull-impl(object6)) != null) {
            object5 = lg.a.a;
            object6 = ((Throwable)object6).getMessage();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("fetchRewardsCenterData error: ");
            ((StringBuilder)object3).append((String)object6);
            object4 = ((StringBuilder)object3).toString();
            int n12 = 4;
            string2 = null;
            object3 = "RewardsCenter";
            object2 = null;
            a$a.f((a$a)object5, (String)object3, (String)object4, false, n12, null);
        }
        if ((object6 = rewardsCenterModel$fetchRewardsCenterData$1.$callback) != null) {
            object6.invoke();
        }
        return Unit.a;
    }
}

