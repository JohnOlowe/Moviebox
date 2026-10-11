package com.transsion.mbtools;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.transsion.mbtools.CalendarRemindUtils$saveMd5$1", f = "CalendarRemindUtils.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class CalendarRemindUtils$saveMd5$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    CalendarRemindUtils$saveMd5$1(Continuation<? super CalendarRemindUtils$saveMd5$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarRemindUtils$saveMd5$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            CalendarRemindUtils.f55173a.h().putString("calendar_md5_list", String.valueOf(CalendarRemindUtils.f55174b));
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((CalendarRemindUtils$saveMd5$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
