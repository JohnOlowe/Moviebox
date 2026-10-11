/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.gemini.AbsBiddingBuyOutGemini;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AbsAdBidding$startAdActivity$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ boolean $isShowMemberBtn;
    final /* synthetic */ BiddingIntermediateMaterialBean $maxEcpmObject;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    AbsAdBidding$startAdActivity$1(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, Activity activity, AbsAdBidding absAdBidding, boolean bl, Continuation continuation) {
        this.$maxEcpmObject = biddingIntermediateMaterialBean;
        this.$activity = activity;
        this.this$0 = absAdBidding;
        this.$isShowMemberBtn = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
        Activity activity = this.$activity;
        AbsAdBidding absAdBidding = this.this$0;
        boolean bl = this.$isShowMemberBtn;
        AbsAdBidding$startAdActivity$1 absAdBidding$startAdActivity$1 = new AbsAdBidding$startAdActivity$1(biddingIntermediateMaterialBean, activity, absAdBidding, bl, continuation);
        absAdBidding$startAdActivity$1.L$0 = object;
        return absAdBidding$startAdActivity$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsAdBidding$startAdActivity$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsAdBidding$startAdActivity$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = (n0)this.L$0;
        object = this.$maxEcpmObject;
        n8 = 0;
        Object object2 = null;
        object = object != null ? ((BiddingIntermediateMaterialBean)object).getHiSavanaInterceptProvider() : null;
        if (object != null) {
            object2 = this.this$0;
            ((AbsBiddingInterceptHiSavanaAdManager)object).p((a)object2);
            object2 = this.$activity;
            Integer n9 = this.this$0.i0();
            String string2 = this.this$0.getSceneId();
            ((AbsBiddingInterceptHiSavanaAdManager)object).s((Activity)object2, n9, string2);
            return Unit.a;
        }
        object = this.$maxEcpmObject;
        if (object != null) {
            object2 = ((BiddingIntermediateMaterialBean)object).getPlans();
        }
        if (object2 != null) {
            Object object3;
            object = this.$activity;
            object2 = this.this$0;
            boolean bl = this.$isShowMemberBtn;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.$maxEcpmObject;
            object = (AppCompatActivity)object;
            AbsBiddingBuyOutGemini absBiddingBuyOutGemini = ((AbsAdBidding)object2).h0();
            if (absBiddingBuyOutGemini != null && (absBiddingBuyOutGemini = absBiddingBuyOutGemini.s((a)object2)) != null && (absBiddingBuyOutGemini = absBiddingBuyOutGemini.q()) != null && (absBiddingBuyOutGemini = absBiddingBuyOutGemini.t((String)(object3 = ((AbsAdBidding)object2).getSceneId()))) != null && (absBiddingBuyOutGemini = absBiddingBuyOutGemini.r((Integer)(object3 = ((AbsAdBidding)object2).i0()))) != null) {
                Object object4 = Boxing.a(bl);
                if ((object4 = absBiddingBuyOutGemini.o((Boolean)object4)) != null) {
                    object2 = ((AbsAdBidding)object2).getSceneId();
                    ((AbsBiddingBuyOutGemini)object4).u((Context)object, (String)object2, biddingIntermediateMaterialBean);
                    return Unit.a;
                }
            }
            object = "gemini is empty";
            biddingIntermediateMaterialBean.setErrorMsg((String)object);
            ((AbsAdBidding)object2).p(biddingIntermediateMaterialBean);
            return Unit.a;
        }
        object = this.$maxEcpmObject;
        if (object != null) {
            object2 = "maxEcpmObject?.plans is empty";
            ((BiddingIntermediateMaterialBean)object).setErrorMsg((String)object2);
        }
        object = this.this$0;
        object2 = this.$maxEcpmObject;
        ((AbsAdBidding)object).p((BiddingIntermediateMaterialBean)object2);
        return Unit.a;
    }
}

