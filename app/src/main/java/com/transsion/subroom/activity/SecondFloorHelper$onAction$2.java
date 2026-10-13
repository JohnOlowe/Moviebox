package com.transsion.subroom.activity;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subroom.activity.SecondFloorHelper$onAction$2", f = "SecondFloorHelper.kt", l = {217}, m = "invokeSuspend")
/* compiled from: source */
final class SecondFloorHelper$onAction$2 extends SuspendLambda implements Function2<n0, Continuation, Object> {
    int label;
    final /* synthetic */ SecondFloorHelper this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.subroom.activity.SecondFloorHelper$onAction$2$1", f = "SecondFloorHelper.kt", l = {224}, m = "invokeSuspend")
    /* renamed from: com.transsion.subroom.activity.SecondFloorHelper$onAction$2$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation, Object> {
        int label;
        final SecondFloorHelper secondFloorHelper2;
        AnonymousClass1(SecondFloorHelper s, Continuation c) { super(2, c); this.secondFloorHelper2 = s; }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(secondFloorHelper2, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                long n11 = secondFloorHelper2.M();
                this.label = 1;
                if (u0.a(n11, this) == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            SecondFloorHelper.H(secondFloorHelper2, false, 1, (Object) null);
            return Unit.a;
        }

        public final Object invoke(n0 n0Var, Continuation continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SecondFloorHelper$onAction$2(SecondFloorHelper secondFloorHelper, Continuation continuation) {
        super(2, continuation);
        this.this$0 = secondFloorHelper;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new SecondFloorHelper$onAction$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            long l11 = this.this$0.b;
            this.label = 1;
            if (u0.a(l11, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.F();
        this.this$0.a.k.hoverHalfTrigger(this.this$0.K());
        SecondFloorHelper secondFloorHelper = this.this$0;
        n0 p11 = secondFloorHelper.l;
        final SecondFloorHelper secondFloorHelper2 = this.this$0;
        secondFloorHelper.o = kotlinx.coroutines.i.d(p11, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(secondFloorHelper2, (Continuation) null), 3, (Object) null);
        return Unit.a;
    }

    public final Object invoke(n0 n0Var, Continuation continuation) {
        return ((SecondFloorHelper$onAction$2) create(n0Var, continuation)).invokeSuspend(Unit.a);
    }
}
