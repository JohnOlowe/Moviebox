package com.transsion.wrapperad.view;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.strategy.d;
import di.a;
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
@DebugMetadata(c = "com.transsion.wrapperad.view.DownloadMovieAdView$loadAd$1", f = "DownloadMovieAdView.kt", l = {82}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadMovieAdView$loadAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $genre;
    int label;
    final /* synthetic */ DownloadMovieAdView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadMovieAdView$loadAd$1(DownloadMovieAdView downloadMovieAdView, String str, Continuation<? super DownloadMovieAdView$loadAd$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadMovieAdView;
        this.$genre = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadMovieAdView$loadAd$1(this.this$0, this.$genre, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            BiddingIconAdManager access$getAdManager$p = this.this$0.f70362d;
            a access$getListener$p = this.this$0.f70364f;
            Map a11 = d.f51589a.a(this.$genre);
            this.label = 1;
            if (access$getAdManager$p.R("DownloadMovieAppDistributionScene", true, 1, access$getListener$p, a11, this) == f11) {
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
        return ((DownloadMovieAdView$loadAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
