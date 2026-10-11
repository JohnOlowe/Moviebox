/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.strategy.d;
import com.transsion.commercialization.task.AdInterceptDialog;
import com.transsion.commercialization.task.AdInterceptDialog$loadNativeAd$1$a;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AdInterceptDialog$loadNativeAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AdInterceptDialog this$0;

    AdInterceptDialog$loadNativeAd$1(AdInterceptDialog adInterceptDialog, Continuation continuation) {
        this.this$0 = adInterceptDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AdInterceptDialog adInterceptDialog = this.this$0;
        object = new AdInterceptDialog$loadNativeAd$1(adInterceptDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdInterceptDialog$loadNativeAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdInterceptDialog$loadNativeAd$1)object).invokeSuspend(object2);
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
        AdInterceptDialog.v0((AdInterceptDialog)object, (BiddingNativeManager)object4);
        object = AdInterceptDialog.t0(this.this$0);
        if (object != null) {
            object4 = "DownloadInterceptDialogNativeScene";
            ((AbsAdBidding)object).O0((String)object4);
        }
        if ((object = AdInterceptDialog.t0(this.this$0)) != null) {
            object4 = d.a;
            object2 = AdInterceptDialog.s0(this.this$0);
            object4 = ((d)object4).a((String)object2);
            ((AbsAdBidding)object).M0((Map)object4);
        }
        if ((object = AdInterceptDialog.t0(this.this$0)) != null) {
            object2 = this.this$0;
            object4 = new AdInterceptDialog$loadNativeAd$1$a((AdInterceptDialog)object2);
            ((AbsAdBidding)object).N0((a)object4);
        }
        if ((object2 = AdInterceptDialog.t0((AdInterceptDialog)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object2, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

