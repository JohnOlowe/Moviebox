/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ MemberTaskAdHelper this$0;

    MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1(MemberTaskAdHelper memberTaskAdHelper, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = memberTaskAdHelper;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberTaskAdHelper memberTaskAdHelper = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1(memberTaskAdHelper, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberTaskAdHelper$rewardAdListener$1$onBiddingLoad$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            BiddingVideoManager biddingVideoManager = MemberTaskAdHelper.K((MemberTaskAdHelper)object);
            if (biddingVideoManager != null) {
                object = MemberTaskAdHelper.E(this.this$0);
                Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                Object object2 = object;
                object2 = (AppCompatActivity)object;
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                int n9 = 4;
                AbsAdBidding.R0(biddingVideoManager, (Activity)object2, biddingIntermediateMaterialBean, false, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

