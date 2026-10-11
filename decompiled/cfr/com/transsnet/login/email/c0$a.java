/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import org.json.JSONObject;

final class c0$a
implements h {
    final /* synthetic */ String a;

    c0$a(String string2) {
        this.a = string2;
    }

    public final RequestBody a(String object) {
        Intrinsics.h(object, "it");
        object = new JSONObject();
        Object object2 = this.a;
        ((JSONObject)object).put("mail", object2);
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        object = ((JSONObject)object).toString();
        Intrinsics.g(object, "toString(...)");
        object2 = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create((String)object, (MediaType)object2);
    }
}

