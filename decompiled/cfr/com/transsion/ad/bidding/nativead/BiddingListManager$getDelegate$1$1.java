/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingListManager$getDelegate$1$1$a;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingListManager$getDelegate$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingNativeManager $nativeManager;
    int label;
    final /* synthetic */ BiddingListManager this$0;

    BiddingListManager$getDelegate$1$1(BiddingNativeManager biddingNativeManager, BiddingListManager biddingListManager, Continuation continuation) {
        this.$nativeManager = biddingNativeManager;
        this.this$0 = biddingListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingNativeManager biddingNativeManager = this.$nativeManager;
        BiddingListManager biddingListManager = this.this$0;
        object = new BiddingListManager$getDelegate$1$1(biddingNativeManager, biddingListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingListManager$getDelegate$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingListManager$getDelegate$1$1)object).invokeSuspend(object2);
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
            object = this.$nativeManager;
            Object object3 = BiddingListManager.c(this.this$0);
            ((AbsAdBidding)object).M0((Map)object3);
            object = this.$nativeManager;
            object3 = BiddingListManager.d(this.this$0);
            ((AbsAdBidding)object).O0((String)object3);
            object = this.$nativeManager;
            object3 = BiddingListManager.e(this.this$0);
            ((AbsAdBidding)object).P0((String)object3);
            object = this.$nativeManager;
            BiddingListManager biddingListManager = this.this$0;
            object3 = new BiddingListManager$getDelegate$1$1$a(biddingListManager);
            ((AbsAdBidding)object).N0((a)object3);
            BiddingNativeManager biddingNativeManager = this.$nativeManager;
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

