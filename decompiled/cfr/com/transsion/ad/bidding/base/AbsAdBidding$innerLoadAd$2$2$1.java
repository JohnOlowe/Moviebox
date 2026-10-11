/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsAdBidding;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AbsAdBidding$innerLoadAd$2$2$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    AbsAdBidding$innerLoadAd$2$2$1(AbsAdBidding absAdBidding, Continuation continuation) {
        this.this$0 = absAdBidding;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AbsAdBidding absAdBidding = this.this$0;
        object = new AbsAdBidding$innerLoadAd$2$2$1(absAdBidding, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsAdBidding$innerLoadAd$2$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsAdBidding$innerLoadAd$2$2$1)object).invokeSuspend(object2);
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
            this.label = n9;
            String string2 = "\u7ade\u4ef7\u65f6\u95f4\u5230\uff0c\u5f00\u59cb\u7ade\u4ef7";
            object = AbsAdBidding.I((AbsAdBidding)object, string2, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

