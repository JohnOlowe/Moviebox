/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$2;
import com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$3;
import com.transsion.videodetail.VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;

final class VideoDetailViewModel$fetchSeason$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ VideoDetailViewModel this$0;

    VideoDetailViewModel$fetchSeason$1(String string2, VideoDetailViewModel videoDetailViewModel, Continuation continuation) {
        this.$subjectId = string2;
        this.this$0 = videoDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$subjectId;
        VideoDetailViewModel videoDetailViewModel = this.this$0;
        object = new VideoDetailViewModel$fetchSeason$1(string2, videoDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoDetailViewModel$fetchSeason$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoDetailViewModel$fetchSeason$1)object).invokeSuspend(object2);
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
            object = d.t(this.$subjectId);
            Object object3 = this.this$0;
            Object object4 = this.$subjectId;
            VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1 videoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1 = new VideoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1((b)object, (VideoDetailViewModel)object3, (String)object4);
            int n10 = 2;
            long l8 = 1L;
            object = d.D(videoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1, l8, null, n10, null);
            object4 = this.this$0;
            videoDetailViewModel$fetchSeason$1$invokeSuspend$$inlined$map$1 = null;
            object3 = new VideoDetailViewModel$fetchSeason$1$2((VideoDetailViewModel)object4, null);
            object = d.f((b)object, (Function3)object3);
            object4 = this.this$0;
            String string2 = this.$subjectId;
            object3 = new VideoDetailViewModel$fetchSeason$1$3((VideoDetailViewModel)object4, string2, null);
            this.label = n9;
            object = d.i((b)object, (Function2)object3, this);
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

