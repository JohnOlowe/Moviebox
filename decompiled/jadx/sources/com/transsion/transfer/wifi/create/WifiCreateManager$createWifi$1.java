package com.transsion.transfer.wifi.create;

import com.transsion.transfer.wifi.create.adapter.b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lv.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.transfer.wifi.create.WifiCreateManager$createWifi$1", f = "WifiCreateManager.kt", l = {84}, m = "invokeSuspend")
/* compiled from: source */
final class WifiCreateManager$createWifi$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $listener;
    final /* synthetic */ n0 $scope;
    final /* synthetic */ a $wifiInfoModel;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiCreateManager$createWifi$1(a aVar, a aVar2, n0 n0Var, Continuation<? super WifiCreateManager$createWifi$1> continuation) {
        super(2, continuation);
        this.$listener = aVar;
        this.$wifiInfoModel = aVar2;
        this.$scope = n0Var;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WifiCreateManager$createWifi$1(this.$listener, this.$wifiInfoModel, this.$scope, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            WifiCreateManager wifiCreateManager = WifiCreateManager.f68017a;
            WifiCreateManager.f68018b = this.$listener;
            WifiCreateManager wifiCreateManager2 = WifiCreateManager.f68017a;
            wifiCreateManager2.onStart();
            if (WifiCreateManager.f68019c == null) {
                WifiCreateManager.f68019c = wifiCreateManager2.i();
            }
            b c11 = WifiCreateManager.f68019c;
            if (c11 != null) {
                a aVar = this.$wifiInfoModel;
                n0 n0Var = this.$scope;
                this.label = 1;
                if (c11.i(aVar, wifiCreateManager2, n0Var, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((WifiCreateManager$createWifi$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
