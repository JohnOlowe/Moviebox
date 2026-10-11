/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.postdetail.shorttv.ShortTvWatchAdDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ ShortTvWatchAdDialog this$0;

    ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1$1(ShortTvWatchAdDialog shortTvWatchAdDialog, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = shortTvWatchAdDialog;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvWatchAdDialog shortTvWatchAdDialog = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1$1(shortTvWatchAdDialog, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvWatchAdDialog$interstitialListener$1$onBiddingLoad$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            BiddingInterstitialManager biddingInterstitialManager = ShortTvWatchAdDialog.b0((ShortTvWatchAdDialog)object);
            if (biddingInterstitialManager != null) {
                object = this.this$0;
                FragmentActivity fragmentActivity = ((Fragment)object).getActivity();
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                int n9 = 4;
                AbsAdBidding.R0(biddingInterstitialManager, fragmentActivity, biddingIntermediateMaterialBean, false, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

