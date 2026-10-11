package com.transsion.ad.test.ad_example;

import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.splash.b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.test.ad_example.TestAdH5V1Activity$onCreate$1$1", f = "TestAdH5V1Activity.kt", l = {76}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdH5V1Activity$onCreate$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TestAdH5V1Activity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TestAdH5V1Activity$onCreate$1$1(TestAdH5V1Activity testAdH5V1Activity, Continuation<? super TestAdH5V1Activity$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = testAdH5V1Activity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestAdH5V1Activity$onCreate$1$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        b bVar;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            b X2 = this.this$0.f51643a;
            if (X2 == null) {
                Intrinsics.z("splashManager");
                X2 = null;
            }
            X2.O0("MBInterstitialTestId");
            b X3 = this.this$0.f51643a;
            if (X3 == null) {
                Intrinsics.z("splashManager");
                X3 = null;
            }
            X3.M0((Map) null);
            b X4 = this.this$0.f51643a;
            if (X4 == null) {
                Intrinsics.z("splashManager");
                X4 = null;
            }
            X4.L0(this.this$0);
            b X5 = this.this$0.f51643a;
            if (X5 == null) {
                Intrinsics.z("splashManager");
                X5 = null;
            }
            X5.N0(this.this$0.f51645c);
            b X6 = this.this$0.f51643a;
            if (X6 == null) {
                Intrinsics.z("splashManager");
                X6 = null;
            }
            X6.K0(Boxing.d(R$layout.ad_splash_app_layout));
            b X7 = this.this$0.f51643a;
            if (X7 == null) {
                Intrinsics.z("splashManager");
                bVar = null;
            } else {
                bVar = X7;
            }
            this.label = 1;
            if (AbsAdBidding.w0(bVar, 0, false, this, 3, (Object) null) == f11) {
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
        return ((TestAdH5V1Activity$onCreate$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
