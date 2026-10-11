/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import android.content.Context;
import com.cloud.sdk.commonutil.util.e;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper;
import di.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class STCommonNativeAdHelper$loadAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    int label;
    final /* synthetic */ STCommonNativeAdHelper this$0;

    STCommonNativeAdHelper$loadAd$1(STCommonNativeAdHelper sTCommonNativeAdHelper, Function1 function1, Continuation continuation) {
        this.this$0 = sTCommonNativeAdHelper;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonNativeAdHelper sTCommonNativeAdHelper = this.this$0;
        Function1 function1 = this.$callback;
        object = new STCommonNativeAdHelper$loadAd$1(sTCommonNativeAdHelper, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonNativeAdHelper$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonNativeAdHelper$loadAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block12: {
            Object object3;
            block11: {
                String string2;
                String string3;
                Object object4;
                int n8;
                Object object5;
                int n9;
                block13: {
                    object2 = IntrinsicsKt.f();
                    int n10 = this.label;
                    n9 = 1;
                    if (n10 != 0) {
                        if (n10 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        try {
                            ResultKt.b(object);
                            break block11;
                        }
                        finally {
                            break block12;
                        }
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    object5 = this.$callback;
                    try {
                        object3 = Result.Companion;
                        n8 = 3;
                        ((STCommonNativeAdHelper)object).m(n8);
                        object3 = ur.a.a;
                        object4 = ((STCommonNativeAdHelper)object).o();
                        string3 = "trigger load ad";
                        string2 = ((STCommonNativeAdHelper)object).p();
                        ((ur.a)object3).b((String)object4, string3, string2);
                        object3 = AdLoadState.LOADING;
                        STCommonNativeAdHelper.h((STCommonNativeAdHelper)object, (AdLoadState)((Object)object3));
                        STCommonNativeAdHelper.g((STCommonNativeAdHelper)object, (Function1)object5);
                        object5 = new BiddingNativeManager();
                        STCommonNativeAdHelper.k((STCommonNativeAdHelper)object, (BiddingNativeManager)object5);
                        object5 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object);
                        if (object5 == null) break block13;
                    }
                    catch (Throwable throwable2) {}
                    object3 = ((STCommonNativeAdHelper)object).p();
                    ((AbsAdBidding)object5).O0((String)object3);
                }
                object5 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object);
                n8 = 0;
                object3 = null;
                if (object5 != null) {
                    ((AbsAdBidding)object5).M0(null);
                }
                if ((object5 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object)) != null) {
                    object4 = e.a();
                    string3 = "getContext(...)";
                    Intrinsics.g(object4, string3);
                    ((AbsAdBidding)object5).L0((Context)object4);
                }
                if ((object5 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object)) != null) {
                    object4 = STCommonNativeAdHelper.c((STCommonNativeAdHelper)object);
                    ((AbsAdBidding)object5).N0((a)object4);
                }
                if ((object5 = STCommonNativeAdHelper.d((STCommonNativeAdHelper)object)) == null) return Result.constructor-impl(object3);
                this.label = n9;
                n9 = 0;
                n8 = 0;
                object3 = null;
                int n11 = 3;
                string2 = null;
                object4 = this;
                object = AbsAdBidding.w0((AbsAdBidding)object5, 0, false, this, n11, null);
                if (object == object2) {
                    return object2;
                }
            }
            object3 = Unit.a;
            return Result.constructor-impl(object3);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object2 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return Unit.a;
        object = AdLoadState.IDLE;
        STCommonNativeAdHelper.h((STCommonNativeAdHelper)object2, (AdLoadState)((Object)object));
        return Unit.a;
    }
}

