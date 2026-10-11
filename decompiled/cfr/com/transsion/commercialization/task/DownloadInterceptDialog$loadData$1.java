/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.commercialization.task.DownloadInterceptDialog;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadInterceptDialog$loadData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadInterceptDialog this$0;

    DownloadInterceptDialog$loadData$1(DownloadInterceptDialog downloadInterceptDialog, Continuation continuation) {
        this.this$0 = downloadInterceptDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptDialog downloadInterceptDialog = this.this$0;
        object = new DownloadInterceptDialog$loadData$1(downloadInterceptDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptDialog$loadData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptDialog$loadData$1)object).invokeSuspend(object2);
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
            BiddingIconAdManager biddingIconAdManager = DownloadInterceptDialog.v0(this.this$0);
            int n10 = DownloadInterceptDialog.x0(this.this$0);
            a a9 = DownloadInterceptDialog.B0(this.this$0);
            this.label = n9;
            String string2 = "DownloadInterceptIconAdScene";
            boolean bl = true;
            int n11 = 16;
            object = BiddingIconAdManager.S(biddingIconAdManager, string2, bl, n10, a9, null, this, n11, null);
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

