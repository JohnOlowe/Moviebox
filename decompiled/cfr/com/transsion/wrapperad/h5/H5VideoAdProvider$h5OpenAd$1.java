/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.h5;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.wrapperad.h5.H5VideoAdProvider;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class H5VideoAdProvider$h5OpenAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $sceneId;
    int label;

    H5VideoAdProvider$h5OpenAd$1(String string2, Continuation continuation) {
        this.$sceneId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        object = new H5VideoAdProvider$h5OpenAd$1(string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (H5VideoAdProvider$h5OpenAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((H5VideoAdProvider$h5OpenAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        BiddingVideoManager biddingVideoManager;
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
        object = H5VideoAdProvider.d();
        if (object != null) {
            object2 = this.$sceneId;
            ((AbsAdBidding)object).O0((String)object2);
        }
        if ((object = H5VideoAdProvider.d()) != null) {
            n8 = 0;
            object2 = null;
            ((AbsAdBidding)object).M0(null);
        }
        if ((object = H5VideoAdProvider.d()) != null) {
            object2 = H5VideoAdProvider.c();
            ((AbsAdBidding)object).N0((a)object2);
        }
        if ((biddingVideoManager = H5VideoAdProvider.d()) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0(biddingVideoManager, 0, false, this, n10, null);
        if (object != object3) return Unit.a;
        return object3;
    }
}

