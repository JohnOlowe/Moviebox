/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.c;

final class VideoDetailViewModel$fetchSeason$1$2
extends SuspendLambda
implements Function3 {
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    VideoDetailViewModel$fetchSeason$1$2(VideoDetailViewModel videoDetailViewModel, Continuation continuation) {
        this.this$0 = videoDetailViewModel;
        super(3, continuation);
    }

    public final Object invoke(c object, Throwable object2, Continuation continuation) {
        object2 = this.this$0;
        object = new VideoDetailViewModel$fetchSeason$1$2((VideoDetailViewModel)object2, continuation);
        object2 = Unit.a;
        return ((VideoDetailViewModel$fetchSeason$1$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            VideoDetailViewModel.k(this.this$0).q(null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

