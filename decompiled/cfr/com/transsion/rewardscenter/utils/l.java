/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

public final class l
implements Function1 {
    public final /* synthetic */ ClaimReceiverRequest a;

    public /* synthetic */ l(ClaimReceiverRequest claimReceiverRequest) {
        this.a = claimReceiverRequest;
    }

    public final Object invoke(Object object) {
        ClaimReceiverRequest claimReceiverRequest = this.a;
        object = (JSONObject)object;
        return RewardsCenterApiHelper.d(claimReceiverRequest, (JSONObject)object);
    }
}

