/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import com.transsnet.login.email.a;
import io.reactivex.rxjava3.core.j;
import okhttp3.RequestBody;

public abstract class a$a {
    public static /* synthetic */ j a(a object, RequestBody requestBody, String string2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.a(requestBody, string2);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkEmail");
        throw object;
    }

    public static /* synthetic */ j b(a object, RequestBody requestBody, String string2, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                string2 = vg.a.a.a();
            }
            return object.b(requestBody, string2);
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEmailCode");
        throw object;
    }
}

