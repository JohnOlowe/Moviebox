package com.transsion.transfer.wifi.connect.adapter;

import com.transsion.transfer.wifi.connect.b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter$connect$1", f = "BaseWifiConnectAdapter.kt", l = {71}, m = "invokeSuspend")
/* compiled from: source */
final class BaseWifiConnectAdapter$connect$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseWifiConnectAdapter this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter$connect$1$1", f = "BaseWifiConnectAdapter.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter$connect$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(baseWifiConnectAdapter, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object obj2;
            b h11;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                BaseWifiConnectAdapter baseWifiConnectAdapter = baseWifiConnectAdapter;
                try {
                    Result.Companion companion = Result.Companion;
                    baseWifiConnectAdapter.d();
                    obj2 = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m1constructorimpl(ResultKt.a(th2));
                }
                BaseWifiConnectAdapter baseWifiConnectAdapter2 = baseWifiConnectAdapter;
                if (!(Result.m4exceptionOrNullimpl(obj2) == null || (h11 = baseWifiConnectAdapter2.h()) == null)) {
                    h11.b(2003);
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
    BaseWifiConnectAdapter$connect$1(BaseWifiConnectAdapter baseWifiConnectAdapter, Continuation<? super BaseWifiConnectAdapter$connect$1> continuation) {
        super(2, continuation);
        this.this$0 = baseWifiConnectAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseWifiConnectAdapter$connect$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            i0 b11 = y0.b();
            final BaseWifiConnectAdapter baseWifiConnectAdapter = this.this$0;
            AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
            this.label = 1;
            if (i.g(b11, r12, this) == f11) {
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
        return ((BaseWifiConnectAdapter$connect$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
