/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.hisavana.common.bean.TAdErrorCode;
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

final class STCommonVideoAdHelper$videoListener$1$onBiddingError$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TAdErrorCode $p0;
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    STCommonVideoAdHelper$videoListener$1$onBiddingError$1(STCommonVideoAdHelper sTCommonVideoAdHelper, TAdErrorCode tAdErrorCode, Continuation continuation) {
        this.this$0 = sTCommonVideoAdHelper;
        this.$p0 = tAdErrorCode;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.this$0;
        TAdErrorCode tAdErrorCode = this.$p0;
        object = new STCommonVideoAdHelper$videoListener$1$onBiddingError$1(sTCommonVideoAdHelper, tAdErrorCode, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonVideoAdHelper$videoListener$1$onBiddingError$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonVideoAdHelper$videoListener$1$onBiddingError$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block7: {
            int n8;
            block4: {
                Object object3;
                Boolean bl;
                Object object4;
                block6: {
                    block5: {
                        IntrinsicsKt.f();
                        n8 = this.label;
                        if (n8 != 0) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        object = this.this$0;
                        object2 = this.$p0;
                        try {
                            object4 = Result.Companion;
                            object4 = STCommonVideoAdHelper.b((STCommonVideoAdHelper)object);
                            if (object4 == null) break block4;
                            bl = null;
                            bl = Boxing.a(false);
                            if (object2 == null) break block5;
                            int n9 = ((TAdErrorCode)object2).getErrorCode();
                            object3 = Boxing.d(n9);
                            if ((object3 = ((Integer)object3).toString()) != null) break block6;
                        }
                        catch (Throwable throwable2) {
                            break block7;
                        }
                    }
                    object3 = "-1";
                }
                if (object2 == null || (object2 = ((TAdErrorCode)object2).getErrorMessage()) == null) {
                    object2 = "";
                }
                object4.invoke(bl, object3, object2);
            }
            n8 = 1;
            ((STCommonVideoAdHelper)object).p(n8);
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

