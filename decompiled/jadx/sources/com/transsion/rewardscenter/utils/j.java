package com.transsion.rewardscenter.utils;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class j implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f60162a;

    public /* synthetic */ j(String str) {
        this.f60162a = str;
    }

    public final Object invoke(Object obj) {
        return RewardsCenterApiHelper.v(this.f60162a, (JSONObject) obj);
    }
}
