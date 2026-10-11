package com.transsion.ad;

import androidx.lifecycle.g0;
import com.transsion.ad.strategy.k;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.MBAd$initAd$2$1$1", f = "MBAd.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MBAd$initAd$2$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    MBAd$initAd$2$1$1(Continuation<? super MBAd$initAd$2$1$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MBAd$initAd$2$1$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            g0.f10961i.a().getLifecycle().a(k.f51594a);
            a aVar = a.f62864a;
            String b11 = MBAd.f51109a.d();
            a.c(aVar, b11 + " --> initAd() --> KtxAppLifeObserver 注册完成", 0, false, 6, (Object) null);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MBAd$initAd$2$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
