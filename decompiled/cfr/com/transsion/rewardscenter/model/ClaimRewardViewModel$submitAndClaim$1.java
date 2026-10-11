/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.ClaimRewardViewModel;
import com.transsion.rewardscenter.model.c;
import com.transsion.rewardscenter.model.d;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ClaimRewardViewModel$submitAndClaim$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ClaimReceiverRequest $requestBody;
    int label;
    final /* synthetic */ ClaimRewardViewModel this$0;

    ClaimRewardViewModel$submitAndClaim$1(ClaimRewardViewModel claimRewardViewModel, ClaimReceiverRequest claimReceiverRequest, Continuation continuation) {
        this.this$0 = claimRewardViewModel;
        this.$requestBody = claimReceiverRequest;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(ClaimRewardViewModel claimRewardViewModel, String string2, String string3) {
        return ClaimRewardViewModel$submitAndClaim$1.g(claimRewardViewModel, string2, string3);
    }

    public static /* synthetic */ Unit d(ClaimRewardViewModel claimRewardViewModel, ClaimReceiverRequest claimReceiverRequest, ClaimReceiverResponse claimReceiverResponse) {
        return ClaimRewardViewModel$submitAndClaim$1.h(claimRewardViewModel, claimReceiverRequest, claimReceiverResponse);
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

    private static final Unit h(ClaimRewardViewModel claimRewardViewModel, ClaimReceiverRequest object, ClaimReceiverResponse claimReceiverResponse) {
        if ((object = ((ClaimReceiverRequest)object).getDrawResultId()) == null) {
            object = "";
        }
        ClaimRewardViewModel.c(claimRewardViewModel, (String)object);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        ClaimRewardViewModel claimRewardViewModel = this.this$0;
        ClaimReceiverRequest claimReceiverRequest = this.$requestBody;
        object = new ClaimRewardViewModel$submitAndClaim$1(claimRewardViewModel, claimReceiverRequest, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ClaimRewardViewModel$submitAndClaim$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ClaimRewardViewModel$submitAndClaim$1)object).invokeSuspend(object2);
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
            object = this.this$0.g();
            Boolean bl = Boxing.a(n9 != 0);
            ((b0)object).q(bl);
            object = RewardsCenterApiHelper.a;
            ClaimReceiverRequest claimReceiverRequest = this.$requestBody;
            ClaimRewardViewModel claimRewardViewModel = this.this$0;
            c c9 = new c(claimRewardViewModel);
            claimRewardViewModel = this.this$0;
            ClaimReceiverRequest claimReceiverRequest2 = this.$requestBody;
            d d9 = new d(claimRewardViewModel, claimReceiverRequest2);
            this.label = n9;
            object = ((RewardsCenterApiHelper)object).w(claimReceiverRequest, c9, d9, this);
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

