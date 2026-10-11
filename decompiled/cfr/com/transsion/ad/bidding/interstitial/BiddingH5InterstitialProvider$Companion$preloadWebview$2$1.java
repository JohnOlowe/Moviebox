/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingH5InterstitialProvider$Companion$preloadWebview$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $preloadUrl;
    int label;

    BiddingH5InterstitialProvider$Companion$preloadWebview$2$1(String string2, Continuation continuation) {
        this.$preloadUrl = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$preloadUrl;
        object = new BiddingH5InterstitialProvider$Companion$preloadWebview$2$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingH5InterstitialProvider$Companion$preloadWebview$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingH5InterstitialProvider$Companion$preloadWebview$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = TWebViewAdCacheManager.a;
            String string2 = this.$preloadUrl;
            ((TWebViewAdCacheManager)object).k(string2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

