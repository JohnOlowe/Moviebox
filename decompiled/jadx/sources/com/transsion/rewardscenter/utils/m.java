package com.transsion.rewardscenter.utils;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class m implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f60165a;

    public /* synthetic */ m(String str) {
        this.f60165a = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterApiHelper.r(this.f60165a, (JSONObject) obj);
    }
}
