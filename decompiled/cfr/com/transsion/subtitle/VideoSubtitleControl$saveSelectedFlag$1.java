/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class VideoSubtitleControl$saveSelectedFlag$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ eu.a $bean;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoSubtitleControl this$0;

    VideoSubtitleControl$saveSelectedFlag$1(VideoSubtitleControl videoSubtitleControl, eu.a a9, Continuation continuation) {
        this.this$0 = videoSubtitleControl;
        this.$bean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoSubtitleControl videoSubtitleControl = this.this$0;
        eu.a a9 = this.$bean;
        VideoSubtitleControl$saveSelectedFlag$1 videoSubtitleControl$saveSelectedFlag$1 = new VideoSubtitleControl$saveSelectedFlag$1(videoSubtitleControl, a9, continuation);
        videoSubtitleControl$saveSelectedFlag$1.L$0 = object;
        return videoSubtitleControl$saveSelectedFlag$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoSubtitleControl$saveSelectedFlag$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoSubtitleControl$saveSelectedFlag$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 2;
        int n10 = 1;
        if (n8 != 0) {
            if (n8 != n10 && n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = (n0)this.L$0;
            Object object3 = VideoSubtitleControl.j(this.this$0);
            Object object4 = "";
            if (object3 != null && (n8 = (int)(((DownloadBean)object3).isStreamVideoDetail() ? 1 : 0)) == n10) {
                object3 = a.a;
                object = object.getClass().getSimpleName();
                Object object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object);
                ((StringBuilder)object5).append(" --> saveSelectedFlag() --> saveSelectedFlag -- dash");
                object = ((StringBuilder)object5).toString();
                ((a)object3).a((String)object);
                object = VideoSubtitleControl.v(this.this$0);
                object3 = VideoSubtitleControl.j(this.this$0);
                if (object3 == null || (object3 = ((DownloadBean)object3).getSubjectId()) == null) {
                    object3 = object4;
                }
                if ((object5 = this.$bean) != null && (object5 = ((eu.a)object5).b()) != null && (object5 = ((SubtitleDownloadTable)object5).getId()) != null) {
                    object4 = object5;
                }
                this.label = n10;
                if ((object = object.b((String)object3, (String)object4, this)) == object2) {
                    return object2;
                }
            } else {
                object3 = a.a;
                object = object.getClass().getSimpleName();
                Object object6 = new StringBuilder();
                ((StringBuilder)object6).append((String)object);
                ((StringBuilder)object6).append(" --> saveSelectedFlag() --> saveSelectedFlag -- download");
                object = ((StringBuilder)object6).toString();
                ((a)object3).a((String)object);
                object = DownloadEsHelper.m.a();
                object3 = VideoSubtitleControl.j(this.this$0);
                if (object3 == null || (object3 = ((DownloadBean)object3).getResourceId()) == null) {
                    object3 = object4;
                }
                if ((object6 = this.$bean) != null && (object6 = ((eu.a)object6).b()) != null && (object6 = ((SubtitleDownloadTable)object6).getId()) != null) {
                    object4 = object6;
                }
                this.label = n9;
                if ((object = ((DownloadEsHelper)object).h0((String)object3, (String)object4, this)) == object2) {
                    return object2;
                }
            }
        }
        return Unit.a;
    }
}

