/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.BiddingFloatingIrregularAnimationView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingFloatingIrregularAnimationView$loadAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ BiddingFloatingIrregularAnimationView this$0;

    BiddingFloatingIrregularAnimationView$loadAd$1(BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView, Continuation continuation) {
        this.this$0 = biddingFloatingIrregularAnimationView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingFloatingIrregularAnimationView biddingFloatingIrregularAnimationView = this.this$0;
        object = new BiddingFloatingIrregularAnimationView$loadAd$1(biddingFloatingIrregularAnimationView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingFloatingIrregularAnimationView$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingFloatingIrregularAnimationView$loadAd$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            BiddingNativeManager biddingNativeManager = BiddingFloatingIrregularAnimationView.access$getAdManager$p((BiddingFloatingIrregularAnimationView)object);
            if (biddingNativeManager == null) return Unit.a;
            this.label = n9;
            int n10 = 3;
            object = AbsAdBidding.w0(biddingNativeManager, 0, false, this, n10, null);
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

