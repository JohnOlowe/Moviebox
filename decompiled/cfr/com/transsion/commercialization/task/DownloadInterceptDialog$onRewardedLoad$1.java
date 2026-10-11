/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.commercialization.task.DownloadInterceptDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class DownloadInterceptDialog$onRewardedLoad$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    DownloadInterceptDialog$onRewardedLoad$1(DownloadInterceptDialog downloadInterceptDialog, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.this$0 = downloadInterceptDialog;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptDialog downloadInterceptDialog = this.this$0;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new DownloadInterceptDialog$onRewardedLoad$1(downloadInterceptDialog, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptDialog$onRewardedLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptDialog$onRewardedLoad$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = DownloadInterceptDialog.z0(this.this$0);
            Object object2 = "DownloadInterceptRewarded";
            n8 = Intrinsics.c(object, object2) ? 1 : 0;
            if (n8 != 0) {
                object = this.this$0;
                object2 = this.$maxEcpmObject;
                DownloadInterceptDialog.V0((DownloadInterceptDialog)object, (BiddingIntermediateMaterialBean)object2);
            } else {
                object2 = "DownloadInterceptInterstitial";
                boolean bl = Intrinsics.c(object, object2);
                if (bl) {
                    object = this.this$0;
                    object2 = this.$maxEcpmObject;
                    DownloadInterceptDialog.U0((DownloadInterceptDialog)object, (BiddingIntermediateMaterialBean)object2);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

