package com.transsion.baselib.net;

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
@DebugMetadata(c = "com.transsion.baselib.net.LaunchWithErrorHandlerKt$launchWithCatch$2", f = "LaunchWithErrorHandler.kt", l = {52, 54}, m = "invokeSuspend")
/* compiled from: source */
final class LaunchWithErrorHandlerKt$launchWithCatch$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<n0, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ Function2<Throwable, Continuation<? super Unit>, Object> $onError;
    final /* synthetic */ StackTraceElement[] $stack;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LaunchWithErrorHandlerKt$launchWithCatch$2(Function2<? super n0, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function22, StackTraceElement[] stackTraceElementArr, Continuation<? super LaunchWithErrorHandlerKt$launchWithCatch$2> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$onError = function22;
        this.$stack = stackTraceElementArr;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LaunchWithErrorHandlerKt$launchWithCatch$2 launchWithErrorHandlerKt$launchWithCatch$2 = new LaunchWithErrorHandlerKt$launchWithCatch$2(this.$block, this.$onError, this.$stack, continuation);
        launchWithErrorHandlerKt$launchWithCatch$2.L$0 = obj;
        return launchWithErrorHandlerKt$launchWithCatch$2;
    }

    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        String str;
        Throwable th3;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            Function2<n0, Continuation<? super Unit>, Object> function2 = this.$block;
            this.label = 1;
            if (function2.invoke(n0Var, this) == f11) {
                return f11;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th4) {
                th2 = th4;
                Function2<Throwable, Continuation<? super Unit>, Object> function22 = this.$onError;
                if (function22 != null) {
                    this.L$0 = th2;
                    this.label = 2;
                    if (function22.invoke(th2, this) == f11) {
                        return f11;
                    }
                    th3 = th2;
                }
            }
            return Unit.f74408a;
        } else if (i11 == 2) {
            th3 = (Throwable) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        th2 = th3;
        StackTraceElement[] stackTraceElementArr = this.$stack;
        if (stackTraceElementArr.length > 3) {
            str = stackTraceElementArr[3].getClassName() + "$" + this.$stack[3].getMethodName();
        } else {
            str = "";
        }
        LaunchWithErrorHandlerKt.e(th2, str);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LaunchWithErrorHandlerKt$launchWithCatch$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
