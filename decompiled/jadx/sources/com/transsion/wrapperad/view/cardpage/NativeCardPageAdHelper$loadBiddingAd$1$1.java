package com.transsion.wrapperad.view.cardpage;

import android.content.Context;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.scene.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper$loadBiddingAd$1$1", f = "NativeCardPageAdHelper.kt", l = {85}, m = "invokeSuspend")
/* compiled from: source */
final class NativeCardPageAdHelper$loadBiddingAd$1$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ NativeCardPageView $it;
    int label;
    final /* synthetic */ NativeCardPageAdHelper this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NativeCardPageAdHelper$loadBiddingAd$1$1(NativeCardPageAdHelper nativeCardPageAdHelper, NativeCardPageView nativeCardPageView, Continuation<? super NativeCardPageAdHelper$loadBiddingAd$1$1> continuation) {
        super(2, continuation);
        this.this$0 = nativeCardPageAdHelper;
        this.$it = nativeCardPageView;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NativeCardPageAdHelper$loadBiddingAd$1$1(this.this$0, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.this$0.f70404k = new BiddingSspNativeManager();
            BiddingSspNativeManager l11 = this.this$0.f70404k;
            if (l11 != null) {
                l11.O0(this.this$0.f70405l);
            }
            BiddingSspNativeManager l12 = this.this$0.f70404k;
            if (l12 != null) {
                l12.M0(this.this$0.f70406m);
            }
            BiddingSspNativeManager l13 = this.this$0.f70404k;
            if (l13 != null) {
                Context context = this.$it.getContext();
                Intrinsics.g(context, "getContext(...)");
                l13.L0(context);
            }
            BiddingSspNativeManager l14 = this.this$0.f70404k;
            if (l14 != null) {
                l14.N0(this.this$0.f70407n);
            }
            int i12 = RangesKt.i(RangesKt.f(a.f51559a.g(this.this$0.f70405l), 1), 3);
            BiddingSspNativeManager l15 = this.this$0.f70404k;
            if (l15 != null) {
                this.label = 1;
                if (AbsAdBidding.w0(l15, i12, false, this, 2, (Object) null) == f11) {
                    return f11;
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
        return ((NativeCardPageAdHelper$loadBiddingAd$1$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
