package com.transsion.rewardscenter.utils;

import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class l implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClaimReceiverRequest f60164a;

    public /* synthetic */ l(ClaimReceiverRequest claimReceiverRequest) {
        this.f60164a = claimReceiverRequest;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterApiHelper.x(this.f60164a, (JSONObject) obj);
    }
}
