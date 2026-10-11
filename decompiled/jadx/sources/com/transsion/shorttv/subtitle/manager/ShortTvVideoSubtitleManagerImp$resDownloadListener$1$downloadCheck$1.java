package com.transsion.shorttv.subtitle.manager;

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
import ts.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1", f = "ShortTvVideoSubtitleManagerImp.kt", l = {82}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    final /* synthetic */ boolean $isSuccess;
    int label;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp this$0;
    final /* synthetic */ ShortTvVideoSubtitleManagerImp$resDownloadListener$1 this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, a aVar, boolean z10, ShortTvVideoSubtitleManagerImp$resDownloadListener$1 shortTvVideoSubtitleManagerImp$resDownloadListener$1, Continuation<? super ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvVideoSubtitleManagerImp;
        this.$bean = aVar;
        this.$isSuccess = z10;
        this.this$1 = shortTvVideoSubtitleManagerImp$resDownloadListener$1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1(this.this$0, this.$bean, this.$isSuccess, this.this$1, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp = this.this$0;
            String g11 = this.$bean.g();
            this.label = 1;
            obj = shortTvVideoSubtitleManagerImp.a(g11, this);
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
            a.C0299a aVar = lg.a.f27369a;
            String k11 = this.this$0.f65292c;
            String h11 = this.$bean.h();
            int a11 = this.$bean.a();
            int c11 = this.$bean.c();
            aVar.u("short_tv_subtitle", k11 + " " + str + "，数据库为空，执行检测 titleName:" + h11 + ", ep:" + a11 + " se:" + c11, true);
            ShortTvVideoSubtitleManagerImp.n(this.this$0, this.$bean, (Function1) null, 2, (Object) null);
        } else if (this.this$1.f(list)) {
            a.C0299a aVar2 = lg.a.f27369a;
            String k12 = this.this$0.f65292c;
            String h12 = this.$bean.h();
            int a12 = this.$bean.a();
            int c12 = this.$bean.c();
            aVar2.u("short_tv_subtitle", k12 + " " + str + "，有失败，执行检测 titleName:" + h12 + ", ep:" + a12 + " se:" + c12, true);
            ShortTvVideoSubtitleManagerImp.n(this.this$0, this.$bean, (Function1) null, 2, (Object) null);
        } else {
            a.C0299a aVar3 = lg.a.f27369a;
            String k13 = this.this$0.f65292c;
            String h13 = this.$bean.h();
            int a13 = this.$bean.a();
            int c13 = this.$bean.c();
            aVar3.u("short_tv_subtitle", k13 + " " + str + "，有字幕无需检测 titleName:" + h13 + ", ep:" + a13 + " se:" + c13, true);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvVideoSubtitleManagerImp$resDownloadListener$1$downloadCheck$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
