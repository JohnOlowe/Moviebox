/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import android.content.Context;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.wrapperad.view.NativeSlideshowView;
import com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $ctx;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ NativeSlideshowView this$0;

    NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1(Context context, NativeSlideshowView nativeSlideshowView, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.$ctx = context;
        this.this$0 = nativeSlideshowView;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$ctx;
        NativeSlideshowView nativeSlideshowView = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1(context, nativeSlideshowView, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1)object).invokeSuspend(object2);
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
            object = y0.c();
            Context context = this.$ctx;
            NativeSlideshowView nativeSlideshowView = this.this$0;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1 nativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1 = new NativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1(context, nativeSlideshowView, biddingIntermediateMaterialBean, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, nativeSlideshowView$loadBottomAd$1$onBiddingLoad$1$1$1, this);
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

