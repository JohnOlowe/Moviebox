package com.transsion.wrapperad;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import dy.a;
import iy.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.wrapperad.WrapperAdProvider$initAd$2", f = "WrapperAdProvider.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class WrapperAdProvider$initAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    WrapperAdProvider$initAd$2(Continuation<? super WrapperAdProvider$initAd$2> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WrapperAdProvider$initAd$2(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.f72940a.c();
            b bVar = b.f74142a;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            bVar.k(a11);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((WrapperAdProvider$initAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
