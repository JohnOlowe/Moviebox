/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.model.a;
import com.transsion.rewardscenter.model.b;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ClaimRewardViewModel$claim$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $drawResultId;
    int label;
    final /* synthetic */ ClaimRewardViewModel this$0;

    ClaimRewardViewModel$claim$1(String string2, ClaimRewardViewModel claimRewardViewModel, Continuation continuation) {
        this.$drawResultId = string2;
        this.this$0 = claimRewardViewModel;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(ClaimRewardViewModel claimRewardViewModel, String string2, String string3) {
        return ClaimRewardViewModel$claim$1.g(claimRewardViewModel, string2, string3);
    }

    public static /* synthetic */ Unit d(ClaimRewardViewModel claimRewardViewModel, ClaimResultData claimResultData) {
        return ClaimRewardViewModel$claim$1.h(claimRewardViewModel, claimResultData);
    }

    private static final Unit g(ClaimRewardViewModel object, String string2, String string3) {
        Object object2 = ((ClaimRewardViewModel)object).g();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        object = ((ClaimRewardViewModel)object).f();
        object2 = new Pair(string2, string3);
        ((b0)object).n(object2);
        return Unit.a;
    }

    private static final Unit h(ClaimRewardViewModel object, ClaimResultData object2) {
        object2 = ((ClaimRewardViewModel)object).g();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        object = ((ClaimRewardViewModel)object).e();
        object2 = Boolean.TRUE;
        ((b0)object).n(object2);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$drawResultId;
        ClaimRewardViewModel claimRewardViewModel = this.this$0;
        object = new ClaimRewardViewModel$claim$1(string2, claimRewardViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ClaimRewardViewModel$claim$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ClaimRewardViewModel$claim$1)object).invokeSuspend(object2);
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
            object = RewardsCenterApiHelper.a;
            String string2 = this.$drawResultId;
            ClaimRewardViewModel claimRewardViewModel = this.this$0;
            a a9 = new a(claimRewardViewModel);
            claimRewardViewModel = this.this$0;
            b b9 = new b(claimRewardViewModel);
            this.label = n9;
            object = ((RewardsCenterApiHelper)object).l(string2, a9, b9, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

