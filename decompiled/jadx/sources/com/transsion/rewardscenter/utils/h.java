package com.transsion.rewardscenter.utils;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class h implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f60161a;

    public /* synthetic */ h(String str) {
        this.f60161a = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterApiHelper.t(this.f60161a, (JSONObject) obj);
    }
}
