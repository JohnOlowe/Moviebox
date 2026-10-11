/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.wrapperad.view.BiddingFloatingIrregularView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingFloatingIrregularView$loadAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ BiddingFloatingIrregularView this$0;

    BiddingFloatingIrregularView$loadAd$1(BiddingFloatingIrregularView biddingFloatingIrregularView, Continuation continuation) {
        this.this$0 = biddingFloatingIrregularView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingFloatingIrregularView biddingFloatingIrregularView = this.this$0;
        object = new BiddingFloatingIrregularView$loadAd$1(biddingFloatingIrregularView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingFloatingIrregularView$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingFloatingIrregularView$loadAd$1)object).invokeSuspend(object2);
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
            BiddingNativeManager biddingNativeManager = BiddingFloatingIrregularView.access$getAdManager$p((BiddingFloatingIrregularView)object);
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

