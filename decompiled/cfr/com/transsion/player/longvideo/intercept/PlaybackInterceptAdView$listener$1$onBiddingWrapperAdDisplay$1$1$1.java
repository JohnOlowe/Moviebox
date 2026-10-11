/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;

final class PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$ObjectRef $playbackRecord;
    int label;
    final /* synthetic */ PlaybackInterceptAdView this$0;

    PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1(Ref$ObjectRef ref$ObjectRef, PlaybackInterceptAdView playbackInterceptAdView, Continuation continuation) {
        this.$playbackRecord = ref$ObjectRef;
        this.this$0 = playbackInterceptAdView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$playbackRecord;
        PlaybackInterceptAdView playbackInterceptAdView = this.this$0;
        object = new PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1(ref$ObjectRef, playbackInterceptAdView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackInterceptAdView$listener$1$onBiddingWrapperAdDisplay$1$1$1)object).invokeSuspend(object2);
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
            object = this.$playbackRecord.element;
            Object object3 = this.this$0;
            object = (PlaybackRecordTable)object;
            long l8 = System.currentTimeMillis();
            ((PlaybackRecordTable)object).setLastAdStartTimeStamp(l8);
            object3 = PlaybackInterceptAdView.access$getPlaybackRecordDao((PlaybackInterceptAdView)object3);
            this.label = n9;
            object = object3.b((PlaybackRecordTable)object, this);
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

