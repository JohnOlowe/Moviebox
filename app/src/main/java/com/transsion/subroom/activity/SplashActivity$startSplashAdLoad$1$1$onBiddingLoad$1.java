package com.transsion.subroom.activity;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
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
@DebugMetadata(c = "com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1", f = "SplashActivity.kt", l = {164}, m = "invokeSuspend")
/* compiled from: source */
final class SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1 extends SuspendLambda implements Function2<n0, Continuation, Object> {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ SplashActivity this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1", f = "SplashActivity.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsion.subroom.activity.SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation, Object> {
        int label;
        final SplashActivity splashActivity;
        final BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        AnonymousClass1(SplashActivity s, BiddingIntermediateMaterialBean b, Continuation c) { super(2, c); this.splashActivity = s; this.biddingIntermediateMaterialBean = b; }

        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(splashActivity, biddingIntermediateMaterialBean, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                SplashActivity.V(splashActivity, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, biddingIntermediateMaterialBean);
                return Unit.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1(SplashActivity splashActivity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        super(2, continuation);
        this.this$0 = splashActivity;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1(this.this$0, this.$maxEcpmObject, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a2 c11 = y0.c();
            final SplashActivity splashActivity = this.this$0;
            final BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            AnonymousClass1 r12 = new AnonymousClass1(splashActivity, biddingIntermediateMaterialBean, (Continuation) null);
            this.label = 1;
            if (i.g(c11, r12, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.a;
    }

    public final Object invoke(n0 n0Var, Continuation continuation) {
        return ((SplashActivity$startSplashAdLoad$1$1$onBiddingLoad$1) create(n0Var, continuation)).invokeSuspend(Unit.a);
    }
}
