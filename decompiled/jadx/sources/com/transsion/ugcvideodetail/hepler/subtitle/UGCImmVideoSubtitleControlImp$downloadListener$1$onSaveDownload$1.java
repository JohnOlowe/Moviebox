package com.transsion.ugcvideodetail.hepler.subtitle;

import androidx.lifecycle.b0;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1", f = "UGCImmVideoSubtitleControlImp.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SubtitleDownloadTable $bean;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation<? super UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCImmVideoSubtitleControlImp;
        this.$bean = subtitleDownloadTable;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1(this.this$0, this.$bean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        Object obj2;
        b0 d11;
        b0 d12;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a s11 = this.this$0.f68510e;
            if (s11 == null || (d12 = s11.d()) == null || (list = (List) d12.f()) == null) {
                list = new ArrayList();
            }
            SubtitleDownloadTable subtitleDownloadTable = this.$bean;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                a aVar = (a) obj2;
                if (Intrinsics.c(aVar.b().getId(), subtitleDownloadTable.getId()) && aVar.b().getResourceStreamType() == subtitleDownloadTable.getResourceStreamType()) {
                    break;
                }
            }
            SubtitleDownloadTable subtitleDownloadTable2 = this.$bean;
            UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.this$0;
            if (((a) obj2) == null) {
                a aVar2 = new a(subtitleDownloadTable2);
                list.add(aVar2);
                a s12 = uGCImmVideoSubtitleControlImp.f68510e;
                if (!(s12 == null || (d11 = s12.d()) == null)) {
                    d11.q(list);
                }
                uGCImmVideoSubtitleControlImp.f68509d.setSubtitlePath(subtitleDownloadTable2.getPath(), e.b(aVar2));
                a.C0299a aVar3 = lg.a.f27369a;
                String q11 = uGCImmVideoSubtitleControlImp.f68513h;
                int size = list.size();
                String name = subtitleDownloadTable2.getName();
                String lanName = subtitleDownloadTable2.getLanName();
                a.C0299a.f(aVar3, q11, " onSaveDownload() --> " + size + ",  设置字幕：" + name + "," + lanName, false, 4, (Object) null);
            }
            a.C0299a.f(lg.a.f27369a, this.this$0.f68513h, " onSaveDownload() --> 添加到数据库", false, 4, (Object) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCImmVideoSubtitleControlImp$downloadListener$1$onSaveDownload$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
