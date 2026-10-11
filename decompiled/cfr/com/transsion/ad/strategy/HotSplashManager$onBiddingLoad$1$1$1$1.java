/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.app.Activity;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.scene.a;
import com.transsion.ad.strategy.HotSplashManager;
import hi.d;
import ii.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HotSplashManager$onBiddingLoad$1$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    final /* synthetic */ Activity $topAct;
    int label;

    HotSplashManager$onBiddingLoad$1$1$1$1(Activity activity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.$topAct = activity;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Activity activity = this.$topAct;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new HotSplashManager$onBiddingLoad$1$1$1$1(activity, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HotSplashManager$onBiddingLoad$1$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HotSplashManager$onBiddingLoad$1$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = d.a.a();
            a a9 = a.a;
            boolean bl2 = a9.l((String)object);
            BiddingInterstitialManager biddingInterstitialManager = HotSplashManager.z();
            if (biddingInterstitialManager != null) {
                Activity activity = this.$topAct;
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                biddingInterstitialManager.Q0(activity, biddingIntermediateMaterialBean, bl2);
            }
            b.g(b.a, (String)object, null, 2, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

