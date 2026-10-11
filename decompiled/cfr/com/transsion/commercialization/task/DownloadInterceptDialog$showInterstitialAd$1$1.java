/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.commercialization.task.DownloadInterceptDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadInterceptDialog$showInterstitialAd$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $it;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    DownloadInterceptDialog$showInterstitialAd$1$1(DownloadInterceptDialog downloadInterceptDialog, Context context, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = downloadInterceptDialog;
        this.$it = context;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptDialog downloadInterceptDialog = this.this$0;
        Context context = this.$it;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new DownloadInterceptDialog$showInterstitialAd$1$1(downloadInterceptDialog, context, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptDialog$showInterstitialAd$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptDialog$showInterstitialAd$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            BiddingInterstitialManager biddingInterstitialManager = DownloadInterceptDialog.A0((DownloadInterceptDialog)object);
            if (biddingInterstitialManager != null) {
                object = this.$it;
                Intrinsics.f(object, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                Object object2 = object;
                object2 = (AppCompatActivity)object;
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                int n9 = 4;
                AbsAdBidding.R0(biddingInterstitialManager, (Activity)object2, biddingIntermediateMaterialBean, false, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

