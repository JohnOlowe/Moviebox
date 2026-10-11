package com.transsion.mpush.core.fcm;

import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FCMPushHelper f56387a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ JSONObject f56388b;

    public /* synthetic */ c(FCMPushHelper fCMPushHelper, JSONObject jSONObject) {
        this.f56387a = fCMPushHelper;
        this.f56388b = jSONObject;
    }

    public final Object invoke(Object obj) {
        return FCMPushHelper.E(this.f56387a, this.f56388b, (String) obj);
    }
}
