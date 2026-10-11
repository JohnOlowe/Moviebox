/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import ce.b;
import com.transsion.ad.bidding.icon.BiddingHiSavanaIconAdManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingHiSavanaIconAdManager$enterScene$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingHiSavanaIconAdManager this$0;

    BiddingHiSavanaIconAdManager$enterScene$1(BiddingHiSavanaIconAdManager biddingHiSavanaIconAdManager, String string2, Continuation continuation) {
        this.this$0 = biddingHiSavanaIconAdManager;
        this.$sceneId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingHiSavanaIconAdManager biddingHiSavanaIconAdManager = this.this$0;
        String string2 = this.$sceneId;
        object = new BiddingHiSavanaIconAdManager$enterScene$1(biddingHiSavanaIconAdManager, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingHiSavanaIconAdManager$enterScene$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingHiSavanaIconAdManager$enterScene$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = BiddingHiSavanaIconAdManager.a(this.this$0);
            if (object != null) {
                String string2 = this.$sceneId;
                int n9 = 1;
                ((b)object).enterScene(string2, n9);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

