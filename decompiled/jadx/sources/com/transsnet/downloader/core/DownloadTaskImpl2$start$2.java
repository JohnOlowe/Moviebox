package com.transsnet.downloader.core;

import com.transsnet.downloader.core.task.c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.core.DownloadTaskImpl2$start$2", f = "DownloadTaskImpl2.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTaskImpl2$start$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTaskImpl2$start$2(DownloadTaskImpl2 downloadTaskImpl2, Continuation<? super DownloadTaskImpl2$start$2> continuation) {
        super(2, continuation);
        this.this$0 = downloadTaskImpl2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTaskImpl2$start$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            String name = this.this$0.f70681c.getName();
            aVar.p("download", new String[]{"DownloadTask2 has task, name = " + name}, true);
            c k11 = this.this$0.f70683e;
            if (k11 != null) {
                k11.c(this.this$0.f70681c, false);
            }
            this.this$0.u();
            this.this$0.f70679a.a(this.this$0.f70681c);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadTaskImpl2$start$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
