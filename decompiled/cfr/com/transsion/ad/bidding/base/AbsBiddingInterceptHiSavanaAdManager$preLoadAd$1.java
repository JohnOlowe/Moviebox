/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbsBiddingInterceptHiSavanaAdManager this$0;

    AbsBiddingInterceptHiSavanaAdManager$preLoadAd$1(AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Continuation continuation) {
        this.this$0 = absBiddingInterceptHiSavanaAdManager;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.m(null, null, this);
    }
}

