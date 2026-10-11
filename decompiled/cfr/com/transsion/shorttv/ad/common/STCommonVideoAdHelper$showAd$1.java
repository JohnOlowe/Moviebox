/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import android.app.Activity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ur.a;

final class STCommonVideoAdHelper$showAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1 $closeCallback;
    final /* synthetic */ Function0 $rewardedCallback;
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    STCommonVideoAdHelper$showAd$1(STCommonVideoAdHelper sTCommonVideoAdHelper, Function0 function0, Function1 function1, Activity activity, Continuation continuation) {
        this.this$0 = sTCommonVideoAdHelper;
        this.$rewardedCallback = function0;
        this.$closeCallback = function1;
        this.$activity = activity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.this$0;
        Function0 function0 = this.$rewardedCallback;
        Function1 function1 = this.$closeCallback;
        Activity activity = this.$activity;
        object = new STCommonVideoAdHelper$showAd$1(sTCommonVideoAdHelper, function0, function1, activity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonVideoAdHelper$showAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonVideoAdHelper$showAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block4: {
            Unit unit;
            Object object3;
            String string2;
            String string3;
            Object object4;
            IntrinsicsKt.f();
            int n8 = this.label;
            if (n8 != 0) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
            object = this.this$0;
            object2 = this.$rewardedCallback;
            Function1 function1 = this.$closeCallback;
            Activity activity = this.$activity;
            try {
                object4 = Result.Companion;
                object4 = a.a;
                string3 = ((STCommonVideoAdHelper)object).r();
                string2 = "trigger show ad";
                object3 = STCommonVideoAdHelper.g((STCommonVideoAdHelper)object);
                unit = null;
                object3 = object3 != null ? ((AbsAdBidding)object3).getSceneId() : null;
            }
            catch (Throwable throwable2) {
                break block4;
            }
            ((a)object4).b(string3, string2, (String)object3);
            STCommonVideoAdHelper.n((STCommonVideoAdHelper)object, (Function0)object2);
            STCommonVideoAdHelper.i((STCommonVideoAdHelper)object, function1);
            object2 = STCommonVideoAdHelper.g((STCommonVideoAdHelper)object);
            if (object2 != null) {
                object = STCommonVideoAdHelper.c((STCommonVideoAdHelper)object);
                function1 = null;
                ((AbsAdBidding)object2).Q0(activity, (BiddingIntermediateMaterialBean)object, false);
                unit = Unit.a;
            }
            Result.constructor-impl(unit);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

