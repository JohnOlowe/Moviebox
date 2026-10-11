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

final class c0$d
implements h {
    final /* synthetic */ JSONObject a;

    c0$d(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final RequestBody a(JSONObject object) {
        Intrinsics.h(object, "it");
        object = RequestBody.Companion;
        String string2 = this.a.toString();
        Intrinsics.g(string2, "toString(...)");
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return ((RequestBody$Companion)object).create(string2, mediaType);
    }
}

