/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.d;
import com.transsion.postdetail.layer.local.LocalBackAdHelper;
import di.a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalBackAdHelper$show$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $genre;
    int label;
    final /* synthetic */ LocalBackAdHelper this$0;

    LocalBackAdHelper$show$1(LocalBackAdHelper localBackAdHelper, String string2, Continuation continuation) {
        this.this$0 = localBackAdHelper;
        this.$genre = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalBackAdHelper localBackAdHelper = this.this$0;
        String string2 = this.$genre;
        object = new LocalBackAdHelper$show$1(localBackAdHelper, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalBackAdHelper$show$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalBackAdHelper$show$1)object).invokeSuspend(object2);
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
        object = LocalBackAdHelper.e(this.this$0);
        if (object != null) {
            ((AbsAdBidding)object).V();
        }
        object = this.this$0;
        Object object4 = new BiddingInterstitialManager();
        LocalBackAdHelper.k((LocalBackAdHelper)object, (BiddingInterstitialManager)object4);
        object = LocalBackAdHelper.e(this.this$0);
        if (object != null) {
            object4 = LocalBackAdHelper.h(this.this$0);
            ((AbsAdBidding)object).O0((String)object4);
        }
        if ((object = LocalBackAdHelper.e(this.this$0)) != null) {
            object4 = LocalBackAdHelper.b(this.this$0);
            ((AbsAdBidding)object).N0((a)object4);
        }
        if ((object = LocalBackAdHelper.e(this.this$0)) != null) {
            object4 = d.a;
            object2 = this.$genre;
            object4 = ((d)object4).a((String)object2);
            ((AbsAdBidding)object).M0((Map)object4);
        }
        if ((object2 = LocalBackAdHelper.e((LocalBackAdHelper)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0((AbsAdBidding)object2, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

