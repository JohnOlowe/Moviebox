/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.strategy.HotSplashManager;
import hi.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class HotSplashManager$loadHotSplashAd$1
extends SuspendLambda
implements Function2 {
    int label;

    HotSplashManager$loadHotSplashAd$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new HotSplashManager$loadHotSplashAd$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HotSplashManager$loadHotSplashAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HotSplashManager$loadHotSplashAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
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
        Object object3 = a.a;
        object = HotSplashManager.d;
        Object object4 = HotSplashManager.y((HotSplashManager)object);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> loadHotSplashAd() --> App \u8fdb\u5165\u524d\u53f0\u7b26\u5408\u6761\u4ef6 --> \u51c6\u5907\u5c55\u793a\u5f00\u5c4f\u5e7f\u544a");
        String string2 = stringBuilder.toString();
        int n10 = 4;
        String string3 = "ad_int";
        int n11 = 0;
        a.o((a)object3, string3, string2, 0, false, n10, null);
        object4 = HotSplashManager.z();
        if (object4 == null) {
            object4 = new BiddingInterstitialManager();
            HotSplashManager.A((BiddingInterstitialManager)object4);
            object4 = HotSplashManager.z();
            if (object4 != null && (object4 = ((AbsAdBidding)object4).O0((String)(object3 = d.a.a()))) != null) {
                ((AbsAdBidding)object4).N0((di.a)object);
            }
        }
        if ((object3 = HotSplashManager.z()) == null) return Unit.a;
        this.label = n9;
        Object var7_9 = null;
        string2 = null;
        n11 = 3;
        n10 = 0;
        object = AbsAdBidding.w0((AbsAdBidding)object3, 0, false, this, n11, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

