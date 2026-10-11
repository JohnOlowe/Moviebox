package com.transsion.ad.test.ad_example;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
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
@DebugMetadata(c = "com.transsion.ad.test.ad_example.TestAdNativeMultipleActivity$onCreate$1$1", f = "TestAdNativeMultipleActivity.kt", l = {84}, m = "invokeSuspend")
/* compiled from: source */
final class TestAdNativeMultipleActivity$onCreate$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TestAdNativeMultipleActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TestAdNativeMultipleActivity$onCreate$1$1(TestAdNativeMultipleActivity testAdNativeMultipleActivity, Continuation<? super TestAdNativeMultipleActivity$onCreate$1$1> continuation) {
        super(2, continuation);
        this.this$0 = testAdNativeMultipleActivity;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TestAdNativeMultipleActivity$onCreate$1$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        BiddingNativeManager biddingNativeManager;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BiddingNativeManager V = this.this$0.f51669b;
            if (V == null) {
                Intrinsics.z("nativeManager");
                V = null;
            }
            V.O0("MBNativeTestId");
            BiddingNativeManager V2 = this.this$0.f51669b;
            if (V2 == null) {
                Intrinsics.z("nativeManager");
                V2 = null;
            }
            V2.M0((Map) null);
            BiddingNativeManager V3 = this.this$0.f51669b;
            if (V3 == null) {
                Intrinsics.z("nativeManager");
                V3 = null;
            }
            V3.L0(this.this$0);
            BiddingNativeManager V4 = this.this$0.f51669b;
            if (V4 == null) {
                Intrinsics.z("nativeManager");
                V4 = null;
            }
            V4.N0(this.this$0.f51670c);
            BiddingNativeManager V5 = this.this$0.f51669b;
            if (V5 == null) {
                Intrinsics.z("nativeManager");
                biddingNativeManager = null;
            } else {
                biddingNativeManager = V5;
            }
            this.label = 1;
            if (AbsAdBidding.w0(biddingNativeManager, 3, false, this, 2, (Object) null) == f11) {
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
        return ((TestAdNativeMultipleActivity$onCreate$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
