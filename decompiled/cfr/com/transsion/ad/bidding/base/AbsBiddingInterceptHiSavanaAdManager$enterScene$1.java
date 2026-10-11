/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import ce.b;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AbsBiddingInterceptHiSavanaAdManager$enterScene$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ AbsBiddingInterceptHiSavanaAdManager this$0;

    AbsBiddingInterceptHiSavanaAdManager$enterScene$1(AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, String string2, Continuation continuation) {
        this.this$0 = absBiddingInterceptHiSavanaAdManager;
        this.$sceneId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager = this.this$0;
        String string2 = this.$sceneId;
        object = new AbsBiddingInterceptHiSavanaAdManager$enterScene$1(absBiddingInterceptHiSavanaAdManager, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsBiddingInterceptHiSavanaAdManager$enterScene$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsBiddingInterceptHiSavanaAdManager$enterScene$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.e();
            if (object != null) {
                String string2 = this.$sceneId;
                int n9 = 1;
                ((b)object).enterScene(string2, n9);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

