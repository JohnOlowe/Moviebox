/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class VideoSubtitleControl$downloadListener$1$onSaveDownload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ SubtitleDownloadTable $bean;
    int label;
    final /* synthetic */ VideoSubtitleControl this$0;

    VideoSubtitleControl$downloadListener$1$onSaveDownload$1(VideoSubtitleControl videoSubtitleControl, SubtitleDownloadTable subtitleDownloadTable, Continuation continuation) {
        this.this$0 = videoSubtitleControl;
        this.$bean = subtitleDownloadTable;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoSubtitleControl videoSubtitleControl = this.this$0;
        SubtitleDownloadTable subtitleDownloadTable = this.$bean;
        object = new VideoSubtitleControl$downloadListener$1$onSaveDownload$1(videoSubtitleControl, subtitleDownloadTable, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoSubtitleControl$downloadListener$1$onSaveDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoSubtitleControl$downloadListener$1$onSaveDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            Object object3;
            Object object4;
            block3: {
                boolean bl;
                ResultKt.b(object);
                object = VideoSubtitleControl.p(this.this$0);
                object4 = this.$bean;
                object = object.iterator();
                while (bl = object.hasNext()) {
                    int n9;
                    String string2;
                    object2 = object3 = object.next();
                    object2 = (a)object3;
                    String string3 = ((a)object2).b().getId();
                    int n10 = Intrinsics.c(string3, string2 = ((SubtitleDownloadTable)object4).getId());
                    if (n10 == 0 || (n9 = ((SubtitleDownloadTable)(object2 = ((a)object2).b())).getResourceStreamType()) != (n10 = ((SubtitleDownloadTable)object4).getResourceStreamType())) continue;
                    break block3;
                }
                bl = false;
                object3 = null;
            }
            object = this.this$0;
            object4 = this.$bean;
            object3 = (a)object3;
            if (object3 == null) {
                object3 = VideoSubtitleControl.p((VideoSubtitleControl)object);
                object2 = new a((SubtitleDownloadTable)object4);
                object3.add((Object)object2);
                object4 = VideoSubtitleControl.m((VideoSubtitleControl)object);
                object = VideoSubtitleControl.p((VideoSubtitleControl)object);
                object4.invoke(object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

