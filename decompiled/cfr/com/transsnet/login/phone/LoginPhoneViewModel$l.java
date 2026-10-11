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

final class LoginPhoneViewModel$l
implements h {
    final /* synthetic */ LoginSmsCodeRequest a;

    LoginPhoneViewModel$l(LoginSmsCodeRequest loginSmsCodeRequest) {
        this.a = loginSmsCodeRequest;
    }

    public final RequestBody a(LoginSmsCodeRequest object) {
        Intrinsics.h(object, "it");
        Object object2 = new JsonObject();
        Object object3 = this.a;
        int n8 = ((LoginSmsCodeRequest)object3).getAuthType();
        int n9 = 1;
        if (n8 == n9) {
            object3 = ((LoginSmsCodeRequest)object).getMail();
            ((JsonObject)object2).addProperty("mail", (String)object3);
            String string2 = ((LoginSmsCodeRequest)object).getVerificationCode();
            ((JsonObject)object2).addProperty("verificationCode", string2);
            string2 = ((LoginSmsCodeRequest)object).getInviteCode();
            ((JsonObject)object2).addProperty("inviteCode", string2);
            object3 = n9;
            String string3 = "authType";
            ((JsonObject)object2).addProperty(string3, (Number)object3);
        } else {
            object3 = ((LoginSmsCodeRequest)object).getPhone();
            ((JsonObject)object2).addProperty("phone", (String)object3);
            String string4 = ((LoginSmsCodeRequest)object).getCc();
            ((JsonObject)object2).addProperty("cc", string4);
            object3 = "verification_code";
            string4 = ((LoginSmsCodeRequest)object).getVerificationCode();
            ((JsonObject)object2).addProperty((String)object3, string4);
        }
        object = ((LoginSmsCodeRequest)object).getPassword();
        ((JsonObject)object2).addProperty("password", (String)object);
        object = RequestBody.Companion;
        object2 = ((JsonElement)object2).toString();
        Intrinsics.g(object2, "toString(...)");
        object3 = MediaType.Companion.parse("application/json");
        return ((RequestBody$Companion)object).create((String)object2, (MediaType)object3);
    }
}

