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
@DebugMetadata(c = "com.transsion.ad.test.ad_example.TestAdSplashActivity$onCreate$1$1", f = "TestAdSplashActivity.kt", l = {69}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdSplashActivity$onCreate$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TestAdSplashActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TestAdSplashActivity$onCreate$1$1(TestAdSplashActivity testAdSplashActivity, Continuation<? super TestAdSplashActivity$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = testAdSplashActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestAdSplashActivity$onCreate$1$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        b bVar;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            b U = this.this$0.f51676a;
            if (U == null) {
                Intrinsics.z("splashManager");
                U = null;
            }
            U.O0("MBInterstitialTestId");
            b U2 = this.this$0.f51676a;
            if (U2 == null) {
                Intrinsics.z("splashManager");
                U2 = null;
            }
            U2.M0((Map) null);
            b U3 = this.this$0.f51676a;
            if (U3 == null) {
                Intrinsics.z("splashManager");
                U3 = null;
            }
            U3.L0(this.this$0);
            b U4 = this.this$0.f51676a;
            if (U4 == null) {
                Intrinsics.z("splashManager");
                U4 = null;
            }
            U4.N0(this.this$0.f51678c);
            b U5 = this.this$0.f51676a;
            if (U5 == null) {
                Intrinsics.z("splashManager");
                U5 = null;
            }
            U5.K0(Boxing.d(R$layout.ad_splash_app_layout));
            b U6 = this.this$0.f51676a;
            if (U6 == null) {
                Intrinsics.z("splashManager");
                bVar = null;
            } else {
                bVar = U6;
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
        return ((TestAdSplashActivity$onCreate$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
