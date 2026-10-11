/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.view;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsnet.downloader.view.DownloadingTipsDialogFragment;
import cy.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import py.r;

final class DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ FragmentActivity $it;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ DownloadingTipsDialogFragment this$0;

    DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1(DownloadingTipsDialogFragment downloadingTipsDialogFragment, FragmentActivity fragmentActivity, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = downloadingTipsDialogFragment;
        this.$it = fragmentActivity;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadingTipsDialogFragment downloadingTipsDialogFragment = this.this$0;
        FragmentActivity fragmentActivity = this.$it;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1(downloadingTipsDialogFragment, fragmentActivity, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadingTipsDialogFragment$showAd$1$1$onBiddingLoad$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = DownloadingTipsDialogFragment.A0(this.this$0);
            if (object != null && (object = ((r)object).c) != null) {
                n8 = 0;
                object2 = null;
                ((View)object).setVisibility(0);
            }
            object = b.a;
            object2 = this.$it;
            Object object3 = DownloadingTipsDialogFragment.B0(this.this$0);
            object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
            object = ((b)object).a((Context)object2, (String)object3);
            object2 = DownloadingTipsDialogFragment.A0(this.this$0);
            if (object2 != null && (object2 = ((r)object2).b) != null) {
                object3 = DownloadingTipsDialogFragment.B0(this.this$0);
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
                ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object3, (com.transsion.ad.bidding.base.r)object, biddingIntermediateMaterialBean);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

