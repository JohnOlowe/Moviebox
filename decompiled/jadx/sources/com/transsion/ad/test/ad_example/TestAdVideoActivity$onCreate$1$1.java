package com.transsion.ad.test.ad_example;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import java.util.Map;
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
@DebugMetadata(c = "com.transsion.ad.test.ad_example.TestAdVideoActivity$onCreate$1$1", f = "TestAdVideoActivity.kt", l = {61}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdVideoActivity$onCreate$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TestAdVideoActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TestAdVideoActivity$onCreate$1$1(TestAdVideoActivity testAdVideoActivity, Continuation<? super TestAdVideoActivity$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = testAdVideoActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestAdVideoActivity$onCreate$1$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        BiddingVideoManager biddingVideoManager;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BiddingVideoManager U = this.this$0.f51680a;
            if (U == null) {
                Intrinsics.z("videoManager");
                U = null;
            }
            U.O0("MBVideoTestId");
            BiddingVideoManager U2 = this.this$0.f51680a;
            if (U2 == null) {
                Intrinsics.z("videoManager");
                U2 = null;
            }
            U2.M0((Map) null);
            BiddingVideoManager U3 = this.this$0.f51680a;
            if (U3 == null) {
                Intrinsics.z("videoManager");
                U3 = null;
            }
            U3.L0(this.this$0);
            BiddingVideoManager U4 = this.this$0.f51680a;
            if (U4 == null) {
                Intrinsics.z("videoManager");
                U4 = null;
            }
            U4.N0(this.this$0.f51682c);
            BiddingVideoManager U5 = this.this$0.f51680a;
            if (U5 == null) {
                Intrinsics.z("videoManager");
                biddingVideoManager = null;
            } else {
                biddingVideoManager = U5;
            }
            this.label = 1;
            if (AbsAdBidding.w0(biddingVideoManager, 0, false, this, 3, (Object) null) == f11) {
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
        return ((TestAdVideoActivity$onCreate$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
