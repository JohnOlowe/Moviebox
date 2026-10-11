/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.subroom.activity.MainDialogAdManager;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MainDialogAdManager$loadAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MainDialogAdManager this$0;

    MainDialogAdManager$loadAd$1(MainDialogAdManager mainDialogAdManager, Continuation continuation) {
        this.this$0 = mainDialogAdManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MainDialogAdManager mainDialogAdManager = this.this$0;
        object = new MainDialogAdManager$loadAd$1(mainDialogAdManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MainDialogAdManager$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainDialogAdManager$loadAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        BiddingInterstitialManager biddingInterstitialManager;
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
        object = MainDialogAdManager.A(this.this$0);
        if (object == null) {
            object = this.this$0;
            object2 = new BiddingInterstitialManager();
            MainDialogAdManager.C((MainDialogAdManager)object, (BiddingInterstitialManager)object2);
        }
        if ((object = MainDialogAdManager.A(this.this$0)) != null) {
            object2 = MainDialogAdManager.B(this.this$0);
            ((AbsAdBidding)object).O0((String)object2);
        }
        if ((object = MainDialogAdManager.A(this.this$0)) != null) {
            object2 = this.this$0;
            ((AbsAdBidding)object).N0((a)object2);
        }
        if ((biddingInterstitialManager = MainDialogAdManager.A((MainDialogAdManager)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0(biddingInterstitialManager, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

