/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.wrapperad.install.ui.StreamerIconAdView;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class StreamerIconAdView$showAdView$4
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ StreamerIconAdView this$0;

    StreamerIconAdView$showAdView$4(StreamerIconAdView streamerIconAdView, Continuation continuation) {
        this.this$0 = streamerIconAdView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        StreamerIconAdView streamerIconAdView = this.this$0;
        object = new StreamerIconAdView$showAdView$4(streamerIconAdView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StreamerIconAdView$showAdView$4)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StreamerIconAdView$showAdView$4)object).invokeSuspend(object2);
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
            BiddingIconAdManager biddingIconAdManager = StreamerIconAdView.access$getAdManager$p(this.this$0);
            String string2 = StreamerIconAdView.access$getSceneId$p(this.this$0);
            a a9 = StreamerIconAdView.access$getAdListener$p(this.this$0);
            this.label = n9;
            boolean bl = true;
            int n10 = 1;
            int n11 = 16;
            object = BiddingIconAdManager.S(biddingIconAdManager, string2, bl, n10, a9, null, this, n11, null);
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

