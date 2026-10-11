package com.transsion.subtitle;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsnet.downloader.manager.DownloadEsHelper;
import eu.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subtitle.VideoSubtitleControl$saveSelectedFlag$1", f = "VideoSubtitleControl.kt", l = {848, 853}, m = "invokeSuspend")
/* compiled from: source */
final class VideoSubtitleControl$saveSelectedFlag$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VideoSubtitleControl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoSubtitleControl$saveSelectedFlag$1(VideoSubtitleControl videoSubtitleControl, a aVar, Continuation<? super VideoSubtitleControl$saveSelectedFlag$1> continuation) {
        super(2, continuation);
        this.this$0 = videoSubtitleControl;
        this.$bean = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VideoSubtitleControl$saveSelectedFlag$1 videoSubtitleControl$saveSelectedFlag$1 = new VideoSubtitleControl$saveSelectedFlag$1(this.this$0, this.$bean, continuation);
        videoSubtitleControl$saveSelectedFlag$1.L$0 = obj;
        return videoSubtitleControl$saveSelectedFlag$1;
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        SubtitleDownloadTable b11;
        String id2;
        String str2;
        SubtitleDownloadTable b12;
        String id3;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            DownloadBean j11 = this.this$0.f66871p;
            String str3 = "";
            if (j11 == null || !j11.isStreamVideoDetail()) {
                a aVar = a.f66886a;
                String simpleName = n0Var.getClass().getSimpleName();
                aVar.a(simpleName + " --> saveSelectedFlag() --> saveSelectedFlag -- download");
                DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
                DownloadBean j12 = this.this$0.f66871p;
                if (j12 == null || (str = j12.getResourceId()) == null) {
                    str = str3;
                }
                a aVar2 = this.$bean;
                if (!(aVar2 == null || (b11 = aVar2.b()) == null || (id2 = b11.getId()) == null)) {
                    str3 = id2;
                }
                this.label = 2;
                if (a11.h0(str, str3, this) == f11) {
                    return f11;
                }
            } else {
                a aVar3 = a.f66886a;
                String simpleName2 = n0Var.getClass().getSimpleName();
                aVar3.a(simpleName2 + " --> saveSelectedFlag() --> saveSelectedFlag -- dash");
                VideoDetailPlayDao v11 = this.this$0.H();
                DownloadBean j13 = this.this$0.f66871p;
                if (j13 == null || (str2 = j13.getSubjectId()) == null) {
                    str2 = str3;
                }
                a aVar4 = this.$bean;
                if (!(aVar4 == null || (b12 = aVar4.b()) == null || (id3 = b12.getId()) == null)) {
                    str3 = id3;
                }
                this.label = 1;
                if (v11.b(str2, str3, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1 || i11 == 2) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoSubtitleControl$saveSelectedFlag$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
