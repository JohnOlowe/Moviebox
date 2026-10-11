package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.b;
import com.transsion.payment.lib.strategy.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1", f = "GoogleStrategy.kt", l = {168}, m = "invokeSuspend")
/* compiled from: source */
final class GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delay;
    final /* synthetic */ Function0<Unit> $function;
    int label;
    final /* synthetic */ GoogleStrategy this$0;

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1", f = "GoogleStrategy.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.payment.lib.strategy.GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(googleStrategy, function0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                g.a.b(googleStrategy, (Boolean) null, (b) null, function0, 3, (Object) null);
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1(GoogleStrategy googleStrategy, long j11, Function0<Unit> function0, Continuation<? super GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1> continuation) {
        super(2, continuation);
        this.this$0 = googleStrategy;
        this.$delay = j11;
        this.$function = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1(this.this$0, this.$delay, this.$function, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            final GoogleStrategy googleStrategy = this.this$0;
            long j11 = this.$delay;
            final Function0<Unit> function0 = this.$function;
            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (googleStrategy.J(j11, r12, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((GoogleStrategy$startConnectPlatform$1$onBillingServiceDisconnected$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
