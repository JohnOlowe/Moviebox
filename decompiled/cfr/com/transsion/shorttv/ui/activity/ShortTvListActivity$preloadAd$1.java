/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.activity;

import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvListActivity$preloadAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $overlaySceneId;
    int label;

    ShortTvListActivity$preloadAd$1(String string2, Continuation continuation) {
        this.$overlaySceneId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$overlaySceneId;
        object = new ShortTvListActivity$preloadAd$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvListActivity$preloadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvListActivity$preloadAd$1)object).invokeSuspend(object2);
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
            object = BiddingHiSavanaNativeProvider.j;
            String string2 = this.$overlaySceneId;
            BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider = ((BiddingHiSavanaNativeProvider$a)object).b(string2);
            if (biddingHiSavanaNativeProvider == null) return Unit.a;
            String string3 = this.$overlaySceneId;
            this.label = n9;
            int n10 = 2;
            object = BiddingHiSavanaNativeProvider.v(biddingHiSavanaNativeProvider, string3, null, this, n10, null);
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

