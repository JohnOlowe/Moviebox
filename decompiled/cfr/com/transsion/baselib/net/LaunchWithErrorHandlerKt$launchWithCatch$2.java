/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.net;

import com.transsion.baselib.net.LaunchWithErrorHandlerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LaunchWithErrorHandlerKt$launchWithCatch$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function2 $block;
    final /* synthetic */ Function2 $onError;
    final /* synthetic */ StackTraceElement[] $stack;
    private /* synthetic */ Object L$0;
    int label;

    LaunchWithErrorHandlerKt$launchWithCatch$2(Function2 function2, Function2 function22, StackTraceElement[] stackTraceElementArray, Continuation continuation) {
        this.$block = function2;
        this.$onError = function22;
        this.$stack = stackTraceElementArray;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function2 function2 = this.$block;
        Function2 function22 = this.$onError;
        StackTraceElement[] stackTraceElementArray = this.$stack;
        LaunchWithErrorHandlerKt$launchWithCatch$2 launchWithErrorHandlerKt$launchWithCatch$2 = new LaunchWithErrorHandlerKt$launchWithCatch$2(function2, function22, stackTraceElementArray, continuation);
        launchWithErrorHandlerKt$launchWithCatch$2.L$0 = object;
        return launchWithErrorHandlerKt$launchWithCatch$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LaunchWithErrorHandlerKt$launchWithCatch$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LaunchWithErrorHandlerKt$launchWithCatch$2)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        int n8;
        int n9;
        Object object3;
        block14: {
            block12: {
                Throwable throwable2;
                block13: {
                    int n10;
                    block10: {
                        block11: {
                            object3 = IntrinsicsKt.f();
                            n9 = this.label;
                            n8 = 2;
                            n10 = 1;
                            if (n9 == 0) break block10;
                            if (n9 == n10) break block11;
                            if (n9 != n8) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            object3 = (Throwable)this.L$0;
                            ResultKt.b(object);
                            break block12;
                        }
                        try {
                            ResultKt.b(object);
                            return Unit.a;
                        }
                        catch (Throwable throwable2) {}
                        break block13;
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    {
                        Function2 function2 = this.$block;
                        this.label = n10;
                        object = function2.invoke(object, this);
                        if (object != object3) return Unit.a;
                        return object3;
                    }
                }
                object2 = this.$onError;
                if (object2 == null) break block14;
                this.L$0 = throwable2;
                this.label = n8;
                if ((object2 = object2.invoke(throwable2, this)) == object3) {
                    return object3;
                }
                object3 = throwable2;
            }
            object = object3;
        }
        if ((n9 = ((StackTraceElement[])(object3 = this.$stack)).length) > (n8 = 3)) {
            object3 = object3[n8].getClassName();
            object2 = this.$stack[n8].getMethodName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append("$");
            stringBuilder.append((String)object2);
            object3 = stringBuilder.toString();
        } else {
            object3 = "";
        }
        LaunchWithErrorHandlerKt.a((Throwable)object, (String)object3);
        return Unit.a;
    }
}

