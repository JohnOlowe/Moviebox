package com.transsion.search_pugc.ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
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
@DebugMetadata(c = "com.transsion.search_pugc.ad.SearchHotAdHelper$loadBiddingAd$1", f = "SearchHotAdHelper.kt", l = {137}, m = "invokeSuspend")
/* compiled from: source */
final class SearchHotAdHelper$loadBiddingAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SearchHotAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SearchHotAdHelper$loadBiddingAd$1(SearchHotAdHelper searchHotAdHelper, Continuation<? super SearchHotAdHelper$loadBiddingAd$1> continuation) {
        super(2, continuation);
        this.this$0 = searchHotAdHelper;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchHotAdHelper$loadBiddingAd$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f61094e = new BiddingNativeManager();
            BiddingNativeManager f12 = this.this$0.f61094e;
            if (f12 != null) {
                SearchHotAdHelper searchHotAdHelper = this.this$0;
                f12.O0("SearchHotNativeScene");
                f12.N0(searchHotAdHelper.f61102m);
                this.L$0 = f12;
                this.label = 1;
                if (AbsAdBidding.w0(f12, 0, false, this, 3, (Object) null) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            BiddingNativeManager biddingNativeManager = (BiddingNativeManager) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SearchHotAdHelper$loadBiddingAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
