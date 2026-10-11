/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.strategy.d;
import com.transsion.wrapperad.view.DownloadMovieAdView;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadMovieAdView$loadAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $genre;
    int label;
    final /* synthetic */ DownloadMovieAdView this$0;

    DownloadMovieAdView$loadAd$1(DownloadMovieAdView downloadMovieAdView, String string2, Continuation continuation) {
        this.this$0 = downloadMovieAdView;
        this.$genre = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadMovieAdView downloadMovieAdView = this.this$0;
        String string2 = this.$genre;
        object = new DownloadMovieAdView$loadAd$1(downloadMovieAdView, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadMovieAdView$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadMovieAdView$loadAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            BiddingIconAdManager biddingIconAdManager = DownloadMovieAdView.access$getAdManager$p(this.this$0);
            a a9 = DownloadMovieAdView.access$getListener$p(this.this$0);
            object = d.a;
            String string2 = this.$genre;
            Map map2 = ((d)object).a(string2);
            this.label = n9;
            String string3 = "DownloadMovieAppDistributionScene";
            boolean bl = true;
            int n10 = 1;
            object = biddingIconAdManager.R(string3, bl, n10, a9, map2, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

