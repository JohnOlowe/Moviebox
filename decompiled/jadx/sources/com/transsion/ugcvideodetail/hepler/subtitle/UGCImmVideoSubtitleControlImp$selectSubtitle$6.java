package com.transsion.ugcvideodetail.hepler.subtitle;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import eu.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$selectSubtitle$6", f = "UGCImmVideoSubtitleControlImp.kt", l = {401}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoSubtitleControlImp$selectSubtitle$6 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoSubtitleControlImp$selectSubtitle$6(a aVar, UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, Continuation<? super UGCImmVideoSubtitleControlImp$selectSubtitle$6> continuation) {
        super(2, continuation);
        this.$bean = aVar;
        this.this$0 = uGCImmVideoSubtitleControlImp;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoSubtitleControlImp$selectSubtitle$6(this.$bean, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        SubtitleDownloadTable b11;
        String id2;
        UGCImmVideo r11;
        UGCVideo ugcVideo;
        String ugcVideoId;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a aVar = this.$bean;
            if (!(aVar == null || (b11 = aVar.b()) == null || (id2 = b11.getId()) == null || (r11 = this.this$0.f68511f) == null || (ugcVideo = r11.getUgcVideo()) == null || (ugcVideoId = ugcVideo.getUgcVideoId()) == null)) {
                AppDatabase.g1 g1Var = AppDatabase.f1616p;
                Application a11 = Utils.a();
                Intrinsics.g(a11, "getApp(...)");
                UGCVideoDetailPlayDao C1 = g1Var.b(a11).C1();
                this.label = 1;
                if (C1.b(ugcVideoId, id2, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCImmVideoSubtitleControlImp$selectSubtitle$6) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
