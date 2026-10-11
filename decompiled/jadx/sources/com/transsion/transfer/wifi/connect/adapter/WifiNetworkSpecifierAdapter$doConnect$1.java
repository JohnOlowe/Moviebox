package com.transsion.transfer.wifi.connect.adapter;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$doConnect$1", f = "WifiNetworkSpecifierAdapter.kt", l = {103}, m = "invokeSuspend")
/* compiled from: source */
final class WifiNetworkSpecifierAdapter$doConnect$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ WifiNetworkSpecifierAdapter this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$doConnect$1$1", f = "WifiNetworkSpecifierAdapter.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$doConnect$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(wifiNetworkSpecifierAdapter, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Lifecycle lifecycle;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                AppCompatActivity f11 = wifiNetworkSpecifierAdapter.f();
                if (!(f11 == null || (lifecycle = f11.getLifecycle()) == null)) {
                    lifecycle.a(wifiNetworkSpecifierAdapter.f68011h);
                }
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    WifiNetworkSpecifierAdapter$doConnect$1(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter, Continuation<? super WifiNetworkSpecifierAdapter$doConnect$1> continuation) {
        super(2, continuation);
        this.this$0 = wifiNetworkSpecifierAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WifiNetworkSpecifierAdapter$doConnect$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a2 c11 = y0.c();
            final WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = this.this$0;
            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (i.g(c11, r12, this) == f11) {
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
        return ((WifiNetworkSpecifierAdapter$doConnect$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
