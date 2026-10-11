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

final class LoginViewModel$a
implements h {
    public static final LoginViewModel$a a;

    static {
        LoginViewModel$a loginViewModel$a;
        a = loginViewModel$a = new LoginViewModel$a();
    }

    LoginViewModel$a() {
    }

    public final RequestBody a(JsonObject object) {
        Intrinsics.h(object, "it");
        RequestBody$Companion requestBody$Companion = RequestBody.Companion;
        object = ((JsonElement)object).toString();
        Intrinsics.g(object, "toString(...)");
        MediaType mediaType = MediaType.Companion.parse("application/json");
        return requestBody$Companion.create((String)object, mediaType);
    }
}

