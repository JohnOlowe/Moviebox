/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;

final class MemberTaskAdHelper$loadStageAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MemberTaskAdHelper this$0;

    MemberTaskAdHelper$loadStageAd$1(MemberTaskAdHelper memberTaskAdHelper, Continuation continuation) {
        this.this$0 = memberTaskAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberTaskAdHelper memberTaskAdHelper = this.this$0;
        object = new MemberTaskAdHelper$loadStageAd$1(memberTaskAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberTaskAdHelper$loadStageAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberTaskAdHelper$loadStageAd$1)object).invokeSuspend(object2);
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
            this.this$0.S();
            int n10 = MemberTaskAdHelper.r.b();
            n8 = 2;
            int n11 = RangesKt.f(n10, n8);
            object = this.this$0;
            BiddingSspNativeManager biddingSspNativeManager = MemberTaskAdHelper.O((MemberTaskAdHelper)object);
            if (biddingSspNativeManager == null) return Unit.a;
            this.label = n9;
            int n12 = 2;
            object = AbsAdBidding.w0(biddingSspNativeManager, n11, false, this, n12, null);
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

