package com.transsion.ad.test.ad_example;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import java.util.Map;
import ji.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.test.ad_example.TestAdH5Activity$checkStatus$1", f = "TestAdH5Activity.kt", l = {130}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdH5Activity$checkStatus$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TestAdH5Activity this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.ad.test.ad_example.TestAdH5Activity$checkStatus$1$1", f = "TestAdH5Activity.kt", l = {139}, m = "invokeSuspend")
    /* renamed from: com.transsion.ad.test.ad_example.TestAdH5Activity$checkStatus$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(testAdH5Activity, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            BiddingInterstitialManager biddingInterstitialManager;
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                BiddingInterstitialManager Y = testAdH5Activity.f51638a;
                if (Y == null) {
                    Intrinsics.z("interstitialManager");
                    Y = null;
                }
                Y.O0("MBInterstitialTestId");
                BiddingInterstitialManager Y2 = testAdH5Activity.f51638a;
                if (Y2 == null) {
                    Intrinsics.z("interstitialManager");
                    Y2 = null;
                }
                Y2.M0((Map) null);
                BiddingInterstitialManager Y3 = testAdH5Activity.f51638a;
                if (Y3 == null) {
                    Intrinsics.z("interstitialManager");
                    Y3 = null;
                }
                Y3.L0(testAdH5Activity);
                BiddingInterstitialManager Y4 = testAdH5Activity.f51638a;
                if (Y4 == null) {
                    Intrinsics.z("interstitialManager");
                    Y4 = null;
                }
                Y4.N0(testAdH5Activity.f51640c);
                BiddingInterstitialManager Y5 = testAdH5Activity.f51638a;
                if (Y5 == null) {
                    Intrinsics.z("interstitialManager");
                    Y5 = null;
                }
                Y5.K0(Boxing.d(R$layout.ad_splash_app_layout));
                BiddingInterstitialManager Y6 = testAdH5Activity.f51638a;
                if (Y6 == null) {
                    Intrinsics.z("interstitialManager");
                    biddingInterstitialManager = null;
                } else {
                    biddingInterstitialManager = Y6;
                }
                this.label = 1;
                if (AbsAdBidding.w0(biddingInterstitialManager, 0, false, this, 3, (Object) null) == f11) {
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
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TestAdH5Activity$checkStatus$1(TestAdH5Activity testAdH5Activity, Continuation<? super TestAdH5Activity$checkStatus$1> continuation) {
        super(2, continuation);
        this.this$0 = testAdH5Activity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestAdH5Activity$checkStatus$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            TWebViewAdCacheManager tWebViewAdCacheManager = TWebViewAdCacheManager.f55093a;
            this.label = 1;
            obj = tWebViewAdCacheManager.e(this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) obj;
        l X2 = this.this$0.f51639b;
        if (X2 == null) {
            Intrinsics.z("binding");
            X2 = null;
        }
        X2.f62165g.setText(str);
        if (Intrinsics.c(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, str)) {
            LifecycleCoroutineScope a11 = v.a(this.this$0);
            final TestAdH5Activity testAdH5Activity = this.this$0;
            t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1((Continuation<? super AnonymousClass1>) null), 3, (Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TestAdH5Activity$checkStatus$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
