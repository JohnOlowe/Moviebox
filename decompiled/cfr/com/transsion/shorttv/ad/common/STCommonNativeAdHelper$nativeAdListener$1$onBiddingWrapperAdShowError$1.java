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

final class STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ STCommonNativeAdHelper this$0;

    STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1(STCommonNativeAdHelper sTCommonNativeAdHelper, Continuation continuation) {
        this.this$0 = sTCommonNativeAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonNativeAdHelper sTCommonNativeAdHelper = this.this$0;
        object = new STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1(sTCommonNativeAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonNativeAdHelper$nativeAdListener$1$onBiddingWrapperAdShowError$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block4: {
            int n8;
            block3: {
                IntrinsicsKt.f();
                n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.this$0;
                try {
                    Object object2 = Result.Companion;
                    object2 = STCommonNativeAdHelper.f((STCommonNativeAdHelper)object);
                    if (object2 == null) break block3;
                    Boolean bl = null;
                    bl = Boxing.a(false);
                    object2.invoke(bl);
                }
                catch (Throwable throwable2) {
                    break block4;
                }
            }
            n8 = 2;
            ((STCommonNativeAdHelper)object).m(n8);
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return Unit.a;
    }
}

