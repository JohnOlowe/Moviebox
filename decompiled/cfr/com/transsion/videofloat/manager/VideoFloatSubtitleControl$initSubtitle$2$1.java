/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.videofloat.manager.VideoFloatSubtitleControl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class VideoFloatSubtitleControl$initSubtitle$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $list;
    final /* synthetic */ String $subtitleSavedSelectId;
    int label;
    final /* synthetic */ VideoFloatSubtitleControl this$0;

    VideoFloatSubtitleControl$initSubtitle$2$1(List list2, VideoFloatSubtitleControl videoFloatSubtitleControl, String string2, Continuation continuation) {
        this.$list = list2;
        this.this$0 = videoFloatSubtitleControl;
        this.$subtitleSavedSelectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        VideoFloatSubtitleControl videoFloatSubtitleControl = this.this$0;
        String string2 = this.$subtitleSavedSelectId;
        object = new VideoFloatSubtitleControl$initSubtitle$2$1(list2, videoFloatSubtitleControl, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoFloatSubtitleControl$initSubtitle$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoFloatSubtitleControl$initSubtitle$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            ResultKt.b(object);
            object = this.$list;
            if (object != null && !(bl = object.isEmpty())) {
                object = this.this$0;
                Object object2 = this.$subtitleSavedSelectId;
                List list2 = this.$list;
                VideoFloatSubtitleControl.g((VideoFloatSubtitleControl)object, (String)object2, list2);
                object = this.this$0;
                object2 = this.$list;
                VideoFloatSubtitleControl.h((VideoFloatSubtitleControl)object, (List)object2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

