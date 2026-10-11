package com.transsion.subtitle;

import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subtitle.VideoSubtitleControl$downloadListener$1$onComplete$1", f = "VideoSubtitleControl.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class VideoSubtitleControl$downloadListener$1$onComplete$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SubtitleDownloadTable $stDownloadTable;
    int label;
    final /* synthetic */ VideoSubtitleControl this$0;
    final /* synthetic */ VideoSubtitleControl$downloadListener$1 this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    VideoSubtitleControl$downloadListener$1$onComplete$1(SubtitleDownloadTable subtitleDownloadTable, VideoSubtitleControl videoSubtitleControl, VideoSubtitleControl$downloadListener$1 videoSubtitleControl$downloadListener$1, Continuation<? super VideoSubtitleControl$downloadListener$1$onComplete$1> continuation) {
        super(2, continuation);
        this.$stDownloadTable = subtitleDownloadTable;
        this.this$0 = videoSubtitleControl;
        this.this$1 = videoSubtitleControl$downloadListener$1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoSubtitleControl$downloadListener$1$onComplete$1(this.$stDownloadTable, this.this$0, this.this$1, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            String resourceId = this.$stDownloadTable.getResourceId();
            DownloadBean j11 = this.this$0.f66871p;
            if (j11 != null) {
                str = j11.getSubtitleResId();
            } else {
                str = null;
            }
            if (!TextUtils.equals(resourceId, str)) {
                a aVar = a.f66886a;
                String simpleName = this.this$0.getClass().getSimpleName();
                aVar.a(simpleName + " --> onComplete() --> 字幕下载成功，不是当前视频，不做处理");
                return Unit.f74408a;
            }
            Function1 n11 = this.this$0.f66865j;
            if (n11 != null) {
                n11.invoke(Utils.a().getString(R$string.subtitle_downloaded_successfully));
            }
            a aVar2 = new a(this.$stDownloadTable);
            Function3 r11 = this.this$0.f66862g;
            String lanName = this.$stDownloadTable.getLanName();
            if (lanName == null) {
                lanName = "";
            }
            String lan = this.$stDownloadTable.getLan();
            if (lan == null) {
                lan = "";
            }
            r11.invoke(lanName, lan, Boxing.d(this.$stDownloadTable.getType()));
            if (this.this$0.G) {
                this.this$1.e(aVar2);
            } else {
                this.this$1.h(aVar2);
            }
            if (aVar2.b().isSetImmediately()) {
                this.this$0.W(aVar2);
            }
            this.this$1.g();
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            for (a aVar3 : this.this$0.f66867l) {
                if (Intrinsics.c(aVar3.b().getId(), aVar2.b().getId())) {
                    booleanRef.element = false;
                    aVar3.h(aVar2.b());
                }
            }
            if (booleanRef.element) {
                aVar2.l(true);
                aVar2.b().setStatus(5);
                this.this$0.f66867l.add(aVar2);
                this.this$0.f66864i.invoke(this.this$0.f66867l);
                a aVar4 = a.f66886a;
                String simpleName2 = this.this$0.getClass().getSimpleName();
                aVar4.a(simpleName2 + " --> handleSetImmediately() --> 搜索字幕下载处理");
            }
            String string = b.f1681a.b().getString("k_subtitle_language", "");
            if (aVar2.b().isSetImmediately() || string == null || string.length() == 0) {
                this.this$0.a0(aVar2);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((VideoSubtitleControl$downloadListener$1$onComplete$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
