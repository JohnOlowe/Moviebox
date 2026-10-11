/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.fcm;

import com.transsion.mpush.core.fcm.FCMPushHelper;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

public final class c
implements Function1 {
    public final /* synthetic */ FCMPushHelper a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ c(FCMPushHelper fCMPushHelper, JSONObject jSONObject) {
        this.a = fCMPushHelper;
        this.b = jSONObject;
    }

    public final Object invoke(Object object) {
        FCMPushHelper fCMPushHelper = this.a;
        JSONObject jSONObject = this.b;
        object = (String)object;
        return FCMPushHelper.d(fCMPushHelper, jSONObject, (String)object);
    }
}

