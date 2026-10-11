package com.transsion.home.adapter.trending;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.home.adapter.trending.BannerADDataHelper$fetchData$1", f = "BannerADDataHelper.kt", l = {49}, m = "invokeSuspend")
/* compiled from: source */
final class BannerADDataHelper$fetchData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;

    BannerADDataHelper$fetchData$1(Continuation<? super BannerADDataHelper$fetchData$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BannerADDataHelper$fetchData$1(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BannerADDataHelper bannerADDataHelper = BannerADDataHelper.f53774a;
            BannerADDataHelper.f53776c = new BiddingNativeManager();
            BiddingNativeManager c11 = BannerADDataHelper.f53776c;
            if (c11 != null) {
                c11.O0("TrendingNativeBannerScene");
            }
            BiddingNativeManager c12 = BannerADDataHelper.f53776c;
            if (c12 != null) {
                c12.N0(BannerADDataHelper.f53781h);
            }
            BiddingNativeManager c13 = BannerADDataHelper.f53776c;
            if (c13 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(c13, 0, false, this, 3, (Object) null) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BannerADDataHelper bannerADDataHelper2 = BannerADDataHelper.f53774a;
        BannerADDataHelper.f53775b = a.p(a.f51559a, "TrendingNativeBannerScene", 0, 2, (Object) null);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BannerADDataHelper$fetchData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
