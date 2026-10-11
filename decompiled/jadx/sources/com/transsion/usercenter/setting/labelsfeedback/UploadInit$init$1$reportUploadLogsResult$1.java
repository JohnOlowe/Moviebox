package com.transsion.usercenter.setting.labelsfeedback;

import bh.b;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;
import okhttp3.RequestBody;
import yw.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.setting.labelsfeedback.UploadInit$init$1$reportUploadLogsResult$1", f = "UploadInit.kt", l = {73}, m = "invokeSuspend")
/* compiled from: source */
final class UploadInit$init$1$reportUploadLogsResult$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<LoggerBean, Unit> $callback;
    final /* synthetic */ JsonObject $json;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UploadInit$init$1$reportUploadLogsResult$1(JsonObject jsonObject, Function1<? super LoggerBean, Unit> function1, Continuation<? super UploadInit$init$1$reportUploadLogsResult$1> continuation) {
        super(2, continuation);
        this.$json = jsonObject;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UploadInit$init$1$reportUploadLogsResult$1(this.$json, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Function1<LoggerBean, Unit> function1;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            b.a aVar = b.f21719a;
            String jsonElement = this.$json.toString();
            Intrinsics.g(jsonElement, "toString(...)");
            RequestBody a11 = aVar.a(jsonElement);
            if (a11 != null) {
                Function1<LoggerBean, Unit> function12 = this.$callback;
                a d11 = UploadInit.f69527a.f();
                this.L$0 = function12;
                this.label = 1;
                Object b11 = a.C0857a.b(d11, (String) null, a11, this, 1, (Object) null);
                if (b11 == f11) {
                    return f11;
                }
                function1 = function12;
                obj = b11;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            function1 = (Function1) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        a.C0299a aVar2 = lg.a.f27369a;
        String code = baseDto.getCode();
        a.C0299a.f(aVar2, "UploadLoggerManager", "reportUploadLogsResult code=" + code, false, 4, (Object) null);
        function1.invoke(baseDto.getData());
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UploadInit$init$1$reportUploadLogsResult$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
