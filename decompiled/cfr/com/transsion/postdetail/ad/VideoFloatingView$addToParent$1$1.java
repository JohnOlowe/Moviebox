/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.postdetail.ad.VideoFloatingView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class VideoFloatingView$addToParent$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ VideoFloatingView $this_runCatching;
    int label;

    VideoFloatingView$addToParent$1$1(VideoFloatingView videoFloatingView, Continuation continuation) {
        this.$this_runCatching = videoFloatingView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoFloatingView videoFloatingView = this.$this_runCatching;
        object = new VideoFloatingView$addToParent$1$1(videoFloatingView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoFloatingView$addToParent$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoFloatingView$addToParent$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            long l8 = VideoFloatingView.access$getDisplayDuration(this.$this_runCatching);
            this.label = n9;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        VideoFloatingView.access$destroy(this.$this_runCatching);
        return Unit.a;
    }
}

