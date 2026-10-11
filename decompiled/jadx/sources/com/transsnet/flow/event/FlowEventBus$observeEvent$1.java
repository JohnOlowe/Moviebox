package com.transsnet.flow.event;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.flow.event.FlowEventBus$observeEvent$1", f = "FlowEventBus.kt", l = {51}, m = "invokeSuspend")
/* compiled from: source */
final class FlowEventBus$observeEvent$1 extends SuspendLambda implements Function2<n0, Continuation<?>, Object> {
    final /* synthetic */ i0 $dispatcher;
    final /* synthetic */ String $eventName;
    final /* synthetic */ boolean $isSticky;
    final /* synthetic */ Function1<T, Unit> $onReceived;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FlowEventBus this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FlowEventBus$observeEvent$1(FlowEventBus flowEventBus, String str, boolean z10, i0 i0Var, Function1<? super T, Unit> function1, Continuation<? super FlowEventBus$observeEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = flowEventBus;
        this.$eventName = str;
        this.$isSticky = z10;
        this.$dispatcher = i0Var;
        this.$onReceived = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowEventBus$observeEvent$1 flowEventBus$observeEvent$1 = new FlowEventBus$observeEvent$1(this.this$0, this.$eventName, this.$isSticky, this.$dispatcher, this.$onReceived, continuation);
        flowEventBus$observeEvent$1.L$0 = obj;
        return flowEventBus$observeEvent$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            final n0 n0Var = (n0) this.L$0;
            x0 access$getEventFlow = this.this$0.getEventFlow(this.$eventName, this.$isSticky);
            final i0 i0Var = this.$dispatcher;
            final FlowEventBus flowEventBus = this.this$0;
            final Function1<T, Unit> function1 = this.$onReceived;
            AnonymousClass1 r32 = new c() {

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "com.transsnet.flow.event.FlowEventBus$observeEvent$1$1$1", f = "FlowEventBus.kt", l = {}, m = "invokeSuspend")
                /* renamed from: com.transsnet.flow.event.FlowEventBus$observeEvent$1$1$1  reason: invalid class name */
                /* compiled from: source */
                static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
                    int label;

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(flowEventBus, obj, function1, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.f();
                        if (this.label == 0) {
                            ResultKt.b(obj);
                            flowEventBus.invokeReceived(obj, function1);
                            return Unit.f74408a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
                    }
                }

                public final Object emit(final Object obj, Continuation continuation) {
                    n0 n0Var = n0Var;
                    i0 i0Var = i0Var;
                    final FlowEventBus flowEventBus = flowEventBus;
                    final Function1 function1 = function1;
                    t1 unused = k.d(n0Var, i0Var, (CoroutineStart) null, new AnonymousClass1((Continuation<? super AnonymousClass1>) null), 2, (Object) null);
                    return Unit.f74408a;
                }
            };
            this.label = 1;
            if (access$getEventFlow.a(r32, this) == f11) {
                return f11;
            }
        } else if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(n0 n0Var, Continuation<?> continuation) {
        return ((FlowEventBus$observeEvent$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
