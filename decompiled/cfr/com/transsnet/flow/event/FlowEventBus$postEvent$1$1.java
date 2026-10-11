/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class FlowEventBus$postEvent$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ x0 $flow;
    final /* synthetic */ long $timeMillis;
    final /* synthetic */ Object $value;
    int label;

    FlowEventBus$postEvent$1$1(long l8, x0 x02, Object object, Continuation continuation) {
        this.$timeMillis = l8;
        this.$flow = x02;
        this.$value = object;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        long l8 = this.$timeMillis;
        x0 x02 = this.$flow;
        Object object2 = this.$value;
        object = new FlowEventBus$postEvent$1$1(l8, x02, object2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FlowEventBus$postEvent$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FlowEventBus$postEvent$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            int n8;
            Object object2;
            block6: {
                int n9;
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n9) break block3;
                            if (n10 != n8) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                long l8 = this.$timeMillis;
                this.label = n9;
                object = u0.a(l8, this);
                if (object == object2) {
                    return object2;
                }
            }
            object = this.$flow;
            Object object3 = this.$value;
            this.label = n8;
            object = object.emit(object3, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

