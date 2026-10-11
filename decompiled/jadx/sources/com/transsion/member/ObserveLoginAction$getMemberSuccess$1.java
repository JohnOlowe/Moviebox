package com.transsion.member;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import zm.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.ObserveLoginAction$getMemberSuccess$1", f = "ObserveLoginAction.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class ObserveLoginAction$getMemberSuccess$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ObserveLoginAction this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ObserveLoginAction$getMemberSuccess$1(ObserveLoginAction observeLoginAction, Continuation<? super ObserveLoginAction$getMemberSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = observeLoginAction;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ObserveLoginAction$getMemberSuccess$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            for (e onMemberStateChange : this.this$0.f1967b) {
                onMemberStateChange.onMemberStateChange();
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ObserveLoginAction$getMemberSuccess$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
