/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.shorttv.ad.common.STCommonNativeAdHelper;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ STCommonNativeAdHelper this$0;

    STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1(STCommonNativeAdHelper sTCommonNativeAdHelper, Continuation continuation) {
        this.this$0 = sTCommonNativeAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonNativeAdHelper sTCommonNativeAdHelper = this.this$0;
        object = new STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1(sTCommonNativeAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdDisplay$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block5: {
            block4: {
                block3: {
                    IntrinsicsKt.f();
                    boolean bl = this.label;
                    if (bl) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    try {
                        Object object2 = Result.Companion;
                        object = STCommonNativeAdHelper.f((STCommonNativeAdHelper)object);
                        if (object == null) break block3;
                        bl = true;
                        object2 = Boxing.a(bl);
                        object.invoke(object2);
                        object = Unit.a;
                        break block4;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                object = null;
            }
            Result.constructor-impl(object);
            return Unit.a;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return Unit.a;
    }
}

