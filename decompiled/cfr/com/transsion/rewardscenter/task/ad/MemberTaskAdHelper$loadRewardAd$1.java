/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.ad;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.rewardscenter.task.ad.MemberTaskAdHelper;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberTaskAdHelper$loadRewardAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MemberTaskAdHelper this$0;

    MemberTaskAdHelper$loadRewardAd$1(MemberTaskAdHelper memberTaskAdHelper, Continuation continuation) {
        this.this$0 = memberTaskAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberTaskAdHelper memberTaskAdHelper = this.this$0;
        object = new MemberTaskAdHelper$loadRewardAd$1(memberTaskAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberTaskAdHelper$loadRewardAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberTaskAdHelper$loadRewardAd$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        BiddingVideoManager biddingVideoManager;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.this$0;
        Object object3 = new BiddingVideoManager();
        MemberTaskAdHelper.P((MemberTaskAdHelper)object, (BiddingVideoManager)object3);
        object = MemberTaskAdHelper.K(this.this$0);
        if (object != null) {
            object3 = "MemberTaskRewardedScene";
            ((AbsAdBidding)object).O0((String)object3);
        }
        if ((object = MemberTaskAdHelper.K(this.this$0)) != null) {
            n8 = 0;
            object3 = null;
            ((AbsAdBidding)object).M0(null);
        }
        if ((object = MemberTaskAdHelper.K(this.this$0)) != null) {
            object3 = MemberTaskAdHelper.M(this.this$0);
            ((AbsAdBidding)object).N0((a)object3);
        }
        if ((biddingVideoManager = MemberTaskAdHelper.K((MemberTaskAdHelper)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0(biddingVideoManager, 0, false, this, n10, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

