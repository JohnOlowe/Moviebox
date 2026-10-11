/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.h;
import com.transsion.rewardscenter.model.i;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RewardsCenterModel$claimVip$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $drawResultId;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    RewardsCenterModel$claimVip$1(RewardsCenterModel rewardsCenterModel, String string2, Continuation continuation) {
        this.this$0 = rewardsCenterModel;
        this.$drawResultId = string2;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(RewardsCenterModel rewardsCenterModel, String string2, ClaimResultData claimResultData) {
        return RewardsCenterModel$claimVip$1.h(rewardsCenterModel, string2, claimResultData);
    }

    public static /* synthetic */ Unit d(RewardsCenterModel rewardsCenterModel, String string2, String string3) {
        return RewardsCenterModel$claimVip$1.g(rewardsCenterModel, string2, string3);
    }

    private static final Unit g(RewardsCenterModel object, String string2, String string3) {
        Object object2 = ((RewardsCenterModel)object).o();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        ((RewardsCenterModel)object).A(null);
        object = ((RewardsCenterModel)object).m();
        object2 = new Pair(string2, string3);
        ((b0)object).n(object2);
        return Unit.a;
    }

    private static final Unit h(RewardsCenterModel object, String string2, ClaimResultData object2) {
        object2 = ((RewardsCenterModel)object).o();
        Boolean bl = Boolean.FALSE;
        ((b0)object2).n(bl);
        ((RewardsCenterModel)object).A(null);
        object = ((RewardsCenterModel)object).n();
        bl = Boolean.TRUE;
        object2 = new Pair(string2, bl);
        ((b0)object).n(object2);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        RewardsCenterModel rewardsCenterModel = this.this$0;
        String string2 = this.$drawResultId;
        object = new RewardsCenterModel$claimVip$1(rewardsCenterModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RewardsCenterModel$claimVip$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RewardsCenterModel$claimVip$1)object).invokeSuspend(object2);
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
            object = this.this$0.o();
            Object object3 = Boxing.a(n9 != 0);
            ((b0)object).q(object3);
            object = RewardsCenterApiHelper.a;
            object3 = this.$drawResultId;
            RewardsCenterModel rewardsCenterModel = this.this$0;
            h h9 = new h(rewardsCenterModel);
            rewardsCenterModel = this.this$0;
            String string2 = this.$drawResultId;
            i i8 = new i(rewardsCenterModel, string2);
            this.label = n9;
            object = ((RewardsCenterApiHelper)object).l((String)object3, h9, i8, this);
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

