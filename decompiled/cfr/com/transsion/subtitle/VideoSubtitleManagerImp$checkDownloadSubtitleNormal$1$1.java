/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.VideoSubtitleManagerImp;
import hu.c;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    final /* synthetic */ boolean $hasSubtitle;
    final /* synthetic */ Function1 $resultCallback;
    int label;
    final /* synthetic */ VideoSubtitleManagerImp this$0;

    VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1(Function1 function1, boolean bl, VideoSubtitleManagerImp videoSubtitleManagerImp, DownloadBean downloadBean, Continuation continuation) {
        this.$resultCallback = function1;
        this.$hasSubtitle = bl;
        this.this$0 = videoSubtitleManagerImp;
        this.$bean = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$resultCallback;
        boolean bl = this.$hasSubtitle;
        VideoSubtitleManagerImp videoSubtitleManagerImp = this.this$0;
        DownloadBean downloadBean = this.$bean;
        object = new VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1(function1, bl, videoSubtitleManagerImp, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            boolean bl2;
            ResultKt.b(iterator);
            iterator = this.$resultCallback;
            if (iterator != null) {
                boolean bl3 = this.$hasSubtitle;
                Boolean bl4 = Boxing.a(bl3);
                iterator.invoke(bl4);
            }
            iterator = VideoSubtitleManagerImp.r(this.this$0);
            boolean bl5 = this.$hasSubtitle;
            DownloadBean downloadBean = this.$bean;
            iterator = iterator.iterator();
            while (bl2 = iterator.hasNext()) {
                c c9 = (c)iterator.next();
                c9.J(bl5, downloadBean);
            }
            return Unit.a;
        }
        iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
        throw iterator;
    }
}

