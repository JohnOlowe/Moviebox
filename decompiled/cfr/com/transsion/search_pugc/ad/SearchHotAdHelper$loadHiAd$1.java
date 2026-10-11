/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.search_pugc.ad.SearchHotAdHelper;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SearchHotAdHelper$loadHiAd$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ SearchHotAdHelper this$0;

    SearchHotAdHelper$loadHiAd$1(SearchHotAdHelper searchHotAdHelper, Continuation continuation) {
        this.this$0 = searchHotAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SearchHotAdHelper searchHotAdHelper = this.this$0;
        object = new SearchHotAdHelper$loadHiAd$1(searchHotAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SearchHotAdHelper$loadHiAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SearchHotAdHelper$loadHiAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (!bl) {
            ResultKt.b(object);
            object = this.this$0;
            Object object3 = new BiddingSspNativeManager();
            SearchHotAdHelper.j((SearchHotAdHelper)object, (BiddingSspNativeManager)object3);
            object = SearchHotAdHelper.g(this.this$0);
            if (object == null) return Unit.a;
            object3 = this.this$0;
            String string2 = "SearchHotNativeScene";
            ((AbsAdBidding)object).O0(string2);
            object3 = SearchHotAdHelper.e((SearchHotAdHelper)object3);
            ((AbsAdBidding)object).N0((a)object3);
            ((BiddingSspNativeManager)object).X0(bl2);
            this.L$0 = object;
            this.label = bl2;
            int n8 = 3;
            object = ((AbsAdBidding)object).v0(n8, bl2, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (bl == bl2) {
            object2 = (BiddingSspNativeManager)this.L$0;
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

