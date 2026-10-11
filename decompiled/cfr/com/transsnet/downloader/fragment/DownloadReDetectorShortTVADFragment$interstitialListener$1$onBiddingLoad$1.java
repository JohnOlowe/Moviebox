/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ DownloadReDetectorShortTVADFragment this$0;

    DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1(DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVADFragment;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1(downloadReDetectorShortTVADFragment, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1)object).invokeSuspend(object2);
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
            object = y0.c();
            DownloadReDetectorShortTVADFragment downloadReDetectorShortTVADFragment = this.this$0;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1$1 downloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1$1 = new DownloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1$1(downloadReDetectorShortTVADFragment, biddingIntermediateMaterialBean, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, downloadReDetectorShortTVADFragment$interstitialListener$1$onBiddingLoad$1$1, this);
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

