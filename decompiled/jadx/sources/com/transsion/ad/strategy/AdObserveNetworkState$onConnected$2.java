package com.transsion.ad.strategy;

import com.transsion.ad.monopoly.MonopolyAdManager;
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
import oi.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.strategy.AdObserveNetworkState$onConnected$2", f = "AdObserveNetworkState.kt", l = {71, 73}, m = "invokeSuspend")
/* compiled from: source */
final class AdObserveNetworkState$onConnected$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    AdObserveNetworkState$onConnected$2(Continuation<? super AdObserveNetworkState$onConnected$2> continuation) {
        super(2, continuation);
    }

    /* access modifiers changed from: private */
    public static final Unit d(boolean z10) {
        AdObserveNetworkState.f51568e = z10;
        a aVar = a.f62864a;
        String b11 = AdObserveNetworkState.f51564a.e();
        a.g(aVar, (String) null, b11 + " --> onConnected() --> 广告请求结果--> result == " + z10, 0, false, 13, (Object) null);
        AdObserveNetworkState.f51566c.set(false);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdObserveNetworkState$onConnected$2(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.label = 1;
            if (u0.a(500, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a aVar = a.f62864a;
        String b11 = AdObserveNetworkState.f51564a.e();
        a.g(aVar, (String) null, b11 + " --> onConnected() --> 网络变化，请求广告配置", 0, false, 13, (Object) null);
        MonopolyAdManager monopolyAdManager = MonopolyAdManager.f51481a;
        String a11 = AdObserveNetworkState.f51565b;
        if (a11 == null) {
            a11 = "";
        }
        g gVar = new g();
        this.label = 2;
        if (monopolyAdManager.b(a11, gVar, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((AdObserveNetworkState$onConnected$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
