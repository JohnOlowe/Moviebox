package com.transsion.usercenter.setting.labelsfeedback;

import com.transsion.upload.bean.LoggerBean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$reportUploadLogsResult$2", f = "UploadInit.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class UploadInit$init$1$reportUploadLogsResult$2 extends SuspendLambda implements Function2<Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<LoggerBean, Unit> $callback;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UploadInit$init$1$reportUploadLogsResult$2(Function1<? super LoggerBean, Unit> function1, Continuation<? super UploadInit$init$1$reportUploadLogsResult$2> continuation) {
        super(2, continuation);
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UploadInit$init$1$reportUploadLogsResult$2 uploadInit$init$1$reportUploadLogsResult$2 = new UploadInit$init$1$reportUploadLogsResult$2(this.$callback, continuation);
        uploadInit$init$1$reportUploadLogsResult$2.L$0 = obj;
        return uploadInit$init$1$reportUploadLogsResult$2;
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.C0299a.f(a.f27369a, "UploadLoggerManager", ((Throwable) this.L$0).toString(), false, 4, (Object) null);
            this.$callback.invoke((Object) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(Throwable th2, Continuation<? super Unit> continuation) {
        return ((UploadInit$init$1$reportUploadLogsResult$2) create(th2, continuation)).invokeSuspend(Unit.f74408a);
    }
}
