/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.adapter.trending.BannerADDataHelper$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BannerADDataHelper$fetchData$1
extends SuspendLambda
implements Function2 {
    int label;

    BannerADDataHelper$fetchData$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new BannerADDataHelper$fetchData$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BannerADDataHelper$fetchData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BannerADDataHelper$fetchData$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        String string2 = "TrendingNativeBannerScene";
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            BiddingNativeManager biddingNativeManager;
            ResultKt.b(object);
            object = BannerADDataHelper.a;
            object = new BiddingNativeManager();
            BannerADDataHelper.g((BiddingNativeManager)object);
            object = BannerADDataHelper.c();
            if (object != null) {
                ((AbsAdBidding)object).O0(string2);
            }
            if ((object = BannerADDataHelper.c()) != null) {
                BannerADDataHelper$a bannerADDataHelper$a = BannerADDataHelper.d();
                ((AbsAdBidding)object).N0(bannerADDataHelper$a);
            }
            if ((biddingNativeManager = BannerADDataHelper.c()) != null) {
                this.label = n9;
                int n10 = 3;
                object = AbsAdBidding.w0(biddingNativeManager, 0, false, this, n10, null);
                if (object == object2) {
                    return object2;
                }
            }
        }
        object = BannerADDataHelper.a;
        BannerADDataHelper.e(a.p(a.a, string2, 0, 2, null));
        return Unit.a;
    }
}

