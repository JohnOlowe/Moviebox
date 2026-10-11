package com.transsnet.downloader.util;

import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4", f = "UGCHistoricalPlayRecordOpenHelper.kt", l = {132}, m = "invokeSuspend")
/* compiled from: source */
final class UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $logTag;
    final /* synthetic */ VideoDetailPlayBean $streamVideo;
    final /* synthetic */ UGCVideoDetailPlayBean $ugcVideo;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, VideoDetailPlayBean videoDetailPlayBean, String str, Continuation<? super UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4> continuation) {
        super(2, continuation);
        this.$ugcVideo = uGCVideoDetailPlayBean;
        this.$streamVideo = videoDetailPlayBean;
        this.$logTag = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4(this.$ugcVideo, this.$streamVideo, this.$logTag, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        UGCHistoricalPlayRecordOpenHelper.a aVar;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            UGCVideoDetailPlayBean uGCVideoDetailPlayBean = this.$ugcVideo;
            if (uGCVideoDetailPlayBean != null) {
                String str = null;
                if (!StringsKt.W(uGCVideoDetailPlayBean.getCollectionId(), UGCVideoDetailPlayBean.SINGLE_VIDEO_PREFIX, false, 2, (Object) null)) {
                    str = this.$ugcVideo.getCollectionId();
                }
                aVar = new UGCHistoricalPlayRecordOpenHelper.a((String) null, (Integer) null, this.$ugcVideo.getUgcVideoId(), this.$ugcVideo.getUgcVideoId(), str, this.$ugcVideo.getType(), this.$ugcVideo.getOps(), this.$ugcVideo.getVideoStyle());
            } else {
                VideoDetailPlayBean videoDetailPlayBean = this.$streamVideo;
                if (videoDetailPlayBean == null) {
                    return Unit.f74408a;
                }
                aVar = new UGCHistoricalPlayRecordOpenHelper.a(videoDetailPlayBean.getSubjectId(), this.$streamVideo.getSubjectType(), this.$streamVideo.getId(), (String) null, (String) null, (String) null, this.$streamVideo.getOps(), (String) null);
            }
            String a11 = aVar.a();
            Integer b11 = aVar.b();
            String c11 = aVar.c();
            String d11 = aVar.d();
            String e11 = aVar.e();
            String f12 = aVar.f();
            String g11 = aVar.g();
            String h11 = aVar.h();
            UGCHistoricalPlayRecordOpenHelper uGCHistoricalPlayRecordOpenHelper = UGCHistoricalPlayRecordOpenHelper.f71878a;
            String str2 = this.$logTag;
            this.label = 1;
            if (uGCHistoricalPlayRecordOpenHelper.f(a11, b11, c11, d11, e11, f12, g11, h11, str2, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCHistoricalPlayRecordOpenHelper$gotoUGCVideoDetail$4) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
