package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1", f = "UGCVideoSubtitleManagerImp.kt", l = {78}, m = "invokeSuspend")
/* compiled from: source */
final class UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $bean;
    final /* synthetic */ boolean $isSuccess;
    int label;
    final /* synthetic */ UGCVideoSubtitleManagerImp this$0;
    final /* synthetic */ UGCVideoSubtitleManagerImp$resDownloadListener$1 this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, DownloadBean downloadBean, boolean z10, UGCVideoSubtitleManagerImp$resDownloadListener$1 uGCVideoSubtitleManagerImp$resDownloadListener$1, Continuation<? super UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCVideoSubtitleManagerImp;
        this.$bean = downloadBean;
        this.$isSuccess = z10;
        this.this$1 = uGCVideoSubtitleManagerImp$resDownloadListener$1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(this.this$0, this.$bean, this.$isSuccess, this.this$1, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp = this.this$0;
            String subtitleResId = this.$bean.getSubtitleResId();
            this.label = 1;
            obj = uGCVideoSubtitleManagerImp.a(subtitleResId, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        if (this.$isSuccess) {
            str = "下载完成";
        } else {
            str = "资源继续下载";
        }
        if (list.isEmpty()) {
            a.C0299a aVar = a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String i12 = this.this$0.f68533c;
            String titleName = this.$bean.getTitleName();
            int ep2 = this.$bean.getEp();
            int se2 = this.$bean.getSe();
            aVar.u(a11, i12 + " " + str + "，数据库为空，执行检测 titleName:" + titleName + ", ep:" + ep2 + " se:" + se2, true);
            UGCVideoSubtitleManagerImp.l(this.this$0, this.$bean, (Function1) null, 2, (Object) null);
        } else if (this.this$1.f(list)) {
            a.C0299a aVar2 = a.f27369a;
            String a12 = com.transsion.baselib.report.a.f52567a.a();
            String i13 = this.this$0.f68533c;
            String titleName2 = this.$bean.getTitleName();
            int ep3 = this.$bean.getEp();
            int se3 = this.$bean.getSe();
            aVar2.u(a12, i13 + " " + str + "，有失败，执行检测 titleName:" + titleName2 + ", ep:" + ep3 + " se:" + se3, true);
            UGCVideoSubtitleManagerImp.l(this.this$0, this.$bean, (Function1) null, 2, (Object) null);
        } else {
            a.C0299a aVar3 = a.f27369a;
            String a13 = com.transsion.baselib.report.a.f52567a.a();
            String i14 = this.this$0.f68533c;
            String titleName3 = this.$bean.getTitleName();
            int ep4 = this.$bean.getEp();
            int se4 = this.$bean.getSe();
            aVar3.u(a13, i14 + " " + str + "，有字幕无需检测 titleName:" + titleName3 + ", ep:" + ep4 + " se:" + se4, true);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
