/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.postdetail.ad.VideoFloatingView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class VideoFloatingView$loadAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ VideoFloatingView this$0;

    VideoFloatingView$loadAd$1(VideoFloatingView videoFloatingView, Continuation continuation) {
        this.this$0 = videoFloatingView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoFloatingView videoFloatingView = this.this$0;
        object = new VideoFloatingView$loadAd$1(videoFloatingView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoFloatingView$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoFloatingView$loadAd$1)object).invokeSuspend(object2);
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
            BiddingNativeManager biddingNativeManager = VideoFloatingView.access$getAdManager$p((VideoFloatingView)object);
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

