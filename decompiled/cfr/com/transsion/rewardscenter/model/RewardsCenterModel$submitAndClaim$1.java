/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.model;

import androidx.lifecycle.b0;
import com.transsion.rewardscenter.model.RewardsCenterModel;
import com.transsion.rewardscenter.model.j;
import com.transsion.rewardscenter.model.k;
import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import com.transsion.rewardscenterapi.PhoneInfo;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class RewardsCenterModel$submitAndClaim$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $cc;
    final /* synthetic */ String $drawResultId;
    final /* synthetic */ String $iso;
    final /* synthetic */ String $number;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    RewardsCenterModel$submitAndClaim$1(RewardsCenterModel rewardsCenterModel, String string2, String string3, String string4, String string5, Continuation continuation) {
        this.this$0 = rewardsCenterModel;
        this.$drawResultId = string2;
        this.$cc = string3;
        this.$number = string4;
        this.$iso = string5;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(RewardsCenterModel rewardsCenterModel, String string2, String string3) {
        return RewardsCenterModel$submitAndClaim$1.g(rewardsCenterModel, string2, string3);
    }

    public static /* synthetic */ Unit d(RewardsCenterModel rewardsCenterModel, String string2, ClaimReceiverResponse claimReceiverResponse) {
        return RewardsCenterModel$submitAndClaim$1.h(rewardsCenterModel, string2, claimReceiverResponse);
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

    private static final Unit h(RewardsCenterModel rewardsCenterModel, String string2, ClaimReceiverResponse claimReceiverResponse) {
        rewardsCenterModel.e(string2);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        RewardsCenterModel rewardsCenterModel = this.this$0;
        String string2 = this.$drawResultId;
        String string3 = this.$cc;
        String string4 = this.$number;
        String string5 = this.$iso;
        object = new RewardsCenterModel$submitAndClaim$1(rewardsCenterModel, string2, string3, string4, string5, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RewardsCenterModel$submitAndClaim$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RewardsCenterModel$submitAndClaim$1)object).invokeSuspend(object2);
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
            Object object3 = this.$cc;
            Object object4 = this.$number;
            Object object5 = this.$iso;
            Object object6 = CollectionsKt.c();
            Object object7 = new PhoneInfo((String)object3, (String)object4, (String)object5);
            object6.add(object7);
            List list2 = CollectionsKt.a((List)object6);
            object3 = this.this$0.o();
            object4 = Boxing.a(n9 != 0);
            ((b0)object3).q(object4);
            object3 = RewardsCenterApiHelper.a;
            String string2 = this.$drawResultId;
            int n10 = 58;
            Object object8 = object4;
            object4 = new ClaimReceiverRequest(string2, null, list2, null, null, null, n10, null);
            object5 = this.this$0;
            object6 = new j((RewardsCenterModel)object5);
            object5 = this.this$0;
            object7 = this.$drawResultId;
            object8 = new k((RewardsCenterModel)object5, (String)object7);
            this.label = n9;
            object3 = ((RewardsCenterApiHelper)object3).w((ClaimReceiverRequest)object4, (Function2)object6, (Function1)object8, this);
            if (object3 != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object2;
    }
}

