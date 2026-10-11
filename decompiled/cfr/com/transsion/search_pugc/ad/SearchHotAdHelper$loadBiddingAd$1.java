/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.search_pugc.ad.SearchHotAdHelper;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SearchHotAdHelper$loadBiddingAd$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ SearchHotAdHelper this$0;

    SearchHotAdHelper$loadBiddingAd$1(SearchHotAdHelper searchHotAdHelper, Continuation continuation) {
        this.this$0 = searchHotAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SearchHotAdHelper searchHotAdHelper = this.this$0;
        object = new SearchHotAdHelper$loadBiddingAd$1(searchHotAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchHotAdHelper$loadBiddingAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchHotAdHelper$loadBiddingAd$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            Object object3 = new BiddingNativeManager();
            SearchHotAdHelper.i((SearchHotAdHelper)object, (BiddingNativeManager)object3);
            object = this.this$0;
            BiddingNativeManager biddingNativeManager = SearchHotAdHelper.f((SearchHotAdHelper)object);
            if (biddingNativeManager == null) return Unit.a;
            object = this.this$0;
            object3 = "SearchHotNativeScene";
            biddingNativeManager.O0((String)object3);
            object = SearchHotAdHelper.d((SearchHotAdHelper)object);
            biddingNativeManager.N0((a)object);
            this.L$0 = biddingNativeManager;
            this.label = n9;
            int n10 = 3;
            object = AbsAdBidding.w0(biddingNativeManager, 0, false, this, n10, null);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            object2 = (BiddingNativeManager)this.L$0;
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

