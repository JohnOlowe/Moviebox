/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.subroom.activity.SplashActivity;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ SplashActivity this$0;

    SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1(SplashActivity splashActivity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = splashActivity;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SplashActivity splashActivity = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1(splashActivity, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            SplashActivity.V((SplashActivity)object, "success", biddingIntermediateMaterialBean);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

