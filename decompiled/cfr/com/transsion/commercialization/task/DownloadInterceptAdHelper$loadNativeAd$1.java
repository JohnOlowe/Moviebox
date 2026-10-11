/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.commercialization.task.DownloadInterceptAdHelper;
import com.transsion.commercialization.task.DownloadInterceptAdHelper$loadNativeAd$1$a;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadInterceptAdHelper$loadNativeAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadInterceptAdHelper this$0;

    DownloadInterceptAdHelper$loadNativeAd$1(DownloadInterceptAdHelper downloadInterceptAdHelper, Continuation continuation) {
        this.this$0 = downloadInterceptAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadInterceptAdHelper downloadInterceptAdHelper = this.this$0;
        object = new DownloadInterceptAdHelper$loadNativeAd$1(downloadInterceptAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadInterceptAdHelper$loadNativeAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadInterceptAdHelper$loadNativeAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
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
        object = this.this$0;
        Object object4 = new BiddingNativeManager();
        DownloadInterceptAdHelper.g((DownloadInterceptAdHelper)object, (BiddingNativeManager)object4);
        object = DownloadInterceptAdHelper.e(this.this$0);
        if (object != null) {
            object4 = "DownloadInterceptDialogNativeScene";
            ((AbsAdBidding)object).O0((String)object4);
        }
        if ((object = DownloadInterceptAdHelper.e(this.this$0)) != null) {
            object4 = d.a;
            object2 = DownloadInterceptAdHelper.d(this.this$0);
            object4 = ((d)object4).a((String)object2);
            ((AbsAdBidding)object).M0((Map)object4);
        }
        if ((object = DownloadInterceptAdHelper.e(this.this$0)) != null) {
            object2 = this.this$0;
            object4 = new DownloadInterceptAdHelper$loadNativeAd$1$a((DownloadInterceptAdHelper)object2);
            ((AbsAdBidding)object).N0((a)object4);
        }
        if ((object2 = DownloadInterceptAdHelper.e((DownloadInterceptAdHelper)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object2, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

