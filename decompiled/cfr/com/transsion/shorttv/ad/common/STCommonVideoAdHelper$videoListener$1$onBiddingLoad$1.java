/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1(STCommonVideoAdHelper sTCommonVideoAdHelper, Continuation continuation) {
        this.this$0 = sTCommonVideoAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.this$0;
        object = new STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1(sTCommonVideoAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonVideoAdHelper$videoListener$1$onBiddingLoad$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block5: {
            block4: {
                block3: {
                    object2 = "";
                    IntrinsicsKt.f();
                    boolean bl = this.label;
                    if (bl) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    try {
                        Object object3 = Result.Companion;
                        object = STCommonVideoAdHelper.b((STCommonVideoAdHelper)object);
                        if (object == null) break block3;
                        bl = true;
                        object3 = Boxing.a(bl);
                        object.invoke(object3, object2, object2);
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
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
        return Unit.a;
    }
}

