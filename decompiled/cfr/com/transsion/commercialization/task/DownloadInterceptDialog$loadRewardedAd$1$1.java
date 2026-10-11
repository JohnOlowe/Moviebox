/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.content.Context;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.commercialization.task.DownloadInterceptDialog;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadInterceptDialog$loadRewardedAd$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $it;
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    DownloadInterceptDialog$loadRewardedAd$1$1(DownloadInterceptDialog downloadInterceptDialog, Context context, Continuation continuation) {
        this.this$0 = downloadInterceptDialog;
        this.$it = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptDialog downloadInterceptDialog = this.this$0;
        Context context = this.$it;
        object = new DownloadInterceptDialog$loadRewardedAd$1$1(downloadInterceptDialog, context, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptDialog$loadRewardedAd$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptDialog$loadRewardedAd$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        BiddingVideoManager biddingVideoManager;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = DownloadInterceptDialog.E0(this.this$0);
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        object = this.this$0;
        Object object3 = new BiddingVideoManager();
        DownloadInterceptDialog.R0((DownloadInterceptDialog)object, (BiddingVideoManager)object3);
        object = DownloadInterceptDialog.E0(this.this$0);
        if (object != null) {
            object3 = DownloadInterceptDialog.z0(this.this$0);
            ((AbsAdBidding)object).O0((String)object3);
        }
        if ((object = DownloadInterceptDialog.E0(this.this$0)) != null) {
            object3 = this.$it;
            ((AbsAdBidding)object).L0((Context)object3);
        }
        if ((object = DownloadInterceptDialog.E0(this.this$0)) != null) {
            object3 = DownloadInterceptDialog.D0(this.this$0);
            ((AbsAdBidding)object).N0((a)object3);
        }
        if ((biddingVideoManager = DownloadInterceptDialog.E0((DownloadInterceptDialog)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0(biddingVideoManager, 0, false, this, n10, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

