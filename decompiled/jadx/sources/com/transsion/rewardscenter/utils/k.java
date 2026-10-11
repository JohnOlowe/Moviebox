package com.transsion.rewardscenter.utils;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class k implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f60163a;

    public /* synthetic */ k(String str) {
        this.f60163a = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterApiHelper.m(this.f60163a, (JSONObject) obj);
    }
}
