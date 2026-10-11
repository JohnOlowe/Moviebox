/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.helper;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.subtitle.VideoSubtitleControl;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import nh.m;

final class LongVodSubtitleHelper$loadFromDB$1$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $bean;
    final /* synthetic */ List $list;
    int label;
    final /* synthetic */ LongVodSubtitleHelper this$0;

    LongVodSubtitleHelper$loadFromDB$1$3(List list2, LongVodSubtitleHelper longVodSubtitleHelper, DownloadBean downloadBean, Continuation continuation) {
        this.$list = list2;
        this.this$0 = longVodSubtitleHelper;
        this.$bean = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$list;
        LongVodSubtitleHelper longVodSubtitleHelper = this.this$0;
        DownloadBean downloadBean = this.$bean;
        object = new LongVodSubtitleHelper$loadFromDB$1$3(list2, longVodSubtitleHelper, downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodSubtitleHelper$loadFromDB$1$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodSubtitleHelper$loadFromDB$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            boolean bl;
            ResultKt.b(object);
            object = this.$list;
            if (object != null && !(bl = object.isEmpty())) {
                LongVodSubtitleHelper.B(this.this$0).clear();
                object = LongVodSubtitleHelper.B(this.this$0);
                object2 = this.$list;
                object.addAll(object2);
                object = LongVodSubtitleHelper.A(this.this$0);
                object2 = this.$list;
                ((VideoSubtitleControl)object).h0((List)object2);
            }
            if (bl = ((m)(object = m.a)).e()) {
                object = this.this$0;
                object2 = this.$bean;
                LongVodSubtitleHelper.y((LongVodSubtitleHelper)object, (DownloadBean)object2);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

