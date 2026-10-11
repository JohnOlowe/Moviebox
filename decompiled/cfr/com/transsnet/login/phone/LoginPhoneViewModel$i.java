/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import kotlin.jvm.internal.Intrinsics;
import lz.h;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;

final class LoginPhoneViewModel$i
implements h {
    public static final LoginPhoneViewModel$i a;

    static {
        LoginPhoneViewModel$i loginPhoneViewModel$i;
        a = loginPhoneViewModel$i = new LoginPhoneViewModel$i();
    }

    LoginPhoneViewModel$i() {
    }

    public final RequestBody a(LoginSmsCodeRequest object) {
        Intrinsics.h(object, "it");
        Object object2 = new JsonObject();
        Object object3 = ((LoginSmsCodeRequest)object).getPhone();
        ((JsonObject)object2).addProperty("phone", (String)object3);
        String string2 = ((LoginSmsCodeRequest)object).getCc();
        ((JsonObject)object2).addProperty("cc", string2);
        string2 = ((LoginSmsCodeRequest)object).getVerificationCode();
        ((JsonObject)object2).addProperty("verificationCode", string2);
        string2 = ((LoginSmsCodeRequest)object).getPassword();
        ((JsonObject)object2).addProperty("password", string2);
        object = ((LoginSmsCodeRequest)object).getInviteCode();
        ((JsonObject)object2).addProperty("inviteCode", (String)object);
        object = RequestBody.Companion;
        object2 = ((JsonElement)object2).toString();
        Intrinsics.g(object2, "toString(...)");
        object3 = MediaType.Companion.parse("application/json");
        return ((RequestBody$Companion)object).create((String)object2, (MediaType)object3);
    }
}

