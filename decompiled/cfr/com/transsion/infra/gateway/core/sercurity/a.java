/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.sercurity;

import android.util.Base64;
import com.transsion.infra.gateway.core.sercurity.SignAlgorithm;
import com.transsion.infra.gateway.core.sercurity.c;
import java.nio.charset.Charset;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class a
extends c {
    private final String a;

    public a(String string2) {
        this.a = string2;
    }

    public String a(SignAlgorithm object, String string2) {
        Object object2;
        try {
            object2 = object.name();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            com.transsion.infra.gateway.core.utils.c.a.i(exception);
            return "";
        }
        object2 = Mac.getInstance((String)object2);
        Object object3 = this.a;
        int n8 = 2;
        object3 = Base64.decode((String)object3, n8);
        object = object.name();
        SecretKeySpec secretKeySpec = new SecretKeySpec((byte[])object3, (String)object);
        ((Mac)object2).init(secretKeySpec);
        object = "UTF-8";
        object = Charset.forName((String)object);
        object = string2.getBytes((Charset)object);
        object = ((Mac)object2).doFinal((byte[])object);
        return Base64.encodeToString((byte[])object, n8);
    }
}

