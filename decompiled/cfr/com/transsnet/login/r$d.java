/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;

final class r$d
implements h {
    public static final r$d a;

    static {
        r$d r$d;
        a = r$d = new r$d();
    }

    r$d() {
    }

    public final RequestBody a(String object) {
        Intrinsics.h(object, "it");
        object = new JsonObject();
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        object = ((JsonElement)object).toString();
        Intrinsics.g(object, "toString(...)");
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create((String)object, mediaType);
    }
}

