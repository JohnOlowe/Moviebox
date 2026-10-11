/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class RewardsCenterApiHelper$submitClaimReceiverInfo$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RewardsCenterApiHelper this$0;

    RewardsCenterApiHelper$submitClaimReceiverInfo$1(RewardsCenterApiHelper rewardsCenterApiHelper, Continuation continuation) {
        this.this$0 = rewardsCenterApiHelper;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.w(null, null, null, this);
    }
}

