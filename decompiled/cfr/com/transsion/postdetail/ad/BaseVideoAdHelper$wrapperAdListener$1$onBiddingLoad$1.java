/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BaseVideoAdHelper this$0;

    BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1(Function0 function0, BaseVideoAdHelper baseVideoAdHelper, String string2, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Continuation continuation) {
        this.$callback = function0;
        this.this$0 = baseVideoAdHelper;
        this.$sceneId = string2;
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function0 function0 = this.$callback;
        BaseVideoAdHelper baseVideoAdHelper = this.this$0;
        String string2 = this.$sceneId;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        object = new BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1(function0, baseVideoAdHelper, string2, biddingIntermediateMaterialBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseVideoAdHelper$wrapperAdListener$1$onBiddingLoad$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$callback;
            if (object != null) {
                object.invoke();
            }
            object = this.this$0;
            String string2 = this.$sceneId;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            BaseVideoAdHelper.y((BaseVideoAdHelper)object, string2, biddingIntermediateMaterialBean);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

