package com.transsion.shorttv.ui.activity;

import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import java.util.Map;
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
@DebugMetadata(c = "com.transsion.shorttv.ui.activity.ShortTvListActivity$preloadAd$1", f = "ShortTvListActivity.kt", l = {147}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvListActivity$preloadAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $overlaySceneId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvListActivity$preloadAd$1(String str, Continuation<? super ShortTvListActivity$preloadAd$1> continuation) {
        super(2, continuation);
        this.$overlaySceneId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvListActivity$preloadAd$1(this.$overlaySceneId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BiddingHiSavanaNativeProvider b11 = BiddingHiSavanaNativeProvider.f51341j.b(this.$overlaySceneId);
            if (b11 != null) {
                String str = this.$overlaySceneId;
                this.label = 1;
                if (BiddingHiSavanaNativeProvider.v(b11, str, (Map) null, this, 2, (Object) null) == f11) {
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
        return ((ShortTvListActivity$preloadAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
