/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.view.View;
import android.view.ViewGroup;
import com.transsion.ad.bidding.banner.a;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.test.ad_example.TestAdBannerActivity;
import ji.k;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class TestAdBannerActivity$bannerListener$1$onBiddingLoad$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ TestAdBannerActivity this$0;

    TestAdBannerActivity$bannerListener$1$onBiddingLoad$1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, TestAdBannerActivity testAdBannerActivity, Continuation continuation) {
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        this.this$0 = testAdBannerActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        TestAdBannerActivity testAdBannerActivity = this.this$0;
        object = new TestAdBannerActivity$bannerListener$1$onBiddingLoad$1(biddingIntermediateMaterialBean, testAdBannerActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdBannerActivity$bannerListener$1$onBiddingLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdBannerActivity$bannerListener$1$onBiddingLoad$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$maxEcpmObject;
            if (object != null && (object = ((BiddingIntermediateMaterialBean)object).getBannerView()) != null) {
                Object object2 = this.this$0;
                a a9 = TestAdBannerActivity.U((TestAdBannerActivity)object2);
                if (a9 != null) {
                    a9.S0();
                }
                if ((object2 = TestAdBannerActivity.V((TestAdBannerActivity)object2)) == null) {
                    Intrinsics.z("binding");
                    n8 = 0;
                    object2 = null;
                }
                object2 = ((k)object2).c;
                ((ViewGroup)object2).addView((View)object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

