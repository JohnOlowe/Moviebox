/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.wrapperad.view.NativeSlideshowView;
import cy.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ NativeSlideshowView this$0;

    NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1(Context context, NativeSlideshowView nativeSlideshowView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.$ctx = context;
        this.this$0 = nativeSlideshowView;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$ctx;
        NativeSlideshowView nativeSlideshowView = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1(context, nativeSlideshowView, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = b.a;
            Object object2 = this.$ctx;
            Object object3 = NativeSlideshowView.access$getBottomNative$p(this.this$0);
            object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
            object = ((b)object).a((Context)object2, (String)object3);
            object2 = NativeSlideshowView.access$getVBottom$p(this.this$0);
            if (object2 != null) {
                object3 = NativeSlideshowView.access$getBottomNative$p(this.this$0);
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object3, (r)object, biddingIntermediateMaterialBean);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

