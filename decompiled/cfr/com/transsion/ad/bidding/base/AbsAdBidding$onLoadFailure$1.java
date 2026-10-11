/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AbsAdBidding$onLoadFailure$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AdditionalInfo $additionalInfo;
    final /* synthetic */ TAdErrorCode $errorCode;
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    AbsAdBidding$onLoadFailure$1(AbsAdBidding absAdBidding, AdditionalInfo additionalInfo, TAdErrorCode tAdErrorCode, Continuation continuation) {
        this.this$0 = absAdBidding;
        this.$additionalInfo = additionalInfo;
        this.$errorCode = tAdErrorCode;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AbsAdBidding absAdBidding = this.this$0;
        AdditionalInfo additionalInfo = this.$additionalInfo;
        TAdErrorCode tAdErrorCode = this.$errorCode;
        object = new AbsAdBidding$onLoadFailure$1(absAdBidding, additionalInfo, tAdErrorCode, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsAdBidding$onLoadFailure$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsAdBidding$onLoadFailure$1)object).invokeSuspend(object2);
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
            String string2 = this.$additionalInfo.getPlacementId();
            TAdErrorCode tAdErrorCode = this.$errorCode;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Hi \u7a0b\u5e8f\u5316\u52a0\u8f7d\u5931\u8d25 --> \u76f4\u63a5\u7ade\u4ef7 --> placementId = ";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            stringBuilder.append(" --> errorCode = ");
            stringBuilder.append(tAdErrorCode);
            string2 = stringBuilder.toString();
            this.label = n9;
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

