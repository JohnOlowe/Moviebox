package com.transsion.shorttv.subtitle;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import ts.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.subtitle.ShortTVSubtitleControlImp$downloadListener$1$onComplete$1", f = "ShortTVSubtitleControlImp.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVSubtitleControlImp$downloadListener$1$onComplete$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SubtitleDownloadTable $stDownloadTable;
    int label;
    final /* synthetic */ ShortTVSubtitleControlImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVSubtitleControlImp$downloadListener$1$onComplete$1(ShortTVSubtitleControlImp shortTVSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation<? super ShortTVSubtitleControlImp$downloadListener$1$onComplete$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTVSubtitleControlImp;
        this.$stDownloadTable = subtitleDownloadTable;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVSubtitleControlImp$downloadListener$1$onComplete$1(this.this$0, this.$stDownloadTable, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object obj3;
        Object obj4;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            if (!Intrinsics.c(this.this$0.f65269e.f(), this.$stDownloadTable.getResourceId())) {
                a.C0299a.g(a.f27369a, this.this$0.f65271g + " --> onComplete() --> 字幕下载成功，不是当前视频，不做处理", false, 2, (Object) null);
                return Unit.f74408a;
            }
            List list = (List) this.this$0.f65272h.d().f();
            if (list == null) {
                list = new ArrayList();
            }
            Iterable iterable = list;
            SubtitleDownloadTable subtitleDownloadTable = this.$stDownloadTable;
            Iterator it = iterable.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                b bVar = (b) obj2;
                if (Intrinsics.c(bVar.a().getId(), subtitleDownloadTable.getId()) && bVar.a().getResourceStreamType() == subtitleDownloadTable.getResourceStreamType()) {
                    break;
                }
            }
            SubtitleDownloadTable subtitleDownloadTable2 = this.$stDownloadTable;
            ShortTVSubtitleControlImp shortTVSubtitleControlImp = this.this$0;
            b bVar2 = (b) obj2;
            if (bVar2 != null) {
                bVar2.e(subtitleDownloadTable2);
            } else {
                b bVar3 = new b(subtitleDownloadTable2);
                list.add(bVar3);
                shortTVSubtitleControlImp.f65272h.d().q(list);
                shortTVSubtitleControlImp.f65267c.K.setSubtitlePath(subtitleDownloadTable2.getPath(), us.a.b(bVar3));
            }
            SubtitleDownloadTable subtitleDownloadTable3 = this.$stDownloadTable;
            Iterator it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it2.next();
                if (Intrinsics.c(((b) obj3).a().getId(), subtitleDownloadTable3.getId())) {
                    break;
                }
            }
            b bVar4 = (b) obj3;
            if (bVar4 == null) {
                bVar4 = new b(this.$stDownloadTable);
            }
            if (Intrinsics.c(this.this$0.f65272h.f().f(), Boxing.a(true))) {
                bVar4.f(false);
            } else if (this.$stDownloadTable.isAutoDownload()) {
                String string = d.f67180a.b().getString("k_subtitle_select_lan", (String) null);
                Iterator it3 = iterable.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        obj4 = null;
                        break;
                    }
                    obj4 = it3.next();
                    if (Intrinsics.c(((b) obj4).a().getLan(), string)) {
                        break;
                    }
                }
                if (((b) obj4) == null || string == null || string.length() == 0 || Intrinsics.c(string, this.$stDownloadTable.getLan())) {
                    bVar4.f(true);
                }
            } else {
                bVar4.f(true);
            }
            a.C0299a.q(a.f27369a, this.this$0.f65271g + " --> onComplete() --> 字幕下载成功：" + this.$stDownloadTable.getName() + "," + this.$stDownloadTable.getLanName() + ", isSelect:" + bVar4.d(), false, 2, (Object) null);
            this.this$0.f65267c.K.setSubtitlePath(this.$stDownloadTable.getPath(), us.a.b(bVar4));
            if (bVar4.d()) {
                this.this$0.h(bVar4);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVSubtitleControlImp$downloadListener$1$onComplete$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
