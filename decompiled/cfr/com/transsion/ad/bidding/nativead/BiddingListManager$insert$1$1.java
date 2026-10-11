/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingListManager;
import com.transsion.ad.bidding.nativead.BiddingListManager$insert$1$1$1;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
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

final class BiddingListManager$insert$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingNativeManager $it;
    int label;
    final /* synthetic */ BiddingListManager this$0;

    BiddingListManager$insert$1$1(BiddingListManager biddingListManager, BiddingNativeManager biddingNativeManager, Continuation continuation) {
        this.this$0 = biddingListManager;
        this.$it = biddingNativeManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingListManager biddingListManager = this.this$0;
        BiddingNativeManager biddingNativeManager = this.$it;
        object = new BiddingListManager$insert$1$1(biddingListManager, biddingNativeManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingListManager$insert$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingListManager$insert$1$1)object).invokeSuspend(object2);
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
            BiddingListManager biddingListManager = this.this$0;
            BiddingNativeManager biddingNativeManager = this.$it;
            BiddingListManager$insert$1$1$1 biddingListManager$insert$1$1$1 = new BiddingListManager$insert$1$1$1(biddingListManager, biddingNativeManager, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, biddingListManager$insert$1$1$1, this);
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

