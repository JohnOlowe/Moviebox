/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import android.content.Context;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.scene.a;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.NativeCardPageView;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;

final class NativeCardPageAdHelper$loadBiddingAd$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ NativeCardPageView $it;
    int label;
    final /* synthetic */ NativeCardPageAdHelper this$0;

    NativeCardPageAdHelper$loadBiddingAd$1$1(NativeCardPageAdHelper nativeCardPageAdHelper, NativeCardPageView nativeCardPageView, Continuation continuation) {
        this.this$0 = nativeCardPageAdHelper;
        this.$it = nativeCardPageView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        NativeCardPageAdHelper nativeCardPageAdHelper = this.this$0;
        NativeCardPageView nativeCardPageView = this.$it;
        object = new NativeCardPageAdHelper$loadBiddingAd$1$1(nativeCardPageAdHelper, nativeCardPageView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NativeCardPageAdHelper$loadBiddingAd$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NativeCardPageAdHelper$loadBiddingAd$1$1)object).invokeSuspend(object2);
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
        Object object4 = new BiddingSspNativeManager();
        NativeCardPageAdHelper.p((NativeCardPageAdHelper)object, (BiddingSspNativeManager)object4);
        object = NativeCardPageAdHelper.l(this.this$0);
        if (object != null) {
            object4 = NativeCardPageAdHelper.m(this.this$0);
            ((AbsAdBidding)object).O0((String)object4);
        }
        if ((object = NativeCardPageAdHelper.l(this.this$0)) != null) {
            object4 = NativeCardPageAdHelper.j(this.this$0);
            ((AbsAdBidding)object).M0((Map)object4);
        }
        if ((object = NativeCardPageAdHelper.l(this.this$0)) != null) {
            object4 = this.$it.getContext();
            object2 = "getContext(...)";
            Intrinsics.g(object4, (String)object2);
            ((AbsAdBidding)object).L0((Context)object4);
        }
        if ((object = NativeCardPageAdHelper.l(this.this$0)) != null) {
            object4 = NativeCardPageAdHelper.k(this.this$0);
            ((AbsAdBidding)object).N0((di.a)object4);
        }
        object = a.a;
        object4 = NativeCardPageAdHelper.m(this.this$0);
        int n10 = RangesKt.f(((a)object).g((String)object4), n9);
        n8 = 3;
        int n11 = RangesKt.i(n10, n8);
        object = this.this$0;
        object2 = NativeCardPageAdHelper.l((NativeCardPageAdHelper)object);
        if (object2 == null) return Unit.a;
        this.label = n9;
        int n12 = 2;
        object = AbsAdBidding.w0((AbsAdBidding)object2, n11, false, this, n12, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

