package com.transsion.ad.ps.attribution;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import oi.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.ps.attribution.AttributionConsumeManager$consume$1", f = "AttributionConsumeManager.kt", l = {42, 49}, m = "invokeSuspend")
/* compiled from: source */
final class AttributionConsumeManager$consume$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    AttributionConsumeManager$consume$1(Continuation<? super AttributionConsumeManager$consume$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AttributionConsumeManager$consume$1 attributionConsumeManager$consume$1 = new AttributionConsumeManager$consume$1(continuation);
        attributionConsumeManager$consume$1.L$0 = obj;
        return attributionConsumeManager$consume$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            Result.Companion companion = Result.Companion;
            AttributionConsumeManager attributionConsumeManager = AttributionConsumeManager.f51535c;
            this.label = 1;
            if (attributionConsumeManager.q(this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else if (i11 == 2) {
            ResultKt.b(obj);
            AttributionConsumeManager.f51535c.p();
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            a aVar = a.f62864a;
            String e11 = AttributionConsumeManager.f51535c.e();
            a.k(aVar, e11 + " --> consume() --> it = " + r102, 6, false, 4, (Object) null);
            this.label = 2;
            if (u0.a(10000, this) == f11) {
                return f11;
            }
            AttributionConsumeManager.f51535c.p();
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AttributionConsumeManager$consume$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
