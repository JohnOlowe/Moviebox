package com.transsion.subroom.activity;

import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.splash.b;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.startup.pref.consume.c;
import di.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1", f = "SplashActivity.kt", l = {194}, m = "invokeSuspend")
/* compiled from: source */
final class SplashActivity$startSplashAdLoad$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SplashActivity$startSplashAdLoad$1(SplashActivity splashActivity, Continuation<? super SplashActivity$startSplashAdLoad$1> continuation) {
        super(2, continuation);
        this.this$0 = splashActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SplashActivity$startSplashAdLoad$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        AbsAdBidding O0;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f83a = new b();
            b U = this.this$0.f83a;
            if (!(U == null || (O0 = U.O0("ColdStartScene")) == null)) {
                final SplashActivity splashActivity = this.this$0;
                AbsAdBidding N0 = O0.N0(new a() {
                    public void i(TAdErrorCode tAdErrorCode) {
                        super.i(tAdErrorCode);
                        t1 unused = k.d(v.a(splashActivity), (CoroutineContext) null, (CoroutineStart) null, new SplashActivity$startSplashAdLoad$1$1$onBiddingError$1(splashActivity, (Continuation<? super SplashActivity$startSplashAdLoad$1$1$onBiddingError$1>) null), 3, (Object) null);
                    }

                    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
                        super.j(biddingIntermediateMaterialBean);
                        t1 unused = k.d(v.a(splashActivity), (CoroutineContext) null, (CoroutineStart) null, new SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1(splashActivity, biddingIntermediateMaterialBean, (Continuation<? super SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1>) null), 3, (Object) null);
                    }

                    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
                        super.m(biddingIntermediateMaterialBean);
                        AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.AD_END, 0, 2, (DefaultConstructorMarker) null));
                        c.f66723a.q();
                    }

                    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
                        super.p(biddingIntermediateMaterialBean);
                        t1 unused = k.d(v.a(splashActivity), (CoroutineContext) null, (CoroutineStart) null, new SplashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1(splashActivity, (Continuation<? super SplashActivity$startSplashAdLoad$1$1$onBiddingWrapperAdShowError$1>) null), 3, (Object) null);
                    }
                });
                if (N0 != null) {
                    this.label = 1;
                    if (AbsAdBidding.w0(N0, 0, false, this, 3, (Object) null) == f11) {
                        return f11;
                    }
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
        return ((SplashActivity$startSplashAdLoad$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
