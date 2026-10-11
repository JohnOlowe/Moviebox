/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.f;
import com.transsion.rewardscenter.model.g;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimResultData;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RewardsCenterModel$claim$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $drawResultId;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    RewardsCenterModel$claim$1(String string2, RewardsCenterModel rewardsCenterModel, Continuation continuation) {
        this.$drawResultId = string2;
        this.this$0 = rewardsCenterModel;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(RewardsCenterModel rewardsCenterModel, String string2, String string3, String string4) {
        return RewardsCenterModel$claim$1.g(rewardsCenterModel, string2, string3, string4);
    }

    public static /* synthetic */ Unit d(RewardsCenterModel rewardsCenterModel, String string2, ClaimResultData claimResultData) {
        return RewardsCenterModel$claim$1.h(rewardsCenterModel, string2, claimResultData);
    }

    private static final Unit g(RewardsCenterModel object, String string2, String object2, String object3) {
        object2 = ((RewardsCenterModel)object).o();
        object3 = Boolean.FALSE;
        ((b0)object2).n(object3);
        ((RewardsCenterModel)object).A(null);
        object = ((RewardsCenterModel)object).n();
        object2 = new Pair(string2, object3);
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
        String string2 = this.$drawResultId;
        RewardsCenterModel rewardsCenterModel = this.this$0;
        object = new RewardsCenterModel$claim$1(string2, rewardsCenterModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RewardsCenterModel$claim$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RewardsCenterModel$claim$1)object).invokeSuspend(object2);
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
            object = RewardsCenterApiHelper.a;
            String string2 = this.$drawResultId;
            RewardsCenterModel rewardsCenterModel = this.this$0;
            f f9 = new f(rewardsCenterModel, string2);
            rewardsCenterModel = this.this$0;
            String string3 = this.$drawResultId;
            g g9 = new g(rewardsCenterModel, string3);
            this.label = n9;
            object = ((RewardsCenterApiHelper)object).l(string2, f9, g9, this);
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

