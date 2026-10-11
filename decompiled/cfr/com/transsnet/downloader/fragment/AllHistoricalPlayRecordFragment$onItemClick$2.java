/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AllHistoricalPlayRecordFragment$onItemClick$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ VideoDetailPlayBean $streamVideo;
    final /* synthetic */ UGCVideoDetailPlayBean $ugcVideo;
    int label;

    AllHistoricalPlayRecordFragment$onItemClick$2(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        this.$ugcVideo = uGCVideoDetailPlayBean;
        this.$streamVideo = videoDetailPlayBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.$ugcVideo;
        VideoDetailPlayBean videoDetailPlayBean = this.$streamVideo;
        object = new AllHistoricalPlayRecordFragment$onItemClick$2(uGCVideoDetailPlayBean, videoDetailPlayBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AllHistoricalPlayRecordFragment$onItemClick$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AllHistoricalPlayRecordFragment$onItemClick$2)object).invokeSuspend(object2);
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
            object = UGCHistoricalPlayRecordOpenHelper.a;
            UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.$ugcVideo;
            VideoDetailPlayBean videoDetailPlayBean = this.$streamVideo;
            this.label = n9;
            String string2 = "AllHistoricalPlayRecordFragment";
            object = ((UGCHistoricalPlayRecordOpenHelper)object).d(uGCVideoDetailPlayBean, videoDetailPlayBean, string2, this);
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

