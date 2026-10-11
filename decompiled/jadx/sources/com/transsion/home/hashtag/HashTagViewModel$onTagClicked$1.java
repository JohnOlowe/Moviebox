package com.transsion.home.hashtag;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.hashtag.HashTagViewModel$onTagClicked$1", f = "HashTagViewModel.kt", l = {285}, m = "invokeSuspend")
/* compiled from: source */
final class HashTagViewModel$onTagClicked$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HashTagViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HashTagViewModel$onTagClicked$1(HashTagViewModel hashTagViewModel, Continuation<? super HashTagViewModel$onTagClicked$1> continuation) {
        super(2, continuation);
        this.this$0 = hashTagViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HashTagViewModel$onTagClicked$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.label = 1;
            if (u0.a(700, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.C0299a aVar = a.f27369a;
        String d11 = this.this$0.f54620g;
        a.C0299a.f(aVar, "HashTagViewModel", "onTagClicked: debounce delay finished, start refresh, tabSort=" + d11, false, 4, (Object) null);
        HashTagViewModel hashTagViewModel = this.this$0;
        hashTagViewModel.A(hashTagViewModel.f54620g);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HashTagViewModel$onTagClicked$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
