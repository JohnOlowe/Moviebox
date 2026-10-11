/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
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

final class STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $rewarded;
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1(STCommonVideoAdHelper sTCommonVideoAdHelper, boolean bl, Continuation continuation) {
        this.this$0 = sTCommonVideoAdHelper;
        this.$rewarded = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.this$0;
        boolean bl = this.$rewarded;
        object = new STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1(sTCommonVideoAdHelper, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonVideoAdHelper$videoListener$1$onBiddingWrapperAdClose$1)object).invokeSuspend(object2);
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
                n8 = this.$rewarded ? 1 : 0;
                try {
                    Object object2 = Result.Companion;
                    object2 = STCommonVideoAdHelper.a((STCommonVideoAdHelper)object);
                    if (object2 == null) break block3;
                    Boolean bl = Boxing.a(n8 != 0);
                    object2.invoke(bl);
                }
                catch (Throwable throwable2) {
                    break block4;
                }
            }
            n8 = 4;
            ((STCommonVideoAdHelper)object).p(n8);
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

