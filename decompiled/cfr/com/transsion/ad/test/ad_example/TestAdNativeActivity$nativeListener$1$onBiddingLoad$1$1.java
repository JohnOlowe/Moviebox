/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.ad_example.TestAdNativeActivity;
import com.transsion.ad.test.ad_example.c0;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import ji.s;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class TestAdNativeActivity$nativeListener$1$onBiddingLoad$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ TestAdNativeActivity this$0;

    TestAdNativeActivity$nativeListener$1$onBiddingLoad$1$1(TestAdNativeActivity testAdNativeActivity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = testAdNativeActivity;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TestAdNativeActivity testAdNativeActivity = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new TestAdNativeActivity$nativeListener$1$onBiddingLoad$1$1(testAdNativeActivity, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TestAdNativeActivity$nativeListener$1$onBiddingLoad$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TestAdNativeActivity$nativeListener$1$onBiddingLoad$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = this.this$0;
            object = new c0((Context)object2);
            object2 = TestAdNativeActivity.T(this.this$0);
            BiddingNativeManager biddingNativeManager = null;
            if (object2 == null) {
                Intrinsics.z("binding");
                n8 = 0;
                object2 = null;
            }
            object2 = ((s)object2).c;
            Object object3 = TestAdNativeActivity.V(this.this$0);
            if (object3 == null) {
                object3 = "nativeManager";
                Intrinsics.z((String)object3);
            } else {
                biddingNativeManager = object3;
            }
            object3 = this.$maxEcpmObject;
            ((NativeWrapperAdView)object2).bindNativeView(biddingNativeManager, (r)object, (BiddingIntermediateMaterialBean)object3);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

